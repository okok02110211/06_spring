package com.ohgiraffers.section01.aop;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;

@Component
@Aspect // Aspect(분리 된 횡단 관심사) : Point-cut(삽입 시점) + Advice(부가 코드)
public class LoggingAspect {

    @Pointcut("execution(* com.ohgiraffers.section01.aop.*Service.*(..))")
    public void logPointCut(){}
    
    // Advice (부가코드)
    
    // Before : 핵심 기능 수행 전
    @Before("LoggingAspect.logPointCut()")
    public void logBefore(JoinPoint joinPoint) {
        // JoinPoint : 포인트 컷으로 패치한 실행 시점으로 메소드명, 인수 값 등의 정보에 접근 가능
        System.out.println("before joinPoint.getTarget() : " + joinPoint.getTarget());
        System.out.println("before joinPoint.getSignature() : " + joinPoint.getSignature());
        if(joinPoint.getArgs().length > 0) {
            System.out.println("before joinPoint.getArgs()[0] : "
            + joinPoint.getArgs()[0]);
        }
    }
}
