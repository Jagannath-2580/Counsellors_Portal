package in.ashokit.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import in.ashokit.dto.DashboardResponseDto;
import in.ashokit.entities.Counsellor;
import in.ashokit.entities.Enquiry;
import in.ashokit.repo.CounsellorRepo;
import in.ashokit.service.CounsellorService;

import java.util.List;
import java.util.Optional;

@Service
public class CounsellorServiceImpl implements CounsellorService {

    @Autowired
    private CounsellorRepo counsellorRepo;

    @Override
    public boolean registerCounsellor(Counsellor counsellor) {
        // Check if a counsellor with the given email already exists to prevent duplicates.
        if (counsellorRepo.findByEmail(counsellor.getEmail()) != null) {
            return false; // Registration failed, email already in use
        }
        // Save the new counsellor to the database.
        counsellorRepo.save(counsellor);
        return true; // Registration successful
    }

    @Override
    public Counsellor login(String email, String pwd) {
        // Attempt to find a counsellor with matching email and password.
        return counsellorRepo.findByEmailAndPwd(email, pwd);
    }

    @Override
    public DashboardResponseDto getDashboardInfo(Integer cid) {
        Optional<Counsellor> counsellorOpt = counsellorRepo.findById(cid);
        DashboardResponseDto dashboard = new DashboardResponseDto();

        if (counsellorOpt.isPresent()) {
            Counsellor counsellor = counsellorOpt.get();
            List<Enquiry> enquiries = counsellor.getEnquiries();
            
            // Use Java Streams to efficiently count enquiries by status.
            long enrolledCount = enquiries.stream().filter(e -> "Enrolled".equals(e.getEnqStatus())).count();
            long lostCount = enquiries.stream().filter(e -> "Lost".equals(e.getEnqStatus())).count();

            dashboard.setTotalEnquiries(enquiries.size());
            dashboard.setEnrolledEnquiries(enrolledCount);
            dashboard.setLostEnquiries(lostCount);
            dashboard.setOpenEnquiries(enquiries.size() - enrolledCount - lostCount);
        }
        
        return dashboard;
    }
}