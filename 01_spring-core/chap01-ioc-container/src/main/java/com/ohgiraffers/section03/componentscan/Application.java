package com.ohgiraffers.section03.componentscan;

import com.ohgiraffers.common.MemberDAO;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Application {
    public static void main(String[] args) {
        ApplicationContext applicationContext
                = new AnnotationConfigApplicationContext(ConfigurationContext.class);

        /* 해당 IoC Container에 등록 된 bean을 모두 출력 */
        String[] beanNames = applicationContext.getBeanDefinitionNames();
        for(String beanName : beanNames) System.out.println("beanName : " + beanName);

        MemberDAO memberDAO = applicationContext.getBean("memberDAO", MemberDAO.class);
        System.out.println(memberDAO.selectMember(1));
    }
}
