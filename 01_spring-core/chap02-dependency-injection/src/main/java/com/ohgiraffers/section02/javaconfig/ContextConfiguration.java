package com.ohgiraffers.section02.javaconfig;

import com.ohgiraffers.common.Account;
import com.ohgiraffers.common.MemberDTO;
import com.ohgiraffers.common.PersonalAccount;
import org.springframework.context.annotation.Bean;

import java.lang.reflect.Member;

public class ContextConfiguration {
    /* 인터페이스 타입으로 빈 등록 가능 */
    @Bean
    public Account accountGenerator() {
        return new PersonalAccount(20, "123-4567-89");
    }

    /* bean 등록에 사용 된 메소드를 호출하여 의존성 주입을 처리할 수 있다. */
    @Bean
    public MemberDTO memberGenerator() {
        /* 1. 생성자 주입 */
        /*return new MemberDTO(
          1, "홍길동", "010-1234-5678", "hong@gmail.com",
          accountGenerator()
        );*/

        /* 2. 세터 주입 */
        MemberDTO memberDTO = new MemberDTO();
        memberDTO.setPersonalAccount(accountGenerator());
        return memberDTO;
    }


}
