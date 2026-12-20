package team.projectpulse.system.exception;

import jakarta.persistence.OptimisticLockException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.orm.ObjectOptimisticLockingFailureException;
import team.projectpulse.system.Result;
import team.projectpulse.system.StatusCode;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.authentication.AccountStatusException;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.InsufficientAuthenticationException;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.oauth2.server.resource.InvalidBearerTokenException;
import org.springframework.validation.FieldError;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.MissingServletRequestParameterException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;
import org.springframework.web.servlet.NoHandlerFoundException;
import org.springframework.web.servlet.resource.NoResourceFoundException;

import java.util.Comparator;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestControllerAdvice
public class ExceptionHandlerAdvice {

    private static final Logger LOGGER = LoggerFactory.getLogger(ExceptionHandlerAdvice.class);

    @ExceptionHandler(ObjectNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    Result handleObjectNotFoundException(ObjectNotFoundException ex) {
        return new Result(false, StatusCode.NOT_FOUND, ex.getMessage());
    }

    /**
     * A versioned RAM save sent without its version (DI-concurrency-control), for example "The use case's version is
     * required to save a change." A stale version is {@code OptimisticLockException}, handled below.
     */
    @ExceptionHandler(VersionRequiredException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    Result handleVersionRequiredException(VersionRequiredException ex) {
        return new Result(false, StatusCode.INVALID_ARGUMENT, ex.getMessage());
    }

    /**
     * A request body that fails {@code @Valid}: a 400 whose {@code message} states every reason, so the toast tells the
     * student what is wrong and where (UC-ART-create-artifact 4a1, UC-ART-edit-artifact 6a1), and whose {@code data}
     * maps each field to one reason. See docs/design/art.md, Title length.
     * <p>
     * The reasons are sorted by field path, then by reason, so the answer never depends on the order the validator
     * reports them. A requirement artifact sent with a blank type, title and content:
     * <pre>
     * message: "Requirement artifact content must not be empty. Requirement artifact title must not be empty.
     *           Requirement artifact type must not be null."
     * data:    {"content": "Requirement artifact content must not be empty", "title": "...", "type": "..."}
     * </pre>
     * A reason gets a closing period if it has none, and a reason given twice is stated once. When one field fails
     * two checks (a title of 1,001 spaces is both blank and too long), {@code message} states both and {@code data}
     * keeps the first in that order.
     */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    Result handleValidationException(MethodArgumentNotValidException ex) {
        List<FieldError> errors = ex.getBindingResult().getAllErrors().stream()
                .map(error -> (FieldError) error)
                .sorted(Comparator.comparing(FieldError::getField)
                        .thenComparing(error -> String.valueOf(error.getDefaultMessage())))
                .toList();
        Map<String, String> reasons = new LinkedHashMap<>();
        errors.forEach(error -> reasons.putIfAbsent(error.getField(), error.getDefaultMessage()));
        String message = errors.stream()
                .map(error -> asSentence(String.valueOf(error.getDefaultMessage())))
                .distinct()
                .collect(Collectors.joining(" "));
        return new Result(false, StatusCode.INVALID_ARGUMENT, message, reasons);
    }

    // "Username must not be empty" becomes "Username must not be empty."; a reason that already ends with a period is
    // kept as it is. 25 of the validation messages have no period, and the joined message needs one between reasons.
    private static String asSentence(String reason) {
        return reason.endsWith(".") ? reason : reason + ".";
    }

    @ExceptionHandler({UsernameNotFoundException.class, BadCredentialsException.class})
    @ResponseStatus(HttpStatus.UNAUTHORIZED)
    Result handleAuthenticationException(Exception ex) {
        return new Result(false, StatusCode.UNAUTHORIZED, "username or password is incorrect.", ex.getMessage());
    }

    @ExceptionHandler(InsufficientAuthenticationException.class)
    @ResponseStatus(HttpStatus.UNAUTHORIZED)
    Result handleInsufficientAuthenticationException(InsufficientAuthenticationException ex) {
        return new Result(false, StatusCode.UNAUTHORIZED, "Login credentials are missing.", ex.getMessage());
    }

    @ExceptionHandler(AccountStatusException.class)
    @ResponseStatus(HttpStatus.UNAUTHORIZED)
    Result handleAccountStatusException(AccountStatusException ex) {
        return new Result(false, StatusCode.UNAUTHORIZED, "User account is abnormal.", ex.getMessage());
    }

    @ExceptionHandler(InvalidBearerTokenException.class)
    @ResponseStatus(HttpStatus.UNAUTHORIZED)
    Result handleInvalidBearerTokenException(InvalidBearerTokenException ex) {
        return new Result(false, StatusCode.UNAUTHORIZED, "The access token provided is expired, revoked, malformed, or invalid for other reasons.", ex.getMessage());
    }

    @ExceptionHandler(AccessDeniedException.class)
    @ResponseStatus(HttpStatus.FORBIDDEN)
    Result handleAccessDeniedException(AccessDeniedException ex) {
        return new Result(false, StatusCode.FORBIDDEN, "No permission.", ex.getMessage());
    }

    @ExceptionHandler(NoHandlerFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    Result handleNoHandlerFoundException(NoHandlerFoundException ex) {
        return new Result(false, StatusCode.NOT_FOUND, "This API endpoint is not found.", ex.getMessage());
    }

    @ExceptionHandler(NoResourceFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    Result handleNoResourceFoundException(NoResourceFoundException ex) {
        return new Result(false, StatusCode.NOT_FOUND, "This resource is not found.", ex.getMessage());
    }

    @ExceptionHandler(PasswordChangeIllegalArgumentException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    Result handlePasswordChangeIllegalArgumentException(PasswordChangeIllegalArgumentException ex) {
        return new Result(false, StatusCode.INVALID_ARGUMENT, ex.getMessage());
    }

    @ExceptionHandler(ActivityIllegalArgumentException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    Result handleActivityIllegalArgumentException(ActivityIllegalArgumentException ex) {
        return new Result(false, StatusCode.INVALID_ARGUMENT, ex.getMessage());
    }

    @ExceptionHandler(PeerEvaluationIllegalArgumentException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    Result handleEvaluationRatingIllegalArgumentException(PeerEvaluationIllegalArgumentException ex) {
        return new Result(false, StatusCode.INVALID_ARGUMENT, ex.getMessage());
    }

    @ExceptionHandler(InvalidUserInvitationException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    Result handleInvalidRegistrationTokenException(InvalidUserInvitationException ex) {
        return new Result(false, StatusCode.INVALID_ARGUMENT, ex.getMessage());
    }

    @ExceptionHandler(InvalidEmailAddressesException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    Result handleInvalidEmailAddressesException(InvalidEmailAddressesException ex) {
        // data lists the malformed entries, so the invite form can show the course admin which ones to correct
        // (UC-STU-invite-students 4a1)
        return new Result(false, StatusCode.INVALID_ARGUMENT, ex.getMessage(), ex.getAddresses());
    }

    @ExceptionHandler(InvalidForgetPasswordTokenException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    Result handleInvalidForgetPasswordTokenException(InvalidForgetPasswordTokenException ex) {
        return new Result(false, StatusCode.INVALID_ARGUMENT, ex.getMessage());
    }

    @ExceptionHandler(RequirementArtifactRejectedException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    Result handleRequirementArtifactRejectedException(RequirementArtifactRejectedException ex) {
        // data is null except for two refusals: a delete of a referenced artifact (UC-ART-delete-artifact 4a) carries
        // its referrers, and a key another artifact holds (UC-ART-create-artifact 4b, and its siblings) carries the holder.
        return new Result(false, StatusCode.INVALID_ARGUMENT, ex.getMessage(), ex.getData());
    }

    @ExceptionHandler(RequirementDocumentRejectedException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    Result handleRequirementDocumentRejectedException(RequirementDocumentRejectedException ex) {
        return new Result(false, StatusCode.INVALID_ARGUMENT, ex.getMessage());
    }

    @ExceptionHandler(IllegalArgumentException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    Result handleIllegalArgumentException(IllegalArgumentException ex) {
        return new Result(false, StatusCode.INVALID_ARGUMENT, ex.getMessage());
    }

    /**
     * A request the controller could not even bind: a query parameter or path variable of the wrong type (an enum
     * value that does not exist), a required parameter missing, or a body that is not readable JSON for its DTO.
     * These are the caller's mistakes, so they are a 400, not the 500 the fallback below would make them.
     */
    @ExceptionHandler({MethodArgumentTypeMismatchException.class, MissingServletRequestParameterException.class, HttpMessageNotReadableException.class})
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    Result handleUnbindableRequest(Exception ex) {
        // The exception's own message names parser and DTO classes, so it stays out of the response
        return new Result(false, StatusCode.INVALID_ARGUMENT, "The request is malformed.");
    }

    @ExceptionHandler(SectionAlreadyLockedException.class)
    @ResponseStatus(HttpStatus.LOCKED)
    Result handleSectionAlreadyLockedException(SectionAlreadyLockedException ex) {
        return new Result(false, StatusCode.LOCKED, ex.getMessage());
    }

    @ExceptionHandler(SectionUnlockNotAllowedException.class)
    @ResponseStatus(HttpStatus.FORBIDDEN)
    Result handleSectionUnlockNotAllowedException(SectionUnlockNotAllowedException ex) {
        return new Result(false, StatusCode.FORBIDDEN, ex.getMessage());
    }

    @ExceptionHandler(SectionLockRequiredException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    Result handleSectionLockRequiredException(SectionLockRequiredException ex) {
        return new Result(false, StatusCode.CONFLICT, ex.getMessage());
    }

    @ExceptionHandler({ObjectOptimisticLockingFailureException.class, OptimisticLockException.class})
    @ResponseStatus(HttpStatus.CONFLICT)
    Result handleOptimisticLock(RuntimeException ex) {
        return new Result(false, StatusCode.CONFLICT, "The resource you are trying to update has been modified by another process. Please refresh and try again.", ex.getMessage());
    }

    /**
     * Fallback for any exception no other handler matches. Its message was never written for a user and can
     * carry SQL, table, or class names (#84), so it is logged with its stack trace and never returned. Spring
     * does not log an exception a handler has resolved, so without this line an unexpected failure leaves no
     * trace anywhere.
     *
     * @param ex the unhandled exception
     * @return a generic error with no data
     */
    @ExceptionHandler(Exception.class)
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    Result handleOtherException(Exception ex) {
        LOGGER.error("Unhandled exception", ex);
        return new Result(false, StatusCode.INTERNAL_SERVER_ERROR, "A server internal error occurs.");
    }

}
