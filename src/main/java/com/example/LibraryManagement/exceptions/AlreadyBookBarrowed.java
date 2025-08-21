package com.example.LibraryManagement.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(value=HttpStatus.CONFLICT)
public class AlreadyBookBarrowed extends RuntimeException{
   public  AlreadyBookBarrowed(String msg){
        super(msg);
    }
}
