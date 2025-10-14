package com.ohgiraffers.section01.aop;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Application {
    public static void main(String[] args) {
        ApplicationContext context
                = new AnnotationConfigApplicationContext("com.ohgiraffers.section01.aop");
        MemberService memberService = context.getBean("memberService", MemberService.class);

        // 프록시 객체 타입 출력
        System.out.println("memberService의 실제 클래스 타입: " + memberService.getClass());
        System.out.println("memberService의 부모 클래스 타입: " + memberService.getClass().getSuperclass());
        System.out.println("memberService의 인터페이스 목록:");
        for (Class<?> intf : memberService.getClass().getInterfaces()) {
            System.out.println("  - " + intf);
        }

        System.out.println("=============== selectMembers ===============");
        System.out.println(memberService.selectMembers());
        System.out.println("=============== selectMember ===============");
        System.out.println(memberService.selectMember(3L));
    }
}
