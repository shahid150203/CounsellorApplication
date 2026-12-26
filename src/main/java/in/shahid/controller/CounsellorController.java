package in.shahid.controller;

import in.shahid.constant.AppConstant;
import in.shahid.entity.Counsellor;
import in.shahid.response.DashboardResponse;
import in.shahid.service.CounsellorService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class CounsellorController {

    private CounsellorService counsellorService;
    public CounsellorController(CounsellorService counsellorService){
        this.counsellorService=counsellorService;
    }

    @GetMapping("/register")
    public String registerPage(Model model){
        model.addAttribute(AppConstant.COUNSELLOR,new Counsellor());
        return AppConstant.REGISTER;
    }

    @GetMapping("/")
    public String login(Model model){
        model.addAttribute(AppConstant.COUNSELLOR,new Counsellor());
        return "login";
    }

    @PostMapping ("/register")
    public String registerCounsellor(@ModelAttribute("counsellor") Counsellor counsellor, RedirectAttributes redirectAttributes, Model model){

        if ( counsellorService.emailExist(counsellor.getEmail())){
            model.addAttribute("emsg","Email Already Exist Please Try To Login");
            model.addAttribute(AppConstant.COUNSELLOR,new Counsellor());
            return AppConstant.REGISTER;
        }

        boolean registerByCounsellor = counsellorService.register(counsellor);
        if(registerByCounsellor){
            redirectAttributes.addFlashAttribute("smsg","Registration Successful");

            return AppConstant.REDIRECT_LOGIN;
        }else {
            model.addAttribute("emsg","Registration Failed");
        }
        model.addAttribute(AppConstant.COUNSELLOR,new Counsellor());
        return AppConstant.REGISTER;
    }

    @PostMapping("/login")
    public String loginCounsellor(Counsellor counsellor, HttpSession session, Model model){
        Counsellor loginByCounsellor = counsellorService.login(counsellor.getEmail(),counsellor.getPassword());
        if(loginByCounsellor != null){
            session.setAttribute("loggedInUser", loginByCounsellor);

            return "redirect:/dashboard";
        }else {
            model.addAttribute("emsg","Invalid Email and Password");
            model.addAttribute(AppConstant.COUNSELLOR,new Counsellor());
            return "login";
        }
    }

    @GetMapping("/dashboard")
    public String dashboardCounsellor(Model model, HttpSession session){

        Counsellor counsellor=(Counsellor) session.getAttribute("loggedInUser");

        if (counsellor==null){
            return AppConstant.REDIRECT_LOGIN;
        }

        Integer counsellorId = counsellor.getCounsellorId();
        DashboardResponse dashboardData = counsellorService.getDashboardData(counsellorId);
        model.addAttribute("dashboard",dashboardData);
        model.addAttribute(AppConstant.COUNSELLOR,counsellor);

        return "dashboard";

    }

    @GetMapping("/logout")
    public String logout(HttpSession session){
        session.invalidate();

        return AppConstant.REDIRECT_LOGIN;
    }

}
