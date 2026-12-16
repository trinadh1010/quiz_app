package com.trinadh.quizapp.model;


import lombok.Data;
import lombok.RequiredArgsConstructor;

@Data
@RequiredArgsConstructor
public class ResponseWrapper {
    private Integer id;
    private String response;
}
