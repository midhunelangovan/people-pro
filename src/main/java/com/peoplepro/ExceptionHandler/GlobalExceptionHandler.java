package com.peoplepro.ExceptionHandler;

import com.peoplepro.ExceptionHandler.Exceptions.AccessDeniedException;
import com.peoplepro.ExceptionHandler.Exceptions.BadRequestException;
import com.peoplepro.ExceptionHandler.Exceptions.ColumnNotFoundException;
import com.peoplepro.ExceptionHandler.Exceptions.DataIntegrityViolationException;
import com.peoplepro.ExceptionHandler.Exceptions.DataNotFoundException;
import com.peoplepro.ExceptionHandler.Exceptions.DataValidationException;
import com.peoplepro.ExceptionHandler.Exceptions.FileFormatException;
import com.peoplepro.ExceptionHandler.Exceptions.FileWriteException;
import com.peoplepro.ExceptionHandler.Exceptions.HeaderNotFoundException;
import com.peoplepro.ExceptionHandler.Exceptions.InvalidDateRangeException;
import com.peoplepro.ExceptionHandler.Exceptions.MissingImplementationException;
import com.peoplepro.ExceptionHandler.Exceptions.NotExcelFileException;
import com.peoplepro.ExceptionHandler.Exceptions.ResourceNotFoundException;
import com.peoplepro.ExceptionHandler.Exceptions.UserException;
import com.peoplepro.ExceptionHandler.Exceptions.UserNameNotFoundException;
import com.peoplepro.ExceptionHandler.Exceptions.ValidationFailedException;
import com.peoplepro.ExceptionHandler.Exceptions.ZonedDateTimeFormatException;
import com.peoplepro.UtilModel.ErrorResponse;
import org.hibernate.exception.ConstraintViolationException;
import org.springframework.context.MessageSource;
import org.springframework.http.HttpStatus;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.MissingRequestHeaderException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.servlet.resource.NoResourceFoundException;

@RestControllerAdvice
public class GlobalExceptionHandler extends BaseException {

    private final MessageSource messageSource;

    GlobalExceptionHandler(MessageSource messageSource) {
        this.messageSource = messageSource;
    }

    @ExceptionHandler({
            BadRequestException.class,
            HeaderNotFoundException.class,
            FileFormatException.class,
            FileWriteException.class,
            ValidationFailedException.class
    })
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public @ResponseBody ErrorResponse handleDataValidationException(BaseException exception) {
        return createErrorResponse(messageSource);
    }


    @ExceptionHandler({
            AccessDeniedException.class
    })
    @ResponseStatus(HttpStatus.METHOD_NOT_ALLOWED)
    public @ResponseBody ErrorResponse handleAccessDeniedException(BaseException exception) {
        return exception.createErrorResponse(messageSource);
    }

    @ExceptionHandler({
            ResourceNotFoundException.class,
            MissingImplementationException.class,
            UserNameNotFoundException.class,
            ColumnNotFoundException.class,
            DataNotFoundException.class,
            NotExcelFileException.class,
            InvalidDateRangeException.class,
            NoResourceFoundException.class
    })
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public @ResponseBody ErrorResponse handleNotFoundException(BaseException exception) {
        return exception.createErrorResponse(messageSource);
    }

    @ExceptionHandler({
            UserException.class,
            DataIntegrityViolationException.class,
            DataValidationException.class,
            org.springframework.dao.DataIntegrityViolationException.class
    })
    @ResponseStatus(HttpStatus.CONFLICT)
    public @ResponseBody ErrorResponse handleConflictException(BaseException exception) {
        return exception.createErrorResponse(messageSource);
    }

    @ExceptionHandler({
            RuntimeException.class,
            Exception.class,
//            ConstraintViolationException.class,
            MissingRequestHeaderException.class,
            IllegalStateException.class
    })
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public @ResponseBody ErrorResponse handlePredefinedBadRequestException(BaseException exception) {
        return exception.createErrorResponse(messageSource);
    }

    @ExceptionHandler({
            ZonedDateTimeFormatException.class
    })
    @ResponseStatus(HttpStatus.UNPROCESSABLE_ENTITY)
    public @ResponseBody ErrorResponse handleUnprocessableEntityException(BaseException exception) {
        return exception.createErrorResponse(messageSource);
    }

    @ExceptionHandler({
            BaseException.class
    })
    @ResponseStatus(HttpStatus.UNAUTHORIZED)
    public @ResponseBody ErrorResponse handleUnauthorizedException(BaseException exception) {
        return exception.createErrorResponse(messageSource);
    }

    @ExceptionHandler({
            HttpClientErrorException.class,
            HttpClientErrorException.MethodNotAllowed.class,
            HttpRequestMethodNotSupportedException.class
    })
    @ResponseStatus(HttpStatus.METHOD_NOT_ALLOWED)
    public @ResponseBody ErrorResponse handleMethodNotFoundException(BaseException exception) {
        return exception.createErrorResponse(messageSource);
    }

}
