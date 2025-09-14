package in.ashokit.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import in.ashokit.dto.EnqFilterRequestDto;
import in.ashokit.entities.Enquiry;
import in.ashokit.service.CourseService;
import in.ashokit.service.EnquiryService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;

@Controller
public class EnquiryController {

    @Autowired
    private EnquiryService enquiryService;

    @Autowired
    private CourseService courseService;

    private void loadDropdownData(Model model) {
        List<String> courseNames = courseService.getCourseNames();
        List<String> enqStatuses = enquiryService.getEnquiryStatuses();
        model.addAttribute("courseNames", courseNames);
        model.addAttribute("enqStatuses", enqStatuses);
    }

    @GetMapping("/enquiry")
    public String addEnquiryPage(HttpServletRequest req, Model model) {
        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("cid") == null) {
            return "redirect:/";
        }
        loadDropdownData(model);
        model.addAttribute("enquiry", new Enquiry());
        return "addEnquiry";
    }

    @PostMapping("/enquiry")
    public String handleAddEnquiry(@ModelAttribute("enquiry") Enquiry enquiry, HttpServletRequest req, Model model) {
        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("cid") == null) {
            return "redirect:/";
        }
        Integer cid = (Integer) session.getAttribute("cid");
        
        boolean isUpdate = enquiry.getEnqId() != null;
        
        boolean status = enquiryService.addEnquiry(enquiry, cid);
        
        if (status) {
            if (isUpdate) {
                model.addAttribute("succMsg", "Enquiry Updated");
            } else {
                model.addAttribute("succMsg", "Enquiry Saved");
            }
        } else {
            model.addAttribute("errMsg", "Failed to Save Enquiry");
        }
        
        loadDropdownData(model);
        
        if (isUpdate) {
            model.addAttribute("enquiry", enquiry);
        } else {
            model.addAttribute("enquiry", new Enquiry());
        }
        
        return "addEnquiry";
    }

    @GetMapping("/enquiries")
    public String viewEnquiriesPage(HttpServletRequest req, Model model) {
        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("cid") == null) {
            return "redirect:/";
        }
        loadDropdownData(model);
        Integer cid = (Integer) session.getAttribute("cid");
        model.addAttribute("search", new EnqFilterRequestDto());
        model.addAttribute("enquiries", enquiryService.getEnquiries(cid, new EnqFilterRequestDto()));
        return "viewEnquiries";
    }

    @PostMapping("/filter-enquiries")
    public String filterEnquiries(@ModelAttribute("search") EnqFilterRequestDto filter, HttpServletRequest req, Model model) {
        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("cid") == null) {
            return "redirect:/";
        }
        loadDropdownData(model);
        Integer cid = (Integer) session.getAttribute("cid");
        model.addAttribute("search", filter);
        model.addAttribute("enquiries", enquiryService.getEnquiries(cid, filter));
        return "viewEnquiries";
    }
    
    @GetMapping("/edit-enquiry")
    public String editEnquiryPage(@RequestParam("enqId") Integer enqId, HttpServletRequest req, Model model) {
        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("cid") == null) {
            return "redirect:/";
        }

        Enquiry enquiry = enquiryService.getEnquiry(enqId);
        model.addAttribute("enquiry", enquiry);

        loadDropdownData(model);

        return "addEnquiry";
    }

    /**
     * THIS IS THE CORRECTED DELETE METHOD
     * It now uses RedirectAttributes to show a success or error message to the user.
     */
    @GetMapping("/delete-enquiry")
    public String deleteEnquiry(@RequestParam("enqId") Integer enqId, HttpServletRequest req, RedirectAttributes redirectAttributes) {
        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("cid") == null) {
            return "redirect:/";
        }
        
        boolean status = enquiryService.deleteEnquiry(enqId);
        
        if (status) {
            // Add a success message that will be displayed after the redirect.
            redirectAttributes.addFlashAttribute("succMsg", "Enquiry deleted successfully.");
        } else {
            // Add an error message if deletion fails.
            redirectAttributes.addFlashAttribute("errMsg", "Failed to delete enquiry.");
        }
        
        return "redirect:/enquiries"; // Redirect back to the view enquiries page
    }
}