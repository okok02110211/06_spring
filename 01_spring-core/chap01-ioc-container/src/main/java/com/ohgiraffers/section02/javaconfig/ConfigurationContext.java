package com.ohgiraffers.section02.javaconfig;

import com.ohgiraffers.common.MemberDTO;
import org.springframework.context.annotation.Bean;

public class ConfigurationContext {

    /* @Bean 을 통해 빈 등록
    * 별도의 설정이 없을 경우 메소드명이 bean name이 되므로 필요하다면 설정 */
    @Bean(name = "member")
    public MemberDTO getMember() {
        return new MemberDTO(2, "user02", "pass02", "유관순");
    }
}
