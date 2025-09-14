package in.ashokit.service;

import in.ashokit.dto.DashboardResponseDto;
import in.ashokit.entities.Counsellor;

/**
 * Service interface for managing Counsellor-related business logic.
 */
public interface CounsellorService {

    /**
     * Registers a new counsellor in the system.
     *
     * @param counsellor The counsellor object containing registration details.
     * @return true if registration is successful, false if the email already exists.
     */
    public boolean registerCounsellor(Counsellor counsellor);

    /**
     * Authenticates a counsellor based on email and password.
     *
     * @param email The counsellor's email.
     * @param pwd The counsellor's password.
     * @return The Counsellor object if authentication is successful, otherwise null.
     */
    public Counsellor login(String email, String pwd);

    /**
     * Retrieves the statistics for the dashboard for a specific counsellor.
     *
     * @param cid The ID of the logged-in counsellor.
     * @return A DTO containing the calculated dashboard data.
     */
    public DashboardResponseDto getDashboardInfo(Integer cid);
}