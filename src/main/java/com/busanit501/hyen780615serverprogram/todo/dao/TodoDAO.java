package com.busanit501.hyen780615serverprogram.todo.dao;

import com.busanit501.hyen780615serverprogram.todo.domain.TodoVO;
import lombok.Cleanup;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

// DB 연동 작업. sql 작성 등
// 각 기능들 모음
public class TodoDAO {
    // 1. 등록하기 insert
    public void insert(TodoVO vo) throws Exception {
        // 준비물 : 한개만, DB연결 sql,
        // 1. sql 작성
        String sql = "insert into tbl_menu (title, dueDate, finished) values (?, ? ,?)";
        // 2. DB서버에 연결 + 담아두기
        @Cleanup Connection connection = ConnectionUtil.INSTANCE.getConnection();
        @Cleanup PreparedStatement preparedStatement = connection.prepareStatement(sql);
        preparedStatement.setString(1, vo.getTitle());
        preparedStatement.setDate(2, Date.valueOf(vo.getDueDate()));
        preparedStatement.setBoolean(3, vo.isFinished());
        //조회
        preparedStatement.executeUpdate();

    }

    // 2. 목록 selectAll
    // 여러개 이니깐 클래스 배열로 받아야 한다. 어떤형태로?????? TodoVo 형태로.
    public List<TodoVO> selectAll() throws Exception {
        // 준비물 : 여러개, 배열. DB연결 sql
        // 1. sql 작성 : 조회하는 sql 문
        String sql = "select * from tbl_menu order by tno desc";
        // 2. DB서버에 연결 + 담아두기
        // DB 서버에 연결하는 도구 설정
        @Cleanup Connection connection = ConnectionUtil.INSTANCE.getConnection();
        // sql 문장을 담아 두는 기능
        @Cleanup PreparedStatement preparedStatement = connection.prepareStatement(sql);
        // sql 문장을 디비 서버에 전달. and 결과 테이블을 받아와서, 담아두기. 읽기 executeQuery
        // 자바가 DB에서 데이터를 한 줄씩 꺼내온 임시 바구니
        @Cleanup ResultSet resultSet = preparedStatement.executeQuery();

        // 3. 데이터베이스 받아온 내용을 리스트로 변환
        // 임시로 담아둘 리스트 선언
        // 완성된 vo 그릇들을 차곡차곡 쌓아놓은 배달 박스
        List<TodoVO> list = new ArrayList<>();
        // 받아온 list 를 반복문으로 돌려~
        while(resultSet.next()) { //한줄씩 넣어
            // 1. 조립대(builder)를 불러서 데이터를 하나씩 끼워 맞춤
            // 자바가 이해할 수 있는 '객체' 형태의 그릇
            TodoVO vo = TodoVO.builder()
                    // DB에서 꺼내 온 값을 vo 에다 넣을꺼야~
                    .tno(resultSet.getLong("tno")) //DB 창고에서 tno라는 숫자를 하나 꺼내와!
                    .title(resultSet.getString("title"))
                    // toLocalDate : 방금 꺼낸 옛날 날짜를 현대적인 LocalDate 타입으로 변신
                    .dueDate(resultSet.getDate("dueDate").toLocalDate())
                    .finished(resultSet.getBoolean("finished"))
                    .build(); // 2. 조립 완료! (진짜 객체가 생성됨)
            // 3. 완성된 vo를 바구니에 담음
            list.add(vo); //Array의 문법. 꺼내온 한줄 vo를 배열객체 list에 넣어
        }


        return list;


    }

    // 3. 한개만 조회 selectOne
    public TodoVO selectOne(Long tno) throws Exception{
        // 준비물 : 한개만
        // 준비물 : 여러개, 배열. DB연결 sql
        // 1. sql 작성 : 조회하는 sql 문
        String sql = "select * from tbl_menu where tno = ?";
        // 2. DB서버에 연결 + 담아두기
        // DB 서버에 연결하는 도구 설정
        @Cleanup Connection connection = ConnectionUtil.INSTANCE.getConnection();
        // sql 문장을 담아 두는 기능
        @Cleanup PreparedStatement preparedStatement = connection.prepareStatement(sql);

        // 와일드 카드 값을 추가. tno =?
        preparedStatement.setLong(1,tno);


        // sql 문장을 디비 서버에 전달. and 결과 테이블을 받아와서, 담아두기. 읽기 executeQuery
        // 자바가 DB에서 데이터를 한 줄씩 꺼내온 임시 바구니
        @Cleanup ResultSet resultSet = preparedStatement.executeQuery();

        // 1줄씩 읽어와
        resultSet.next();
        // 1. 조립대(builder)를 불러서 데이터를 하나씩 끼워 맞춤
        // 자바가 이해할 수 있는 '객체' 형태의 그릇
        TodoVO vo = TodoVO.builder()
            // DB에서 꺼내 온 값을 vo 에다 넣을꺼야~
            .tno(resultSet.getLong("tno")) //DB 창고에서 tno라는 숫자를 하나 꺼내와!
            .title(resultSet.getString("title"))
            // toLocalDate : 방금 꺼낸 옛날 날짜를 현대적인 LocalDate 타입으로 변신
            .dueDate(resultSet.getDate("dueDate").toLocalDate())
            .finished(resultSet.getBoolean("finished"))
            .build(); // 2. 조립 완료! (진짜 객체가 생성됨)
        // 3. 완성된 vo를 바구니에 담음

        return vo;
    }

    // 4. 수정 updateOne
    public void updateOne(TodoVO todoVO) throws Exception{
        // 준비물 : 한개만
        String sql = "update tbl_menu set title = ?, dueDate = ?, finished = ? where tno = ?";
        // 2. DB서버에 연결 + 담아두기
        // DB 서버에 연결하는 도구 설정
        @Cleanup Connection connection = ConnectionUtil.INSTANCE.getConnection();
        // sql 문장을 담아 두는 기능
        @Cleanup PreparedStatement preparedStatement = connection.prepareStatement(sql);

        preparedStatement.setString(1, todoVO.getTitle());
        preparedStatement.setDate(2, Date.valueOf(todoVO.getDueDate()));
        preparedStatement.setBoolean(3, todoVO.isFinished());
        preparedStatement.setLong(4, todoVO.getTno());

        preparedStatement.executeUpdate();

    }

    // 5. 삭제 deleteOne
    public void deleteOne(Long tno) throws Exception{
        String sql = "delete from tbl_menu where tno = ?";
        @Cleanup Connection connection = ConnectionUtil.INSTANCE.getConnection();
        @Cleanup PreparedStatement preparedStatement = connection.prepareStatement(sql);
        preparedStatement.setLong(1,tno);
        preparedStatement.executeUpdate();


    }


}
