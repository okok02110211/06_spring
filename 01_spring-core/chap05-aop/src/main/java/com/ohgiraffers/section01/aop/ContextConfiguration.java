package com.ohgiraffers.section01.aop;

import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.EnableAspectJAutoProxy;

@Configuration
/* proxyTargetClass = true : Proxy 객체 생성 방식으로 CGLib 방식을 사용
* target object가 interface가 아닌 class여도 적용 가능한 방식 */
@EnableAspectJAutoProxy(proxyTargetClass = true)
public class ContextConfiguration {
}
