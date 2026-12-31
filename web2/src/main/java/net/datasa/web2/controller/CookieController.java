package net.datasa.web2.controller;

import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.CookieValue;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Slf4j
@Controller
@RequestMapping("/ck")
public class CookieController {

    //쿠키 저장
    @GetMapping("/cookie1")
    public String cookie1(HttpServletResponse res) {
        //생성
        Cookie a = new Cookie("name", "Kim");
        Cookie b = new Cookie("age", "10");
        //수명
        a.setMaxAge(60*60*24*3);
        b.setMaxAge(60*60*24*3);
        //보내기
        res.addCookie(a);
        res.addCookie(b);
        return "redirect:/";
    }

    //쿠키 읽기
    @GetMapping("/cookie2")
    public String cookie2(
            @CookieValue(name="name", defaultValue = "") String s,
            @CookieValue(name="age", defaultValue = "0") int n
    ) {
        log.debug("name:{}", s);
        log.debug("age:{}", n);
        return "redirect:/";
    }

    //쿠키 삭제
    @GetMapping("/cookie3")
    public String cookie3(HttpServletResponse res) {
        //같은이름의 쿠키를 생성. 유지시간을 0초로. 보낸다.
        //생성
        Cookie a = new Cookie("name", "");
        Cookie b = new Cookie("age", "");
        //수명
        a.setMaxAge(0);
        b.setMaxAge(0);
        //보내기
        res.addCookie(a);
        res.addCookie(b);
        return "redirect:/";
    }

}