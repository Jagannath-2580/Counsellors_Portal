package in.ashokit.dto;

import lombok.Data;

/**
 * This DTO is used to capture the form data for filtering enquiries
 * from the view enquiries page.
 */
@Data
public class EnqFilterRequestDto {

    private String classMode;
    private String courseName;
    private String enqStatus;

}