package net.datasa.web2.controller;

import lombok.extern.slf4j.Slf4j;
import net.datasa.web2.dto.Person;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

//Log관리를 위한 기능. log객체 생성
@Slf4j
@Controller
public class LombokController {

    //Lombok 사용 테스트. 실행 후 메인화면으로이동한다.
    @GetMapping("/lombok")
    public String lombokTest() {
        Person a = new Person();
        a.setId("aaa");
        Person b = new Person("bbb", "123", "김철수", "010-1111-1111");
        System.out.println(a);
        System.out.println(b);

        return "redirect:/";
    }

    @GetMapping("logger")
    public String logTest() {
        log.error("error로 출력한 문자열");
        log.warn("warn으로 출력한 문자열");
        log.info("info로 출력한 문자열");
        log.debug("debug로 출력한 문자열");
        log.trace("trace로 출력한 문자열");

        String data = "변수의 값";
        log.debug("data변수의 값 : {}", data);

        return "redirect:/";
    }

}
