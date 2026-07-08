package org.example.service.impl;

import dev.langchain4j.data.message.ImageContent;
import dev.langchain4j.data.message.TextContent;
import dev.langchain4j.data.message.UserMessage;
import dev.langchain4j.model.openai.OpenAiChatModel;
import org.example.mapper.ClaimResultMapper;
import org.example.mapper.ItemMapper;
import org.example.mapper.ReleaseResultMapper;
import org.example.pojo.ClaimResult;
import org.example.pojo.Item;
import org.example.pojo.Items;
import org.example.pojo.ReleaseResult;
import org.example.service.LostAndFoundService;
import org.example.util.AliOSSUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@Service
public class LostAndFoundServiceImpl implements LostAndFoundService {
    @Autowired
    private ItemMapper itemMapper;

    @Autowired
    private ReleaseResultMapper releaseResultMapper;

    @Autowired
    private ClaimResultMapper claimResultMapper;

    @Autowired
    private AliOSSUtil aliOSSUtil;

    @Value("${aliyun.bailian.apiKey}")
    private String apiKey;

    @Override
    public Items getItemInfos(Long page, Long pageSize, String searchText) {
        return new Items(itemMapper.getUnrecoveredItemsBySearchText(page, pageSize, searchText), itemMapper.getUnrecoveredItemCountBySearchText(searchText));
    }

    @Override
    public void claimItem(Long itemId, String userName) {
        itemMapper.updateClaimantByItemId(itemId, userName);
        itemMapper.updateClaimStatusByItemId(itemId, "处理中");
        ClaimResult claimResult = new ClaimResult(null, itemId, userName, "处理中");
        claimResultMapper.insertClaimResult(claimResult);
    }

    @Override
    public void addItemInfo(String userName, String itemName, String itemDescription, String foundLocation, MultipartFile image) throws IOException {
        String imageUrl = null;
        try {
            imageUrl = aliOSSUtil.upload(image);
            if (!StringUtils.hasLength(itemDescription)) {
                OpenAiChatModel model = OpenAiChatModel.builder()
                        .baseUrl("https://dashscope.aliyuncs.com/compatible-mode/v1")
                        .apiKey(apiKey)
                        .modelName("qwen3-vl-flash")
                        .build();
                UserMessage userMessage = UserMessage.from(
                        TextContent.from("你是一个校园失物招领网站的智慧助手，请直接描述图片中的物品，不要解释，不要分析过程，字数约20字。"),
                        ImageContent.from(imageUrl)
                );
                itemDescription = model.chat(userMessage).aiMessage().text();
            }
            Item item = new Item(null, itemName, itemDescription, imageUrl, foundLocation, "校园失物招领处", userName, null, "处理中", "未认领");
            itemMapper.insertItem(item);
            ReleaseResult releaseResult = new ReleaseResult(null, item.getItemId(), userName, "处理中");
            releaseResultMapper.insertReleaseResult(releaseResult);
        } catch (IOException e) {
            if (imageUrl != null) {
                aliOSSUtil.delete(imageUrl);
            }
            throw e;
        }
    }

    @Override
    public void saveItemInfo(Long itemId, String itemName, String itemDescription, String foundLocation, MultipartFile image) throws IOException {
        String newImageUrl = null;
        String imageUrl = itemMapper.getImageUrlByItemId(itemId);
        if (image != null) {
            try {
                newImageUrl = aliOSSUtil.upload(image);
                if (!StringUtils.hasLength(itemDescription)) {
                    OpenAiChatModel model = OpenAiChatModel.builder()
                            .baseUrl("https://dashscope.aliyuncs.com/compatible-mode/v1")
                            .apiKey(apiKey)
                            .modelName("qwen3-vl-flash")
                            .build();
                    UserMessage userMessage = UserMessage.from(
                            TextContent.from("你是一个校园失物招领网站的智慧助手，请直接描述图片中的物品，不要解释，不要分析过程，字数约20字。"),
                            ImageContent.from(newImageUrl)
                    );
                    itemDescription = model.chat(userMessage).aiMessage().text();
                }
                itemMapper.updateItem(itemId, itemName, itemDescription, newImageUrl, foundLocation);
                aliOSSUtil.delete(imageUrl);
            } catch (IOException e) {
                if (newImageUrl != null) {
                    aliOSSUtil.delete(newImageUrl);
                }
                throw e;
            }
        } else {
            if (!StringUtils.hasLength(itemDescription)) {
                OpenAiChatModel model = OpenAiChatModel.builder()
                        .baseUrl("https://dashscope.aliyuncs.com/compatible-mode/v1")
                        .apiKey(apiKey)
                        .modelName("qwen3-vl-flash")
                        .build();
                UserMessage userMessage = UserMessage.from(
                        TextContent.from("你是一个校园失物招领网站的智慧助手，请直接描述图片中的物品，不要解释，不要分析过程，字数约20字。"),
                        ImageContent.from(imageUrl)
                );
                itemDescription = model.chat(userMessage).aiMessage().text();
            }
            itemMapper.updateItem(itemId, itemName, itemDescription, imageUrl, foundLocation);
        }
    }

    @Override
    public boolean deleteItemInfo(Long itemId) {
        if (claimResultMapper.getClaimResultCountByItemId(itemId) == 0) {
            itemMapper.updateReleaseStatusByItemId(itemId, "未发布");
            releaseResultMapper.updateReleaseResultByItemId(itemId, "已拒绝");
            return true;
        } else {
            return false;
        }
    }
}
