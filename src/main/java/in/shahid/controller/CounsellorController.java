package in.shahid.controller;

import in.shahid.entity.Counsellor;
import in.shahid.response.DashboardResponse;
import in.shahid.serviceInterface.CounsellorService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class CounsellorController {

    private CounsellorService counsellorService;
    public CounsellorController(CounsellorService counsellorService){
        this.counsellorService=counsellorService;
    }

    @GetMapping("/register")
    public String registerPage(Model model){
        model.addAttribute("counsellor",new Counsellor());
        return "register";
    }

    @GetMapping("/")
    public String login(Model model){
        model.addAttribute("counsellor",new Counsellor());
        return "login";
    }

    @PostMapping ("/register")
    public String registerCounsellor(Model model, @ModelAttribute("counsellor") Counsellor counsellor){

        if ( counsellorService.emailExist(counsellor.getEmail())){
            model.addAttribute("emsg","Email Already Exist Please Try To Login");
            model.addAttribute("counsellor",new Counsellor());
            return "register";
        }

        boolean registerByCounsellor = counsellorService.register(counsellor);
        if(registerByCounsellor){
            model.addAttribute("smsg","Registration Successful Please Go And Login");
        }else {
            model.addAttribute("emsg","Registration Failed");
        }
        model.addAttribute("counsellor",new Counsellor());
        return "register";
    }

    @PostMapping("/login")
    public String loginCounsellor(Counsellor counsellor, HttpSession session, Model model){
        Counsellor loginByCounsellor = counsellorService.login(counsellor.getEmail(),counsellor.getPassword());
        if(loginByCounsellor != null){
            session.setAttribute("loggedInUser", loginByCounsellor);

            return "redirect:/dashboard";
        }else {
            model.addAttribute("emsg","Invalid Email and Password");
            model.addAttribute("counsellor",new Counsellor());
            return "login";
        }
    }

    @GetMapping("/dashboard")
    public String dashboardCounsellor(Model model, HttpSession session){

        Counsellor counsellor=(Counsellor) session.getAttribute("loggedInUser");

        if (counsellor==null){
            return "redirect:/";
        }

        Integer counsellorId = counsellor.getCounsellorId();
        DashboardResponse dashboardData = counsellorService.getDashboardData(counsellorId);
        model.addAttribute("dashboard",dashboardData);
        model.addAttribute("counsellor",counsellor);

        return "dashboard";

    }

    @GetMapping("/logout")
    public String logout(HttpSession session){
        session.invalidate();

        return "redirect:/";
    }

}
