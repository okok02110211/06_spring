package com.ohgiraffers.section03.componentscan;

import org.springframework.context.annotation.ComponentScan;

/* @ComponentScan : @Component 어노테이션이 붙은 클래스를 스캐닝해서 빈 등록
* basePackages 는 기입하지 않으면 default가 현재 패키지 기준이 된다. */
@ComponentScan(basePackages = "com.ohgiraffers")
public class ConfigurationContext {
}
