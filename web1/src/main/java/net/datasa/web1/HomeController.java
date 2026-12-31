package net.datasa.web1;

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

    // /test경로의 get요청 처리
    @GetMapping("/test")
    public String test() {
        return "test";
    }

}
