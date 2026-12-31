package net.datasa.web2.controller;

import jakarta.servlet.http.HttpSession;
import lombok.extern.slf4j.Slf4j;
import net.datasa.web2.dto.Person;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Slf4j
@Controller
@RequestMapping("/ss")
public class SessionController {

    //로그인 폼으로 이동
    @GetMapping("/login")
    public String login() {
        return "ssView/login";
    }

    //로그인 처리
    @PostMapping("/login")
    public String login(
            String id,
            String pw,
            HttpSession ss
    ) {
        if (id != null && pw != null && id.equals("abc") && pw.equals("123")) {
            ss.setAttribute("loginId", id);
        }
        return "redirect:/";
    }

    //로그아웃
    @GetMapping("/logout")
    public String logout(HttpSession ss) {
        //세션정보에서 로그인정보를 삭제하고 메인화면으로 이동
        ss.removeAttribute("loginId");
        return "redirect:/";
    }

    //로그인해야 들어갈 수 있는 페이지 테스트
    @GetMapping("/test")
    public String test(HttpSession ss) {
        String id = (String) ss.getAttribute("loginId");

        if (id == null) {
            return "redirect:login";
        }
        else {
            return "ssView/test";
        }
    }


}
