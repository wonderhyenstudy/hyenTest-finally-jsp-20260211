package com.busanit501.hyen780615serverprogram.todo.listener;
import com.busanit501.hyen780615serverprogram.todo.dao.ConnectionUtil;
import lombok.extern.log4j.Log4j2;
import javax.servlet.ServletContextEvent;
import javax.servlet.ServletContextListener;
import javax.servlet.annotation.WebListener;

@Log4j2
@WebListener 
public class TodoContextListener implements ServletContextListener {
    @Override
    public void contextInitialized(ServletContextEvent sce) {
        log.info("웹 애플리케이션 시작! (여기서 DB 미리 연결 등을 할 수도 있음)");
    }
    @Override
    public void contextDestroyed(ServletContextEvent sce) {
        log.info("웹 애플리케이션 종료 감지! 자원을 해제합니다.");
        ConnectionUtil.INSTANCE.closePool();
    }
}
