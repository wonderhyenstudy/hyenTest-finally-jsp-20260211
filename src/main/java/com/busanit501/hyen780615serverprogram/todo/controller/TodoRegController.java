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
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
@Log4j2
@WebServlet(name="TodoRegController", urlPatterns = "/todo/register")
public class TodoRegController extends HttpServlet {
    private TodoService todoService = TodoService.INSTANCE;
    private final DateTimeFormatter DATEFORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd");
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        System.out.println("등록화면을 뿌려줘");
        log.info("/todo/register, 글작성 폼 임시화면 get으로 요청 처리함. ");
        req.getRequestDispatcher("/WEB-INF/todo/reg.jsp").forward(req, resp);
    }
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        log.info("todo/register 글쓰기 로직 처리하는 곳입니다.");
        TodoDTO todoDTO = TodoDTO.builder()
                .title(req.getParameter("title"))
                .dueDate(LocalDate.parse(req.getParameter("dueDate"),DATEFORMATTER))
                .build();
        try {
            todoService.register(todoDTO);
        }catch (Exception e){
            e.printStackTrace();
        }
        resp.sendRedirect("/todo/list");
    }
}
