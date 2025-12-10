package com.tcs.assign.exception;



import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
 
@ControllerAdvice
public class GlobalExceptionHandler extends ResponseEntityExceptionHandler {
 
    @ExceptionHandler(AccountNotFoundException.class)
    public String handleAccountNotFound(AccountNotFoundException ex, Model model) {
        model.addAttribute("error", ex.getMessage());
        return "error";
    }
 
    @ExceptionHandler({InsufficientBalanceException.class, InvalidAmountException.class, InvalidArgumentsException.class})
    public String handleBadRequest(RuntimeException ex, Model model) {
        model.addAttribute("error", ex.getMessage());
        return "error";
    }
 
    @ExceptionHandler(Exception.class)
    public String handleOther(Exception ex, Model model){
        model.addAttribute("error", "Unexpected error: " + ex.getMessage());
        return "error";
    }
}
 