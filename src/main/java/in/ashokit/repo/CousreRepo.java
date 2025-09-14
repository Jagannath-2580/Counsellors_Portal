package in.ashokit.repo;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import in.ashokit.entities.Course;

public interface CousreRepo extends JpaRepository<Course, Integer> {

    @Query("select courseName from Course")
    public List<String> getCourseNames();
}