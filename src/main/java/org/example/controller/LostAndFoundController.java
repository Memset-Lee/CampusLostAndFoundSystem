package org.example.controller;

import io.jsonwebtoken.Claims;
import org.example.pojo.Item;
import org.example.pojo.Result;
import org.example.service.impl.LostAndFoundServiceImpl;
import org.example.util.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@RestController
public class LostAndFoundController {
    @Autowired
    private LostAndFoundServiceImpl lostAndFoundServiceImpl;

    @GetMapping("/api/getItemInfos")
    public Result getItemInfos(@RequestParam("page") Long page,
                               @RequestParam("pageSize") Long pageSize,
                               @RequestParam("searchText") String searchText) {
        return Result.success("success", lostAndFoundServiceImpl.getItemInfos(page, pageSize, searchText));
    }

    @PostMapping("/api/claimItem")
    public Result claimItem(@RequestHeader String token,
                            @RequestBody Item item) {
        Claims claims = JwtUtil.parseJwt(token);
        String userName = claims.get("userName").toString();
        lostAndFoundServiceImpl.claimItem(item.getItemId(), userName);
        return Result.success("申请认领成功！");
    }

    @PostMapping("/api/addItemInfo")
    public Result addItemInfo(@RequestHeader String token,
                              @RequestParam("itemName") String itemName,
                              @RequestParam("itemDescription") String itemDescription,
                              @RequestParam("foundLocation") String foundLocation,
                              @RequestParam("image") MultipartFile image) throws IOException {
        Claims claims = JwtUtil.parseJwt(token);
        String userName = claims.get("userName").toString();
        lostAndFoundServiceImpl.addItemInfo(userName, itemName, itemDescription, foundLocation, image);
        return Result.success("申请发布成功！");
    }

    @PostMapping("/api/saveItemInfo")
    public Result saveItemInfo(@RequestParam("itemId") Long itemId,
                               @RequestParam("itemName") String itemName,
                               @RequestParam("itemDescription") String itemDescription,
                               @RequestParam("foundLocation") String foundLocation,
                               @RequestParam(value = "image", required = false) MultipartFile image) throws IOException {
        lostAndFoundServiceImpl.saveItemInfo(itemId, itemName, itemDescription, foundLocation, image);
        return Result.success("编辑失物招领成功！");
    }

    @PostMapping("/api/deleteItemInfo")
    public Result deleteItemInfo(@RequestBody Item item) {
        boolean check = lostAndFoundServiceImpl.deleteItemInfo(item.getItemId());
        if (check) {
            return Result.success("删除失物招领成功！");
        } else {
            return Result.error("失物已有认领记录，无法删除！");
        }
    }
}
