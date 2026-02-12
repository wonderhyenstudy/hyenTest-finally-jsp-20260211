package com.busanit501.hyen780615serverprogram.todo.domain;
import lombok.*;
import java.time.LocalDate;
@Getter 
@ToString   
@Builder
@NoArgsConstructor  
@AllArgsConstructor
public class TodoVO {
    private Long tno;
    private String title;
    private LocalDate dueDate;
    private boolean finished;
}
