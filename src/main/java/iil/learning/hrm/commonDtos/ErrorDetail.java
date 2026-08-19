package iil.learning.hrm.commonDtos;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ErrorDetail {
    private String field;
    private String issue;
}
