package org.example.controller;

import io.jsonwebtoken.Claims;
import org.example.pojo.ReleaseResult;
import org.example.pojo.Result;
import org.example.service.impl.ReleaseApplicationServiceImpl;
import org.example.util.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
public class ReleaseApplicationController {
    @Autowired
    ReleaseApplicationServiceImpl releaseApplicationImpl;

    @GetMapping("/api/getReleaseApplicationInfos")
    public Result getReleaseApplicationInfos(@RequestHeader String token,
                                             @RequestParam("page") Long page,
                                             @RequestParam("pageSize") Long pageSize,
                                             @RequestParam("searchText") String searchText) {
        Claims claims = JwtUtil.parseJwt(token);
        String userName = claims.get("userName").toString();
        return Result.success("success", releaseApplicationImpl.getReleaseApplicationInfos(page, pageSize, searchText, userName));
    }

    @PostMapping("/api/agreeRelease")
    public Result agreeRelease(@RequestBody ReleaseResult releaseResult) {
        releaseApplicationImpl.agreeRelease(releaseResult.getReleaseResultId());
        return Result.success("同意发布申请成功！");
    }

    @PostMapping("/api/refuseRelease")
    public Result refuseRelease(@RequestBody ReleaseResult releaseResult) {
        releaseApplicationImpl.refuseRelease(releaseResult.getReleaseResultId());
        return Result.success("拒绝发布申请成功！");
    }
}
