package com.busanit501.hyen780615serverprogram.todo.controller;
import com.busanit501.hyen780615serverprogram.todo.dto.MemberDTO;
import com.busanit501.hyen780615serverprogram.todo.service.MemberService;
import lombok.extern.log4j.Log4j2;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.UUID;
@Log4j2
@WebServlet(name="LoginController", urlPatterns = "/login")
public class LoginController extends HttpServlet {
    MemberService memberService = MemberService.INSTANCE;
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        log.info("로그인 화면을 제공하는 컨트롤러입니다.");
        req.getRequestDispatcher("/WEB-INF/login.jsp").forward(req,resp);
    }
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String mid = req.getParameter("mid");
        String mpw = req.getParameter("mpw");
        String auto = req.getParameter("auto");
        boolean rememberMe = auto != null && auto.equals("on");
        try {
            MemberDTO memberDTO = memberService.login(mid, mpw);
            if (rememberMe) {
                String uuid = UUID.randomUUID().toString();
                log.info("생성된 uuid 값 확인: " + uuid);
                memberService.updateUuid(mid,uuid);
                memberDTO.setUuid(uuid);
                Cookie rememberCookie = new Cookie("remember-me", uuid);
                rememberCookie.setMaxAge(60 * 60 * 24 * 7);
                rememberCookie.setPath("/");
                resp.addCookie(rememberCookie);
            }
            HttpSession session = req.getSession();
            session.setAttribute("loginInfo", memberDTO);
            resp.sendRedirect("/todo/list");
        } catch (Exception e) {
           resp.sendRedirect("/login?result=error");
        }
    } 
}
