package br.com.fiap.equilibrio.controller;

import br.com.fiap.equilibrio.util.BusinessException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.support.RequestContextUtils;

import jakarta.servlet.http.HttpServletRequest;
import java.util.List;
import java.util.stream.Collectors;

@ControllerAdvice
public class GlobalExceptionHandler {

    private static final Logger logger = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    @ExceptionHandler(BusinessException.class)
    public ModelAndView handleBusinessException(BusinessException ex, HttpServletRequest request) {
        String referer = request.getHeader("Referer");
        if (referer == null || referer.isBlank()) referer = "/app";
        var flashMap = RequestContextUtils.getOutputFlashMap(request);
        if (flashMap != null) flashMap.put("errorMessage", ex.getMessage());
        return new ModelAndView("redirect:" + referer);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ModelAndView handleValidationException(MethodArgumentNotValidException ex, HttpServletRequest request) {
        List<FieldError> fieldErrors = ex.getBindingResult().getFieldErrors();
        String message = fieldErrors.stream()
                .map(fe -> fe.getField() + ": " + fe.getDefaultMessage())
                .collect(Collectors.joining("; "));
        String referer = request.getHeader("Referer");
        if (referer == null || referer.isBlank()) referer = "/app";
        var flashMap = RequestContextUtils.getOutputFlashMap(request);
        if (flashMap != null) flashMap.put("errorMessage", message);
        return new ModelAndView("redirect:" + referer);
    }

    @ExceptionHandler(Exception.class)
    public ModelAndView handleGenericException(Exception ex, HttpServletRequest request) {
        logger.error("Unhandled exception caught", ex);
        String referer = request.getHeader("Referer");
        if (referer == null || referer.isBlank()) referer = "/app";
        var flashMap = RequestContextUtils.getOutputFlashMap(request);
        if (flashMap != null) flashMap.put("errorMessage", "Ocorreu um erro inesperado. Tente novamente.");
        return new ModelAndView("redirect:" + referer);
    }
}
