package com.busanit501.hyen780615serverprogram.todo.controller;


import com.busanit501.hyen780615serverprogram.todo.service.TodoService;
import lombok.extern.log4j.Log4j2;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
@Log4j2
@WebServlet(name="TodoDeleteController", urlPatterns = "/todo/delete")
public class TodoDeleteController extends HttpServlet {
    // 어떻게 보여줄꺼야???
    //doGet / doPost

    private TodoService todoService = TodoService.INSTANCE;
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String tnoStr = req.getParameter("tno");
        Long tno = Long.parseLong(tnoStr);

        try {
            todoService.remove(tno);
        }catch (Exception e){
            log.error(e.getMessage());
            throw new ServletException("삭제 오류");
        }

        resp.sendRedirect("/todo/list");
    }
}
