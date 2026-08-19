package iil.learning.hrm.commonDtos;

import lombok.Builder;
import lombok.Data;

import java.util.List;
@Data
@Builder
public class ErrorResponse {
    private boolean success;
    private int statusCode;
    private Error error;
    @Data
    @Builder
    public static class Error{
        private String code;
        private String message;
        private List<ErrorDetail> details;

    }
}
