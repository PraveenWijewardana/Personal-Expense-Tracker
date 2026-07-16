package com.example.Personal_Expense_Tracker.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.http.HttpStatus;

import java.time.LocalTime;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class ResponseDto<T> {
    HttpStatus code;
    T data;
    String msg;
    LocalTime time;
}
