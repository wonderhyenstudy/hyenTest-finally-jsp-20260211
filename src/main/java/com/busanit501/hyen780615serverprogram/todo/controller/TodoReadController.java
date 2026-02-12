package com.busanit501.hyen780615serverprogram.todo.controller;
import com.busanit501.hyen780615serverprogram.todo.dto.TodoDTO;
import com.busanit501.hyen780615serverprogram.todo.service.TodoService;
import lombok.extern.log4j.Log4j2;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
@Log4j2
@WebServlet(name="TodoReadController", urlPatterns = "/todo/read")
public class TodoReadController extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        System.out.println("상세보기화면을 뿌려줘");
        try {
            Long tno = Long.parseLong(req.getParameter("tno"));
            TodoDTO todoDTO = TodoService.INSTANCE.get(tno);
            req.setAttribute("dto", todoDTO);
            req.getRequestDispatcher("/WEB-INF/todo/read.jsp").forward(req, resp);
        }catch (Exception e){
            log.error(e.getMessage());
            throw new ServletException("read error");
        }
    }
}
