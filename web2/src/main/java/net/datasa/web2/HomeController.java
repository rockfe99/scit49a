package net.datasa.web2;

//메인화면으로 이동하는 콘트롤러
//  http://localhost:8080

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @GetMapping("/")
    public String home() {
        return "home";
    }


}
