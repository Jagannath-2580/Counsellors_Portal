package in.ashokit.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import in.ashokit.repo.CousreRepo; // Check this import
import in.ashokit.service.CourseService;

@Service
public class CourseServiceImpl implements CourseService {

    @Autowired
    private CousreRepo courseRepo; // Check this variable name and type

    @Override
    public List<String> getCourseNames() {
        return courseRepo.getCourseNames(); // Check this line
    }
}