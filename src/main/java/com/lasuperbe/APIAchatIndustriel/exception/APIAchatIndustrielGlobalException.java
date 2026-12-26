package com.lasuperbe.APIAchatIndustriel.exception;

import com.lasuperbe.APIAchatIndustriel.model.dto.APIAchatIndustrielErrorResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class APIAchatIndustrielGlobalException {

    @ExceptionHandler(APIAchatIndustrielNotFoundException.class)
    public ResponseEntity<APIAchatIndustrielErrorResponse> handleNotFound(APIAchatIndustrielNotFoundException ex){
        APIAchatIndustrielErrorResponse apiAchatIndustrielErrorResponse = new APIAchatIndustrielErrorResponse(
                "about:blank", "Donnees indisponible", 404, ex.getMessage()
        );
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(apiAchatIndustrielErrorResponse);
    }

    @ExceptionHandler(APIAchatIndustrielBadRequestException.class)
    public ResponseEntity<APIAchatIndustrielErrorResponse> handleBadRequest(APIAchatIndustrielBadRequestException ex){
        APIAchatIndustrielErrorResponse apiAchatIndustrielErrorResponse = new APIAchatIndustrielErrorResponse(
                "about:blank", "Donnees non conformes", 400, ex.getMessage()
        );
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(apiAchatIndustrielErrorResponse);
    }

    @ExceptionHandler(APIAchatIndustrielConfiltException.class)
    public ResponseEntity<APIAchatIndustrielErrorResponse> handleConflit(APIAchatIndustrielConfiltException ex){
        APIAchatIndustrielErrorResponse apiAchatIndustrielErrorResponse = new APIAchatIndustrielErrorResponse(
                "about:blank", "Data integrity violation", 409, ex.getMessage()
        );
        return ResponseEntity.status(HttpStatus.CONFLICT).body(apiAchatIndustrielErrorResponse);
    }

    @ExceptionHandler(APIAchatIndustrielValidationErrorException.class)
    public ResponseEntity<APIAchatIndustrielErrorResponse> handleValidationError(APIAchatIndustrielValidationErrorException ex){
        APIAchatIndustrielErrorResponse apiAchatIndustrielErrorResponse = new APIAchatIndustrielErrorResponse(
                "about:blank", "UNPROCESSABLE_CONTENT", 422, ex.getMessage()
        );
        return ResponseEntity.status(HttpStatus.UNPROCESSABLE_CONTENT).body(apiAchatIndustrielErrorResponse);
    }

    @ExceptionHandler(APIAchatIndustrielUnAuthorizedException.class)
    public ResponseEntity<APIAchatIndustrielErrorResponse> handleUnAuthorizedError(APIAchatIndustrielUnAuthorizedException ex){
        APIAchatIndustrielErrorResponse apiAchatIndustrielErrorResponse = new APIAchatIndustrielErrorResponse(
                "about:blank", "UNAUTHORIZED USER", 401, ex.getMessage()
        );
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(apiAchatIndustrielErrorResponse);
    }
}
