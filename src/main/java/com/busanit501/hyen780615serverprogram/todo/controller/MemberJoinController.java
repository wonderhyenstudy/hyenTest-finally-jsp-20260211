package com.busanit501.hyen780615serverprogram.todo.controller;

import com.busanit501.hyen780615serverprogram.todo.dto.MemberDTO;
import com.busanit501.hyen780615serverprogram.todo.service.MemberService;
import lombok.extern.log4j.Log4j2;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@Log4j2
@WebServlet(name="MemberJoinController", urlPatterns = "/join")
public class MemberJoinController extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.getRequestDispatcher("/WEB-INF/join.jsp").forward(req, resp);
    }
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        MemberDTO memberDTO = MemberDTO.builder()
            .mid(req.getParameter("mid"))
            .mpw(req.getParameter("mpw"))
            .mname(req.getParameter("mname"))
            .build();
        try {
            MemberService.INSTANCE.register(memberDTO);
            resp.sendRedirect("/login?result=success");
        } catch (Exception e) {
            log.error(e.getMessage());
            resp.sendRedirect("/join?result=error");
        }
    }
}