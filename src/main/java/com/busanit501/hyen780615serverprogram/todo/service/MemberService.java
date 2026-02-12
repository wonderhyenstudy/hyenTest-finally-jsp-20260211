package com.busanit501.hyen780615serverprogram.todo.service;
import com.busanit501.hyen780615serverprogram.todo.dao.MemberDAO;
import com.busanit501.hyen780615serverprogram.todo.domain.MemberVO;
import com.busanit501.hyen780615serverprogram.todo.dto.MemberDTO;
import com.busanit501.hyen780615serverprogram.todo.util.MapperUtil;
import lombok.extern.log4j.Log4j2;
import org.modelmapper.ModelMapper;
@Log4j2
public enum MemberService {
    INSTANCE;
    private MemberDAO dao;
    private ModelMapper modelMapper;
    MemberService() {
        dao = new MemberDAO();
        modelMapper = MapperUtil.INSTANCE.get();
    }
    public MemberDTO login(String mid, String mpw) throws Exception {
        MemberVO vo = dao.getWithPassword(mid, mpw);
        MemberDTO memberDTO = modelMapper.map(vo,MemberDTO.class);
        return memberDTO;
    }
    public void updateUuid(String mid, String uuid) throws Exception {
        dao.updateUuid(mid,uuid);
    }
    public MemberDTO getByUUID(String uuid) throws Exception {
        MemberVO memberVO = dao.selectUUID(uuid);
        MemberDTO memberDTO = modelMapper.map(memberVO,MemberDTO.class);
        return memberDTO;
    }

    public void register(MemberDTO memberDTO) throws Exception {
        MemberVO vo = modelMapper.map(memberDTO, MemberVO.class);
        dao.insert(vo);
    }
}
