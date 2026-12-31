package net.datasa.web2.controller;

import lombok.extern.slf4j.Slf4j;
import net.datasa.web2.dto.Person;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

/**
 * HTTP요청과 응답, Parameter 테스트
 */
@Slf4j
@Controller
@RequestMapping("/param")
public class ParamController {

    //입력 폼으로 이동
    @GetMapping("/test1")
    public String test1() {
        return "paramView/test1";
    }

    /**
     * 클라이언트로부터 전달된 값 받아서 처리
     * @param id  가입폼으로부터 전달된 회원 아이디
     * @param password 비밀번호
     * @param name  회원이름
     * @param phone 전화번호
     * @return 이동할 경로
     */
    @GetMapping("/input1")
    public String input1(
            @RequestParam(name="id", defaultValue = "") String id,
            String password,
            String name,
            String phone) {
        log.debug("ID:{}, PW:{}, 이름:{}, 전화:{}", id, password, name, phone);
        return "redirect:/";
    }

    @GetMapping("/input2")
    public String input2(Person p) {
        log.debug("전달된값:{}", p);
        return "redirect:/";
    }

    @GetMapping("/model")
    public String model(Model model) {
        String str = "<marquee>abcd</marquee>";
        int num = 100;
        Person person = new Person("abc", "123", "김철수", "010");

        model.addAttribute("str", str);
        model.addAttribute("num", num);
        model.addAttribute("person", person);

        return "paramView/model";
    }


}
