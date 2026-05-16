package fontys.sem3.school.business.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

public class InvalidPostException extends ResponseStatusException {
    public InvalidPostException() {
        super(HttpStatus.BAD_REQUEST, "USER_INVALID");
    }

    public InvalidPostException(String errorCode) {
        super(HttpStatus.BAD_REQUEST, errorCode);
    }
}