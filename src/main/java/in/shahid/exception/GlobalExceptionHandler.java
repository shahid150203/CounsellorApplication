
package in.shahid.exception;

import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(Exception.class)
    public String exceptionHandle(Exception ex, Model model) {

        model.addAttribute("emsg",
                "Something Went Wrong");

        return "error";
    }
}
