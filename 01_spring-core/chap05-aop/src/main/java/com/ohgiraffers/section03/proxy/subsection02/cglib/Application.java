package com.ohgiraffers.section03.proxy.subsection02.cglib;

import com.ohgiraffers.section03.proxy.common.OhgiraffersStudent;
import com.ohgiraffers.section03.proxy.common.Student;
import org.springframework.cglib.proxy.Enhancer;

public class Application {
    public static void main(String[] args) {
        /* 2. CGLib Proxy 방식
        * 바이트코드를 조작하며 Target Object는 interface, class 모두 가능
        * */
        OhgiraffersStudent student = new OhgiraffersStudent();
        Handler handler = new Handler(student);

        OhgiraffersStudent proxy = (OhgiraffersStudent) Enhancer.create(
                OhgiraffersStudent.class, handler
        );
        proxy.study(16);
    }
}
