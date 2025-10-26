package com.ghm.guesthousemanagementsystem.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;

@RestControllerAdvice
public class GlobalExceptionHandler {

    private final ObjectMapper objectMapper = new ObjectMapper();

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<String> handleNotFound(ResourceNotFoundException ex){
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(createJsonError(ex.getMessage()));
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<String> handleGeneral(Exception ex){
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(createJsonError("Oops something went wrong: " + ex.getMessage()));
    }

    private String createJsonError(String message) {
        try {
            ObjectNode errorNode = objectMapper.createObjectNode();
            errorNode.put("error", message);
            return objectMapper.writeValueAsString(errorNode);
        } catch (Exception e) {
            return "{\"error\": \"" + message + "\"}";
        }
    }
}
