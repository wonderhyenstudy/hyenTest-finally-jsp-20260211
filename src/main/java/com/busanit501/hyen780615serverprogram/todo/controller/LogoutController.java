package com.busanit501.hyen780615serverprogram.todo.controller;
import lombok.extern.log4j.Log4j2;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
@Log4j2
@WebServlet(name="LogoutController", urlPatterns = "/logout")
public class LogoutController extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)throws ServletException, IOException {
        log.info("로그아웃 처리를 담당하느 doPost 입니다. ");
        HttpSession session = req.getSession();
        session.removeAttribute("loginInfo");
        session.invalidate();
        Cookie rememberCookie = findCookie(req.getCookies(), "remember-me");
        rememberCookie.setMaxAge(0);
        rememberCookie.setPath("/");
        resp.addCookie(rememberCookie);
        resp.sendRedirect("/login");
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
        if(targetCookie == null) {
            targetCookie = new Cookie(cookieName, "");
            targetCookie.setPath("/");
        }
        return targetCookie;
    }
}
