package com.ptit.exercise_05.exception;

import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.multipart.MaxUploadSizeExceededException;

@ControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(IllegalStateException.class)
    public String handleIllegalStateException(IllegalStateException ex, Model model) {
        String message = ex.getMessage();
        if (message != null && (message.contains("exceeds maximum size") || message.contains("exceeds the configured maximum"))) {
            model.addAttribute("errorMessage", "Lỗi: Dung lượng file Banner quá lớn (Vượt mức 10MB)!");
            return "error/upload-error";
        }
        model.addAttribute("errorMessage", "Đã xảy ra lỗi hệ thống: " + ex.getMessage());
        return "error/general-error";
    }

    @ExceptionHandler(MaxUploadSizeExceededException.class)
    public String handleMaxSizeException(MaxUploadSizeExceededException exc, Model model) {
        model.addAttribute("errorMessage", "Lỗi: File tải lên vượt quá giới hạn 10MB của hệ thống!");
        return "error/upload-error";
    }
}