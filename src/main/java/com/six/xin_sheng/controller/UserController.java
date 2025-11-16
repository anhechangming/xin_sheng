package com.six.xin_sheng.controller;


import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.six.xin_sheng.Response.Result;
import com.six.xin_sheng.Service.UserService;
import com.six.xin_sheng.entity.DTO.RegisterDTO;
import com.six.xin_sheng.entity.DTO.UpdatePasswordDTO;
import com.six.xin_sheng.entity.DTO.UpdateUserInfoDTO;
import com.six.xin_sheng.entity.UserExtend;
import com.six.xin_sheng.entity.UserInfo;
import com.six.xin_sheng.entity.VO.UserCenterVO;
import com.six.xin_sheng.util.JwtUtil;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/user")
@Slf4j
public class UserController {

    @Autowired
    private UserService userService;
    @Autowired
    private JwtUtil jwtUtil;

    // 登录接口（POST）
    @PostMapping("/login")
    public Result<String> login(@RequestParam String username, @RequestParam String password) {
//        String token = userService.login(username, password);
//        return ResponseEntity.ok("登录成功，token：" + token);
        try {
            String token = userService.login(username, password);
            return Result.success("登录成功，token：" + token);
        } catch (RuntimeException e) {
           // log.error("登录失败：{}", e.getMessage());
            return Result.fail(401, e.getMessage()); // 401：未授权
        }
    }

    // 注册接口（POST）
    @PostMapping("/register")
    public Result<String> register(@Validated @RequestBody RegisterDTO registerDTO) {
//        // 组装 UserInfo 和 UserExtend
//        UserInfo userInfo = new UserInfo();
//        userInfo.setUsername(registerDTO.getUsername());
//        userInfo.setPassword(registerDTO.getPassword());
//        userInfo.setIdentityTag(registerDTO.getIdentityTag());
//        userInfo.setEmotionTag(registerDTO.getEmotionTag());
//
//        UserExtend userExtend = new UserExtend();
//        userExtend.setSignature(registerDTO.getSignature());
//
//        boolean success = userService.register(userInfo, userExtend);
//        return success ? ResponseEntity.ok("注册成功") : ResponseEntity.badRequest().body("注册失败");
        try {
            // 组装 UserInfo 和 UserExtend
            UserInfo userInfo = new UserInfo();
            userInfo.setUsername(registerDTO.getUsername());
            userInfo.setPassword(registerDTO.getPassword());
            userInfo.setIdentityTag(registerDTO.getIdentityTag());
            userInfo.setEmotionTag(registerDTO.getEmotionTag());

            UserExtend userExtend = new UserExtend();
            userExtend.setSignature(registerDTO.getSignature());

            boolean success = userService.register(userInfo, userExtend);
            return success ? Result.success("注册成功") : Result.fail("注册失败");
        } catch (Exception e) {
            // log.error("注册失败：{}", e.getMessage());
            return Result.fail(400, "注册失败：" + e.getMessage()); // 400：参数错误/业务异常
        }
    }

    // 个人中心信息查询（GET，需登录）
    @GetMapping("/personal/info")
    public Result<UserCenterVO>  getPersonalInfo(HttpServletRequest request) {
//        // 从请求头获取 token，解析用户 ID
//        String token = request.getHeader("Authorization").replace("Bearer ", "");
//        Long userId = jwtUtil.getUserIdFromToken(token);
//        UserCenterVO info = userService.getUserCenterInfo(userId);
//        return ResponseEntity.ok(info);
//        try {
//            // 从请求头获取 token，解析用户 ID
//            String token = request.getHeader("Authorization").replace("Bearer ", "");
//            Long userId = jwtUtil.getUserIdFromToken(token);
//            UserCenterVO info = userService.getUserCenterInfo(userId);
//            return Result.success(info);
//        } catch (Exception e) {
//           // log.error("查询个人信息失败：{}", e.getMessage());
//            return Result.fail(401, "登录状态失效，请重新登录"); // 401：token无效/过期
//        }
        try {
            // 从 Security 上下文获取已登录用户ID（过滤器已解析并存入）
            UsernamePasswordAuthenticationToken auth =
                    (UsernamePasswordAuthenticationToken) SecurityContextHolder.getContext().getAuthentication();
            String username = auth.getName(); // 获取用户名（UserDetails中存的是username）
            // 若需 userId，可从 UserInfo 表查（或在 UserDetails 中扩展存 userId）
            UserInfo userInfo = userService.getOne(new QueryWrapper<UserInfo>().eq("username", username));
            UserCenterVO info = userService.getUserCenterInfo(userInfo.getId());
            return Result.success(info);
        } catch (Exception e) {
            return Result.fail(401, "登录状态失效，请重新登录");
        }

    }
  //   隐私设置修改（PUT，需登录）- 启用并优化
    @PutMapping("/personal/privacy")
    public Result<String> updatePrivacy(@RequestParam String privacySet, HttpServletRequest request) {
        try {
            String token = request.getHeader("Authorization").replace("Bearer ", "");
            Long userId = jwtUtil.getUserIdFromToken(token);
            userService.updatePrivacy(userId, privacySet);
            return Result.success("隐私设置修改成功");
        } catch (Exception e) {
          //  log.error("修改隐私设置失败：{}", e.getMessage());
            return Result.fail(400, "修改失败：" + e.getMessage());
        }
    }

    // 个人信息更新接口（PUT，需登录）
    @PutMapping("/personal/info")
    public Result<String> updateUserInfo(@Validated @RequestBody UpdateUserInfoDTO dto, HttpServletRequest request) {
        try {
            // 解析 Token 获取用户ID
            String token = request.getHeader("Authorization").replace("Bearer ", "");
            Long userId = jwtUtil.getUserIdFromToken(token);
            boolean success = userService.updateUserInfo(userId, dto);
            return success ? Result.success("个人信息更新成功") : Result.fail("个人信息更新失败");
        } catch (Exception e) {
            //log.error("更新个人信息失败：{}", e.getMessage());
            return Result.fail(400, "更新失败：" + e.getMessage());
        }
    }

    // 修改密码接口（PUT，需登录）
    @PutMapping("/personal/password")
    public Result<String> updatePassword(@Validated @RequestBody UpdatePasswordDTO dto, HttpServletRequest request) {
        try {
            // 解析Token获取用户ID（仅允许修改当前登录用户密码）
            String token = request.getHeader("Authorization").replace("Bearer ", "");
            Long userId = jwtUtil.getUserIdFromToken(token);

            boolean success = userService.updatePassword(userId, dto);
            return success ? Result.success("密码修改成功，请重新登录") : Result.fail("密码修改失败");
        } catch (RuntimeException e) {
            //log.error("修改密码失败：{}", e.getMessage());
            return Result.fail(400, e.getMessage());
        } catch (Exception e) {
          //  log.error("修改密码异常：{}", e.getMessage());
            return Result.fail(500, "系统异常，请稍后重试");
        }
    }

}