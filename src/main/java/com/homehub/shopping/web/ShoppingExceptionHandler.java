package com.homehub.shopping.web;

import com.homehub.shopping.application.exception.ShoppingResourceNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class ShoppingExceptionHandler {

    @ExceptionHandler(ShoppingResourceNotFoundException.class)
    public ProblemDetail handleNotFound(
            ShoppingResourceNotFoundException exception) {

        ProblemDetail problem =
                ProblemDetail.forStatusAndDetail(
                        HttpStatus.NOT_FOUND,
                        exception.getMessage()
                );

        problem.setTitle("Shopping resource not found");

        return problem;
    }
}