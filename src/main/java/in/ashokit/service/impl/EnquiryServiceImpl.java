package in.ashokit.service.impl;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import in.ashokit.dto.EnqFilterRequestDto;
import in.ashokit.entities.Counsellor;
import in.ashokit.entities.Enquiry;
import in.ashokit.repo.CounsellorRepo;
import in.ashokit.repo.EnquiryRepo;
import in.ashokit.service.EnquiryService;

@Service
public class EnquiryServiceImpl implements EnquiryService {

    @Autowired
    private CounsellorRepo counsellorRepo;

    @Autowired
    private EnquiryRepo enquiryRepo;

    @Override
    public boolean addEnquiry(Enquiry enquiry, Integer cid) {
        Optional<Counsellor> counsellorOpt = counsellorRepo.findById(cid);
        if (counsellorOpt.isPresent()) {
            enquiry.setCounsellor(counsellorOpt.get());
            enquiryRepo.save(enquiry);
            return true;
        }
        return false;
    }

    @Override
    public List<Enquiry> getEnquiries(Integer cid, EnqFilterRequestDto filter) {
        Optional<Counsellor> counsellorOpt = counsellorRepo.findById(cid);
        if (counsellorOpt.isPresent()) {
            List<Enquiry> enquiries = counsellorOpt.get().getEnquiries();
            if (isValid(filter.getCourseName())) {
                enquiries = enquiries.stream()
                        .filter(e -> e.getCourseName().equals(filter.getCourseName()))
                        .collect(Collectors.toList());
            }
            if (isValid(filter.getClassMode())) {
                enquiries = enquiries.stream()
                        .filter(e -> e.getClassMode().equals(filter.getClassMode()))
                        .collect(Collectors.toList());
            }
            if (isValid(filter.getEnqStatus())) {
                enquiries = enquiries.stream()
                        .filter(e -> e.getEnqStatus().equals(filter.getEnqStatus()))
                        .collect(Collectors.toList());
            }
            return enquiries;
        }
        return null;
    }

    private boolean isValid(String field) {
        return field != null && !field.isEmpty();
    }

    @Override
    public List<String> getEnquiryStatuses() {
        return Arrays.asList("New", "Enrolled", "Lost");
    }

    @Override
    public Enquiry getEnquiry(Integer enqId) {
        return enquiryRepo.findById(enqId).orElse(null);
    }
    
    /**
     * THIS IS THE FINAL, ROBUST DELETE METHOD.
     * It ensures the relationship is updated before deleting.
     */
    @Override
    @Transactional
    public boolean deleteEnquiry(Integer enqId) {
        // Find the enquiry to be deleted
        Optional<Enquiry> enquiryOpt = enquiryRepo.findById(enqId);

        if (enquiryOpt.isPresent()) {
            Enquiry enquiry = enquiryOpt.get();
            Counsellor counsellor = enquiry.getCounsellor();

            // IMPORTANT: Remove the enquiry from the counsellor's list
            if (counsellor != null) {
                counsellor.getEnquiries().remove(enquiry);
            }
            
            // Now, delete the enquiry from the database
            enquiryRepo.delete(enquiry);
            
            return true;
        }
        
        // Return false if the enquiry was not found
        return false;
    }
}