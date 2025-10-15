package com.ohgiraffers.handlermethod;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/first/*")
public class FirstController {

    /* 핸들러 메소드의 반환 값이 void인 경우 요청 주소가 곧 view name 이 된다. */
    @GetMapping("/regist")
    public void regist(){}

    

}
