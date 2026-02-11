package com.busanit501.hyen780615serverprogram.todo.service;

import com.busanit501.hyen780615serverprogram.todo.dao.TodoDAO;
import com.busanit501.hyen780615serverprogram.todo.domain.TodoVO;
import com.busanit501.hyen780615serverprogram.todo.dto.TodoDTO;
import com.busanit501.hyen780615serverprogram.todo.util.MapperUtil;
import lombok.extern.log4j.Log4j2;
import org.modelmapper.ModelMapper;

import java.util.List;
import java.util.stream.Collectors;

@Log4j2
public enum TodoService {
    // 클래스가 메모리에 딱 한번만 생성되도록 함
    INSTANCE;
    // DB 서버에 작업을 시키는 클래스를 가져오기
    private TodoDAO dao;

    // DTO <- VO 클래스를 변환 해주는 기능 클래스
    // MapperUtil 사용
    // 서로 다른 클래스(예: Domain/VO와 DTO) 사이에 필드 이름이 같으면,
    // 일일이 get/set을 호출하지 않아도 데이터를 자동으로 복사해서 새로운 객체로 만들어주는 아주 편리한 라이브러리
    private ModelMapper modelMapper;
    
    // 생성자
    TodoService() {
        dao = new TodoDAO();
        modelMapper = MapperUtil.INSTANCE.get();
    }

    // 1. 등록하기 register
    public void register(TodoDTO todoDTO) throws Exception{
        TodoVO todoVO = modelMapper.map(todoDTO, TodoVO.class);
        log.info("TodoService에서 register 작업중, 변환 결과 확인 todoVO : " + todoVO);
        dao.insert(todoVO);
    }


    // 2. 목록 listAll
    public List<TodoDTO> listAll() throws Exception {
        // 1. 넣어둘 배열공간 생성
        List<TodoVO> voList = dao.selectAll();
        List<TodoDTO> dtoList = voList.stream()
                .map(vo -> modelMapper.map(vo, TodoDTO.class))
                .collect(Collectors.toList());

        return dtoList;
    }


    // 3. 한개만 조회 get
    public TodoDTO get(Long tno) throws Exception{
        //객체생성
        TodoDTO dto = new TodoDTO();
        //DB로부터 전달 받아서 사용
        TodoVO todoVO = dao.selectOne(tno);
        //vo -> dto 타입으로, 모델 맵퍼 이용해서, 변환.
        // modelMapper : 자동 복사기
        // "TodoDTO라는 타입(설계도)으로 복사해줘!"
        // modelMapper.map(원본, TodoDTO.class);

        // map. : 복사기의 시작버튼. 데이터 복사를 시작해!
        // todoVO : 복사할 원본. DB에서 가져올 데이터
        // TodoDTO.class : 복사될 대상의 규격.
        TodoDTO todoDTO = modelMapper.map(todoVO, TodoDTO.class);

        return todoDTO;
    }



    // 4. 수정 modify
    public void modify(TodoDTO todoDTO) throws Exception{
        TodoVO todoVO = modelMapper.map(todoDTO , TodoVO.class);
        dao.updateOne(todoVO);
    }

    // 5. 삭제 remove
    public void remove(Long tno) throws Exception {
        dao.deleteOne(tno);
    }



}
