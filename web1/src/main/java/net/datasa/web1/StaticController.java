package net.datasa.web1;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class StaticController {

    // /img경로의 get요청을 처리하는 메소드
    @GetMapping("/abc/img")
    public String imageTest() {
        return "img";
    }

    @GetMapping("css")
    public String cssTest() {
        return "css";
    }
}
