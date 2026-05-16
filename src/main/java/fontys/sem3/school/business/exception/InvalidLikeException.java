package fontys.sem3.school.business.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

public class InvalidLikeException extends ResponseStatusException {
    public InvalidLikeException() {
        super(HttpStatus.BAD_REQUEST, "LIKE_INVALID");
    }

    public InvalidLikeException(String errorCode) {
        super(HttpStatus.BAD_REQUEST, errorCode);
    }
}
