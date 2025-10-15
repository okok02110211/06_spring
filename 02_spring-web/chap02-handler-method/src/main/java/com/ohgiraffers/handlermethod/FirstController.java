package com.ohgiraffers.handlermethod;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.context.request.WebRequest;

@Controller
@RequestMapping("/first/*")
public class FirstController {

    /* 핸들러 메소드의 반환 값이 void인 경우 요청 주소가 곧 view name 이 된다. */
    @GetMapping("/regist")
    public void regist(){}

    /* 1. WebRequest 로 요청 파라미터 전달 받기
    * HttpServletRequest/Response 등 도 매개변수에 선언해서 사용하는 것이 가능하기는 하지만
    * WebRequest가 Servlet 기술에 종속적이지 않아 Spring 기반의 프로젝트에서 더 자주 사용 된다. */
    @PostMapping("/regist")
    public String registMenu(WebRequest request, Model model) {
        String name = request.getParameter("name");
        int price = Integer.parseInt(request.getParameter("price"));
        int categoryCode = Integer.parseInt(request.getParameter("categoryCode"));
        String message = name + "를 신규 메뉴 목록의 " + categoryCode + "번 카테고리에 " +
                price + "원으로 등록했습니다.";
        model.addAttribute("message", message);
        return "first/messagePrinter";
    }

    @GetMapping("/modify")
    public void modify() {}

    /* 2. @RequestParam
    * 요청 파라미터를 매핑하여 핸들러 메소드 호출 시 값을 넣어주는 어노테이션
    * name 속성과 매개변수명이 다른 경우 @RequestParam("name")으로 작성하며
    * 별도의 속성이 필요 없을 경우 어노테이션 생략도 가능하다.
    * */
    @PostMapping("/modify")
    public String modifyMenu(
            @RequestParam(value="name", defaultValue = "기본메뉴명") String modifyName,
            @RequestParam(defaultValue = "0") Integer price,
            @RequestParam(required = false) Integer categoryCode,
            Model model
    ) {
        String message = modifyName + " 메뉴의 가격을 " + price + "원으로 " +
                categoryCode + "번 카테고리로 변경하였습니다.";
        model.addAttribute("message", message);
        return "first/messagePrinter";
    }

    @GetMapping("/search")
    public void search() {}

    /* 3. @ModelAttribute
    * 어노테이션을 생략하고 작성할 수도 있으나 name 설정을 할 경우 어노테이션이 필요하다.
    * 작성 된 name 속성을 통해 view에서 해당 데이터를 사용할 수 있다.
    * */
    @PostMapping("/search")
    public String searchMenu(@ModelAttribute("menu") MenuDTO menuDTO) {
        System.out.println(menuDTO.getName());
        System.out.println(menuDTO.getPrice());
        System.out.println(menuDTO.getCategoryCode());
        return "first/searchResult";
    }

    @GetMapping("/login")
    public void login() {}









}
