package com.example.SAEP.GestaoEstoque.global;

import com.auth0.jwt.exceptions.JWTCreationException;
import com.auth0.jwt.exceptions.JWTVerificationException;
import com.example.SAEP.GestaoEstoque.exceptions.produto.EstoqueInsuficienteException;
import com.example.SAEP.GestaoEstoque.exceptions.produto.ProdutoNotFoundException;
import com.example.SAEP.GestaoEstoque.exceptions.user.BusinessException;
import com.example.SAEP.GestaoEstoque.exceptions.user.UserNotFoundException;
import jakarta.validation.ConstraintViolationException;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    //===================================== User =====================================
    @ExceptionHandler(UserNotFoundException.class)
    public ResponseEntity<ResponseDTO> handleUserNotFoundException(UserNotFoundException e){
        return ResponseEntity.status(404)
                .body(new ResponseDTO(e.getMessage()));
    }

    //===================================== Auth =====================================
    @ExceptionHandler(BusinessException.class)
    public ResponseEntity<ResponseDTO> handleBusinessException(BusinessException e){
        return ResponseEntity.status(404)
                .body(new ResponseDTO(e.getMessage()));
    }

    @ExceptionHandler(JWTCreationException.class)
    public ResponseEntity<ResponseDTO> handleJWTCreation(JWTCreationException e){
        return ResponseEntity.status(404)
                .body(new ResponseDTO(e.getMessage()));
    }

    @ExceptionHandler(JWTVerificationException.class)
    public ResponseEntity<ResponseDTO> handleJWTVerification(JWTVerificationException e){
        return ResponseEntity.status(404)
                .body(new ResponseDTO(e.getMessage()));
    }
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ResponseDTO> handleValidation(MethodArgumentNotValidException ex) {
        Map<String, String> errors = new HashMap<>();

        ex.getBindingResult().getFieldErrors().forEach(error ->
                errors.put(error.getField(), error.getDefaultMessage())
        );

        return ResponseEntity.badRequest()
                .body(new ResponseDTO("Not valid argument", errors));
    }

    @ExceptionHandler(ConstraintViolationException.class)
    public ResponseEntity<ResponseDTO> handleConstraintViolation(ConstraintViolationException ex){
        Map<String, String> errors = new HashMap<>();
        ex.getConstraintViolations().forEach(cv ->
                errors.put(cv.getPropertyPath().toString(), cv.getMessage())
        );
        return ResponseEntity.badRequest()
                .body(new ResponseDTO("Invalid parameter", errors));

    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ResponseDTO> handleHttpMessageNotReadableException(HttpMessageNotReadableException ex){
        return ResponseEntity.badRequest()
                .body(new ResponseDTO("Invalid JSON or invalid value"));

    }

    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<ResponseDTO> handleTypeMismatch(MethodArgumentTypeMismatchException ex) {
        return ResponseEntity.badRequest()
                .body(new ResponseDTO("Tipo de valor inválido para o campo: " + ex.getName()));
    }

    @ExceptionHandler(ProdutoNotFoundException.class)
    public ResponseEntity<ResponseDTO> handleProdutoNotFound(ProdutoNotFoundException e) {
        return ResponseEntity.status(404).body(new ResponseDTO(e.getMessage()));
    }

    @ExceptionHandler(EstoqueInsuficienteException.class)
    public ResponseEntity<ResponseDTO> handleEstoqueInsuficiente(EstoqueInsuficienteException e) {
        return ResponseEntity.status(400).body(new ResponseDTO(e.getMessage()));
    }


}