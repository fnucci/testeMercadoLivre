package com.testemeli.br.testeMercadoLivre.exception.handlers;

import com.testemeli.br.testeMercadoLivre.exception.ProdutoException;
import com.testemeli.br.testeMercadoLivre.exception.ProdutoInvalidoException;
import com.testemeli.br.testeMercadoLivre.exception.ProdutoNotFountException;
import com.testemeli.br.testeMercadoLivre.exception.utils.ApiErrorArray;
import com.testemeli.br.testeMercadoLivre.exception.utils.ApiErrorBuilder;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class ProdutoExceptionHandler {

    @ExceptionHandler(ProdutoNotFountException.class)
    public ResponseEntity<ApiErrorArray> handleProdutoNotFound(ProdutoNotFountException ex, HttpServletRequest request) {
        return buildErrorResponse(HttpStatus.NOT_FOUND, ex, request);
    }

    @ExceptionHandler(ProdutoInvalidoException.class)
    public ResponseEntity<ApiErrorArray> handleProdutoBadRequest(ProdutoInvalidoException ex, HttpServletRequest request) {
        return buildErrorResponse(HttpStatus.BAD_REQUEST, ex, request);
    }

    @ExceptionHandler(ProdutoException.class)
    public ResponseEntity<ApiErrorArray> handleProdutoServerError(ProdutoException ex, HttpServletRequest request) {
        return buildErrorResponse(HttpStatus.INTERNAL_SERVER_ERROR, ex, request);
    }

    private ResponseEntity<ApiErrorArray> buildErrorResponse(HttpStatus status, Exception ex, HttpServletRequest request) {
        return ApiErrorBuilder.build(status, ex.getMessage(), request);
    }

}