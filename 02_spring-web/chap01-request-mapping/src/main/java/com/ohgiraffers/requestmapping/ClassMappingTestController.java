package com.ohgiraffers.requestmapping;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

/* 클래스 레벨에 @RequestMapping 을 설정하면 URL 공통 부분을 이용하는 의미가 된다.
* 내부 핸들러 메소드에 중복 URL을 작성하지 않아도 된다. */
@Controller
@RequestMapping("/order/*")
public class ClassMappingTestController {

    @GetMapping("/regist")
    public String registOrder(Model model) {
        model.addAttribute("message", "GET 방식의 " +
                "주문 등록 핸들러 메소드 호출");
        return "mappingResult";
    }
}
