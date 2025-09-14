package in.ashokit.service;

import java.util.List;

/**
 * Service interface for managing Course-related business logic.
 */
public interface CourseService {

    /**
     * Retrieves a list of all available course names.
     *
     * @return A list of strings representing the course names, to be used in UI dropdowns.
     */
    public List<String> getCourseNames();
}