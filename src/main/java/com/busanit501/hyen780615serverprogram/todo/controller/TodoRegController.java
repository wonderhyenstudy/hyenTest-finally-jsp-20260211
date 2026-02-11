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
    // 어떻게 보여줄꺼야???
    //doGet / doPost
    // 서비스의 기능을 가지고 있는 클래스 이용


    private TodoService todoService = TodoService.INSTANCE;
    private final DateTimeFormatter DATEFORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd");


    // 화면 제공
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        System.out.println("등록화면을 뿌려줘");
        log.info("/todo/register, 글작성 폼 임시화면 get으로 요청 처리함. ");
        req.getRequestDispatcher("/WEB-INF/todo/reg.jsp").forward(req, resp);


    }

    // post 처리 담당
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {


        log.info("todo/register 글쓰기 로직 처리하는 곳입니다.");

        // 화면으로부터 전달받은 데이터를, -> DTO 객체 담아서, -> 서비스에 전달.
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
