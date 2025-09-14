package in.ashokit.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import in.ashokit.entities.Counsellor;
import in.ashokit.service.CounsellorService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;

@Controller
public class CounsellorController {

    @Autowired
    private CounsellorService counsellorService;

    @GetMapping("/")
    public String index(Model model) {
        return "index";
    }

    /**
     * THIS METHOD IS NOW CORRECTED
     * It now provides an object with the name that register.html expects.
     */
    @GetMapping("/register")
    public String registerPage(Model model) {
        // The name "counsellor" is now "counsellorObj" to match the HTML form
        model.addAttribute("counsellorObj", new Counsellor());
        return "register";
    }

    /**
     * THIS METHOD IS NOW CORRECTED
     * The @ModelAttribute now correctly refers to "counsellorObj".
     */
    @PostMapping("/register")
    public String handleRegistration(@ModelAttribute("counsellorObj") Counsellor counsellor, Model model) {
        boolean status = counsellorService.registerCounsellor(counsellor);
        if (status) {
            model.addAttribute("succMsg", "Registration Successful");
            // Also provide a fresh object for the form after success
            model.addAttribute("counsellorObj", new Counsellor());
        } else {
            model.addAttribute("errMsg", "Email already in use");
            // If there's an error, send the object back to the form
            model.addAttribute("counsellorObj", counsellor);
        }
        return "register";
    }

    @PostMapping("/login")
    public String handleLogin(@RequestParam String email, @RequestParam String pwd, HttpServletRequest req, Model model) {
        Counsellor counsellor = counsellorService.login(email, pwd);

        if (counsellor == null) {
            model.addAttribute("errMsg", "Invalid Credentials");
            return "index";
        }
        
        HttpSession session = req.getSession(true);
        session.setAttribute("cid", counsellor.getCid());

        return "redirect:/dashboard";
    }

    @GetMapping("/dashboard")
    public String buildDashboard(HttpServletRequest req, Model model) {
        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("cid") == null) {
            return "redirect:/";
        }

        Integer cid = (Integer) session.getAttribute("cid");
        model.addAttribute("dashboard", counsellorService.getDashboardInfo(cid));
        
        return "dashboard";
    }

    @GetMapping("/logout")
    public String logout(HttpServletRequest req, Model model) {
        HttpSession session = req.getSession(false);
        if (session != null) {
            session.invalidate();
        }
        return "redirect:/";
    }
}