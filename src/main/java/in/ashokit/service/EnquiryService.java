package in.ashokit.service;

import java.util.List;
import in.ashokit.dto.EnqFilterRequestDto;
import in.ashokit.entities.Enquiry;

public interface EnquiryService {

    public boolean addEnquiry(Enquiry enquiry, Integer cid);
    
    public List<Enquiry> getEnquiries(Integer cid, EnqFilterRequestDto filter);
    
    public List<String> getEnquiryStatuses();
    
    public Enquiry getEnquiry(Integer enqId);
    
    // Make sure this method is declared here
    public boolean deleteEnquiry(Integer enqId);
}