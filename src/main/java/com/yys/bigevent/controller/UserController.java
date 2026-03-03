package com.yys.bigevent.controller;

import com.yys.bigevent.pojo.Result;
import com.yys.bigevent.pojo.User;
import com.yys.bigevent.service.UserService;
import com.yys.bigevent.utils.JwtUtil;
import com.yys.bigevent.utils.Md5Util;
import com.yys.bigevent.utils.ThreadLocalUtil;
import jakarta.validation.constraints.Pattern;
import org.hibernate.validator.constraints.URL;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.ClusterOperations;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.data.redis.core.ValueOperations;
import org.springframework.util.StringUtils;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/user")
@Validated
public class UserController {

    @Autowired
    private UserService userService;

    @Autowired
    private StringRedisTemplate stringRedisTemplate;

    @PostMapping("/register")
    public Result register(@Pattern(regexp = "^\\S{5,16}$") String username, @Pattern(regexp = "^\\S{5,16}$") String password) {


        //查询用户是否已存在
        User u = userService.findByUserName(username);
        if (u == null) {
            //没有被占用
            //注册
            userService.register(username, password);
            return Result.success();
        } else {
            //被占用
            return Result.error("用户名已被占用");
        }
    }


    //登录
    @PostMapping("/login")
    public Result login(@Pattern(regexp = "^\\S{5,16}$") String username, @Pattern(regexp = "^\\S{5,16}$") String password) {


        //查询用户
        User u = userService.findByUserName(username);
        if (u == null) {
            //用户不存在
            return Result.error("用户不存在");
        } else {
            //用户存在
            //密码校验
            if (u.getPassword().equals(Md5Util.getMD5String(password))) {

                Map<String, Object> claims = new HashMap<String, Object>();
                claims.put("id", u.getId());
                claims.put("username", u.getUsername());
                //生成token
                String token = JwtUtil.genToken(claims);

                //将token保存到redis中
                ValueOperations<String, String> ops = stringRedisTemplate.opsForValue();
                ops.set(token, token, 1, java.util.concurrent.TimeUnit.DAYS);


                //密码正确
                return Result.success(token);
            } else {
                //密码错误
                return Result.error("密码错误");
            }
        }
    }


    //获取用户信息
    @GetMapping("/userInfo")
    public Result info(@RequestHeader(name = "Authorization") String token) {

        //根据用户名查询用户
       /* Map<String, Object> map = JwtUtil.parseToken(token);
        String username = (String) map.get("username");*/

        Map<String, Object> map = ThreadLocalUtil.get();
        String username = (String) map.get("username");

        User user = userService.findByUserName(username);
        return Result.success(user);
    }

    //更新用户信息
    @PutMapping("/update")
    public Result update(@RequestBody @Validated User user) {
        //更新用户信息
        userService.updateUserInfo(user);
        return Result.success();
    }

    @PatchMapping("/updateAvatar")
    public Result updateAvatar(@URL @RequestParam("avatarUrl") String avatarUrl) {


        userService.updateAvatar(avatarUrl);


        return Result.success();
    }

    @PatchMapping("/updatePwd")
    public Result updatePassword(@RequestBody Map<String, String> params, @RequestHeader(name = "Authorization") String token) {

        //校验参数
        String oldPwd = params.get("old_pwd");
        String newPwd = params.get("new_pwd");
        String rePwd = params.get("re_pwd");
        if (!StringUtils.hasLength(oldPwd) || !StringUtils.hasLength(newPwd) || !StringUtils.hasLength(rePwd)) {
            return Result.error("缺少必要参数");
        }

        if (!newPwd.equals(rePwd)) {
            return Result.error("两次输入的密码不一致");
        }

        if(newPwd.equals(oldPwd)){
            return Result.error("新密码不能与原密码相同");
        }

        //获取原密码，查看是否匹配
        Map<String, Object> map = ThreadLocalUtil.get();
        String username = (String) map.get("username");

        User LoginUser = userService.findByUserName(username);
        String md5String = Md5Util.getMD5String(oldPwd);
        if (!LoginUser.getPassword().equals(md5String)) {
            return Result.error("原密码不匹配");
        }


        //调用service完成密码更新
        userService.updatePwd(newPwd);

        //删除redis中对应的token
        ValueOperations<String, String> ops = stringRedisTemplate.opsForValue();
        ops.getOperations().delete(token);


        return Result.success();


    }


}