package in.ashokit.dto;

import lombok.Data;

/**
 * This DTO is used to transfer the dashboard card data from the service layer
 * to the controller and view.
 */
@Data
public class DashboardResponseDto {

    private long totalEnquiries;
    private long openEnquiries;
    private long enrolledEnquiries;
    private long lostEnquiries;
    
}