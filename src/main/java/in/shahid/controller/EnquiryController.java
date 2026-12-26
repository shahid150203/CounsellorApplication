package in.shahid.controller;

import in.shahid.constant.AppConstant;
import in.shahid.entity.Counsellor;
import in.shahid.entity.Enquiry;
import in.shahid.request.ViewEnquiryFilterRequest;
import in.shahid.service.EnquiryService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
public class EnquiryController {

    private EnquiryService enquiryService;

    public EnquiryController(EnquiryService enquiryService){
        this.enquiryService=enquiryService;
    }

    @GetMapping("/add-enquiry")
    public String addEnquiryPage(Model model, HttpSession session){
        Counsellor counsellor = (Counsellor) session.getAttribute(AppConstant.LOGGED_IN_USER);
        if(counsellor==null){
            return AppConstant.REDIRECT_LOGIN;
        }

        model.addAttribute(AppConstant.ENQUIRY, new Enquiry());
        return "add-enquiry";
    }

    @PostMapping("/saveEnquiry")
    public String saveEnquiryController(HttpSession session, Enquiry enquiry,Model model){
        Counsellor counsellor = (Counsellor)session.getAttribute(AppConstant.LOGGED_IN_USER);

        if(counsellor==null){
            return AppConstant.REDIRECT_LOGIN;
        }

        Integer counsellorId = counsellor.getCounsellorId();
        boolean isSaved = enquiryService.saveEnquiry(enquiry, counsellorId);
        if (isSaved){
            model.addAttribute("smsg","Enquiry Saved Successfully");
        }else {
            model.addAttribute("emsg", "Failed To Saved Enquiry");
        }
        model.addAttribute(AppConstant.ENQUIRY, new Enquiry());
        return "add-enquiry";
    }

    @GetMapping("/viewEnquiries")
    public String viewEnquiry(Model model, HttpSession session){
        Counsellor counsellor=(Counsellor)session.getAttribute(AppConstant.LOGGED_IN_USER);
        if(counsellor==null){
            return AppConstant.REDIRECT_LOGIN;
        }

        Integer counsellorId = counsellor.getCounsellorId();
        List<Enquiry> allEnquiries = enquiryService.getAllEnquiries(counsellorId);
        model.addAttribute("enquiries",allEnquiries);
        model.addAttribute("filter",new ViewEnquiryFilterRequest());
        return "view-enquiries";
    }

    @GetMapping("/filterEnquiry")
    public String filterEnquiries(@ModelAttribute("filter") ViewEnquiryFilterRequest request, HttpSession session, Model model){
        Counsellor counsellor=(Counsellor)session.getAttribute(AppConstant.LOGGED_IN_USER);
        if(counsellor==null){
            return AppConstant.REDIRECT_LOGIN;
        }
        Integer counsellorId = counsellor.getCounsellorId();
        List<Enquiry> filteredEnquiry = enquiryService.getFilteredEnquiry(counsellorId, request);

        model.addAttribute("enquiries",filteredEnquiry);
        model.addAttribute("filter",request);
        return "view-enquiries";
    }
    @GetMapping("/editEnquiry")
    public String editEnquiry(@RequestParam Integer enqId,
                              HttpSession session,
                              Model model) {

        Counsellor counsellor =
                (Counsellor) session.getAttribute(AppConstant.LOGGED_IN_USER);

        if (counsellor == null) {
            return AppConstant.REDIRECT_LOGIN;
        }

        Enquiry enquiry = enquiryService.getEnquiryById(enqId);

        if (enquiry == null ||
                enquiry.getCounsellor() == null ||
                !enquiry.getCounsellor().getCounsellorId()
                        .equals(counsellor.getCounsellorId())) {
            return "redirect:/viewEnquiries";
        }

        model.addAttribute(AppConstant.ENQUIRY, enquiry);

        return "edit-enquiry";
    }

    @PostMapping("/updateEnquiry")
    public String updateEnquiry(@ModelAttribute("enquiry") Enquiry enquiry,
                                HttpSession session,
                                RedirectAttributes redirectAttributes) {

        Counsellor counsellor =
                (Counsellor) session.getAttribute(AppConstant.LOGGED_IN_USER);

        if (counsellor == null) {
            return AppConstant.REDIRECT_LOGIN;
        }

        boolean updated = enquiryService.updateEnquiry(
                enquiry, counsellor.getCounsellorId());

        if (updated) {
            redirectAttributes.addFlashAttribute(
                    "smsg", "Enquiry Updated Successfully");
        } else {
            redirectAttributes.addFlashAttribute(
                    "emsg", "Enquiry Update Failed");
        }

        return "redirect:/viewEnquiries";
    }
}
