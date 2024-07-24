package com.netease.game_quiz.interceptor;

import com.netease.game_quiz.common.context.BaseContext;
import com.netease.game_quiz.common.exception.BaseException;
import com.netease.game_quiz.common.properties.JwtProperties;
import com.netease.game_quiz.common.utils.JwtUtil;
import io.jsonwebtoken.Claims;
import io.swagger.models.auth.In;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.method.HandlerMethod;
import org.springframework.web.servlet.HandlerInterceptor;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * jwt令牌校验的拦截器
 */
@Component
@Slf4j
public class JwtTokenAdminInterceptor implements HandlerInterceptor {

    @Autowired
    private JwtProperties jwtProperties;

    /**
     * 校验jwt
     *
     * @param request
     * @param response
     * @param handler
     * @return
     * @throws Exception
     */
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        //判断当前拦截到的是Controller的方法还是其他资源
        if (!(handler instanceof HandlerMethod)) {
            //当前拦截到的不是动态方法，直接放行
            return true;
        }

        //1、从请求头中获取令牌
        String token = request.getHeader(jwtProperties.getAdminTokenName());

        //2、校验令牌
        try {
            log.info("jwt校验:{}", token);
            Claims claims = JwtUtil.parseJWT(jwtProperties.getAdminSecretKey(), token);
            Integer adminId = Integer.valueOf(claims.get("adminId").toString());
            log.info("当前管理员id：{}", adminId);

//            将用户id存储到ThreadLocal
            BaseContext.setCurrentId(adminId);
            //3、通过，放行
            return true;
        } catch (Exception ex) {
            //4、不通过，响应401状态码
            throw new BaseException("身份校验失败，请重新登录！");
//            response.setStatus(401);
//            return false;
        }
    }


}

//class Solution {
//    public:
//    int rob(TreeNode* root) {
//        if (root == NULL) return 0;
//        if (root->left == NULL && root->right == NULL) return root->val;
//        // 偷父节点
//        int val1 = root->val;
//        if (root->left) val1 += rob(root->left->left) + rob(root->left->right); // 跳过root->left，相当于不考虑左孩子了
//        if (root->right) val1 += rob(root->right->left) + rob(root->right->right); // 跳过root->right，相当于不考虑右孩子了
//        // 不偷父节点
//        int val2 = rob(root->left) + rob(root->right); // 考虑root的左右孩子
//        return max(val1, val2);
//    }
//};
