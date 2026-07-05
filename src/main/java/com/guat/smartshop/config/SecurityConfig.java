package com.guat.smartshop.config;

import com.guat.smartshop.security.CustomUserDetailsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.session.SessionRegistry;
import org.springframework.security.core.session.SessionRegistryImpl;
import org.springframework.security.crypto.password.NoOpPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.session.HttpSessionEventPublisher;

/**
 * Spring Security 安全配置
 * - 自定义登录页面
 * - 数据库读取账号和角色
 * - URL 路径权限拦截
 * - ROLE_admin 拥有全部权限，并可使用管理员专属产品管理
 * - ROLE_normal 只能使用商品管理，并允许新增商品
 */
@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Autowired
    private CustomUserDetailsService customUserDetailsService;

    /**
     * 密码编码器
     * 使用 NoOpPasswordEncoder 匹配明文密码
     */
    @Bean
    public PasswordEncoder passwordEncoder() {
        return NoOpPasswordEncoder.getInstance();
    }

    /**
     * SessionRegistry Bean —— maximumSessions 必需
     */
    @Bean
    public SessionRegistry sessionRegistry() {
        return new SessionRegistryImpl();
    }

    /**
     * HttpSessionEventPublisher —— session 事件监听必需
     */
    @Bean
    public HttpSessionEventPublisher httpSessionEventPublisher() {
        return new HttpSessionEventPublisher();
    }

    /**
     * 安全过滤链
     */
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                // 禁用 CSRF（开发环境，生产环境需开启）
                .csrf(AbstractHttpConfigurer::disable)

                // 允许同源 iframe 嵌入（后台首页使用 iframe 布局）
                .headers(headers -> headers.frameOptions(frameOptions -> frameOptions.sameOrigin()))

                // 配置用户详情服务
                .userDetailsService(customUserDetailsService)

                // 授权拦截规则
                .authorizeHttpRequests(auth -> auth
                        // 静态资源允许所有访问
                        .requestMatchers("/css/**", "/js/**", "/img/**", "/favicon.ico").permitAll()
                        // 登录和注册页面允许所有访问
                        .requestMatchers("/login", "/doLogin", "/register", "/doRegister").permitAll()
                        // 首页框架允许所有已登录用户访问，数据概览页仅管理员可见
                        .requestMatchers("/index").authenticated()
                        .requestMatchers("/welcome").hasRole("admin")
                        .requestMatchers("/").authenticated()
                        // 商品管理：普通用户和管理员均可查看、详情、新增；编辑和删除仅管理员可用
                        .requestMatchers("/product/list", "/product/detail/**", "/product/add").hasAnyRole("admin", "normal")
                        .requestMatchers("/product/edit", "/product/edit/**", "/product/delete/**").hasRole("admin")
                        // 产品管理：管理员专属功能
                        .requestMatchers("/admin/product/**").hasRole("admin")
                        // 分类管理全部仅对 ROLE_admin 开放
                        .requestMatchers("/category/**").hasRole("admin")
                        // 订单管理仅对 ROLE_admin 开放
                        .requestMatchers("/order/**").hasRole("admin")
                        // 用户管理仅对 ROLE_admin 开放
                        .requestMatchers("/user/**").hasRole("admin")
                        // 操作日志仅对 ROLE_admin 开放
                        .requestMatchers("/log/**").hasRole("admin")
                        // 其他请求需要认证
                        .anyRequest().authenticated()
                )

                // 配置登录
                .formLogin(form -> form
                        // 自定义登录页面
                        .loginPage("/login")
                        // 登录处理接口
                        .loginProcessingUrl("/doLogin")
                        // 登录成功后跳转
                        .defaultSuccessUrl("/index", true)
                        // 登录失败后跳转
                        .failureUrl("/login?error=true")
                        // 用户名参数名
                        .usernameParameter("username")
                        // 密码参数名
                        .passwordParameter("password")
                        // 允许所有用户访问登录页面
                        .permitAll()
                )

                // 配置退出登录
                .logout(logout -> logout
                        .logoutUrl("/logout")
                        .logoutSuccessUrl("/login?logout=true")
                        .invalidateHttpSession(true)
                        .clearAuthentication(true)
                        .permitAll()
                )

                // 会话管理
                .sessionManagement(session -> session
                        .sessionCreationPolicy(SessionCreationPolicy.IF_REQUIRED)
                        .maximumSessions(1)
                        .sessionRegistry(sessionRegistry())
                        .expiredUrl("/login?expired=true")
                );

        return http.build();
    }
}
