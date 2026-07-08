package org.example.controller;

import io.jsonwebtoken.Claims;
import org.example.pojo.ClaimResult;
import org.example.pojo.Result;
import org.example.service.impl.ClaimApplicationServiceImpl;
import org.example.util.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
public class ClaimApplicationController {
    @Autowired
    ClaimApplicationServiceImpl claimApplicationService;

    @GetMapping("/api/getClaimApplicationInfos")
    public Result getClaimApplicationInfos(@RequestHeader String token,
                                           @RequestParam("page") Long page,
                                           @RequestParam("pageSize") Long pageSize,
                                           @RequestParam("searchText") String searchText) {
        Claims claims = JwtUtil.parseJwt(token);
        String userName = claims.get("userName").toString();
        return Result.success("success", claimApplicationService.getClaimApplicationInfos(page, pageSize, searchText, userName));
    }

    @PostMapping("/api/agreeClaim")
    public Result agreeClaim(@RequestBody ClaimResult claimResult) {
        claimApplicationService.agreeClaim(claimResult.getClaimResultId());
        return Result.success("同意认领申请成功！");
    }

    @PostMapping("/api/refuseClaim")
    public Result refuseClaim(@RequestBody ClaimResult claimResult) {
        claimApplicationService.refuseClaim(claimResult.getClaimResultId());
        return Result.success("拒绝认领申请成功！");
    }
}
