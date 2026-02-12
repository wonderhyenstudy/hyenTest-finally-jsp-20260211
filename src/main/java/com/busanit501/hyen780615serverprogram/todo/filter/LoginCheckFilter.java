package com.busanit501.hyen780615serverprogram.todo.filter;
import com.busanit501.hyen780615serverprogram.todo.dto.MemberDTO;
import com.busanit501.hyen780615serverprogram.todo.service.MemberService;
import lombok.extern.log4j.Log4j2;
import javax.servlet.*;
import javax.servlet.annotation.WebFilter;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
@Log4j2
@WebFilter(urlPatterns = {"/todo/*"})
public class LoginCheckFilter implements Filter {
    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
        Filter.super.init(filterConfig);
    }
    @Override
    public void doFilter(ServletRequest servletRequest,ServletResponse servletResponse,FilterChain filterChain) throws IOException, ServletException {
        log.info("자동 로그인 확인  순서1 체크 필터 1, 테스트");
        HttpServletRequest req = (HttpServletRequest) servletRequest;
        HttpServletResponse resp = (HttpServletResponse) servletResponse;
        HttpSession session = req.getSession();
        if(session.isNew()){
            log.info("JSESSIONID 쿠키가 새롭게 만들어진 사용자");
            resp.sendRedirect("/login");
        }
        if(session.getAttribute("loginInfo") != null) {
            log.info("로그인 정보가 없는 사용자입니다.");
            filterChain.doFilter(servletRequest, servletResponse);
            return;
        }
        Cookie cookie = findCookie(req.getCookies(), "remember-me");
        log.info("자동 로그인 확인  순서2 체크 필터, 쿠키 확인cookie : " + cookie);
        if(cookie == null) {
            resp.sendRedirect("/login");
            return;
        }
        String uuid = cookie.getValue();
        log.info("자동 로그인 확인  순서3 체크 필터, uuid 확인 uuid : " + uuid);
        try {
            MemberDTO memberDTO = MemberService.INSTANCE.getByUUID(uuid);
            log.info("필터 검사에서, 자동로그인 체크후, uuid 로 유저 검색 결과 memberDTO  확인 : " + memberDTO);
            if (memberDTO == null) {
                resp.sendRedirect("/login");
                return;
            }
            session.setAttribute("loginInfo", memberDTO);
            filterChain.doFilter(servletRequest, servletResponse);
        }catch (Exception e) {
            e.printStackTrace();
            resp.sendRedirect("/login");
        }
    }
    private Cookie findCookie(Cookie[] cookies, String cookieName) {
        Cookie targetCookie = null;
        if(cookies != null && cookies.length > 0) {
            for(Cookie ck: cookies) {
                if(ck.getName().equals(cookieName)) {
                    targetCookie = ck;
                    break;
                } 
            } 
        }
        return targetCookie;
    }
    @Override
    public void destroy() {
        Filter.super.destroy();
    }
}
