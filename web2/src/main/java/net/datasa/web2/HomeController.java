package net.datasa.web2;

//메인화면으로 이동하는 콘트롤러
//  http://localhost:8080

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @GetMapping({"/", ""})
    public String home() {
        return "home";
    }

    /**
     * 디버깅 테스트
     * @return 이동할 경로
     */
    @GetMapping("/debug")
    public String debugTest() {
        int s = 0;
        for (int i = 1; i <= 5; i++) {
            s += i;
            sub(i);
            System.out.println("일반 문장");
        }
        System.out.println("s : " + s);
        return "redirect:/";
    }

    private void sub(int i) {
        System.out.println("sub() 호출됨 " + i);
    }
}
