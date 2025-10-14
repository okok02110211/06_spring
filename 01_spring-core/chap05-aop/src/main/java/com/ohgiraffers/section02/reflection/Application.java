package com.ohgiraffers.section02.reflection;

import java.lang.reflect.*;

public class Application {
    public static void main(String[] args) {
        Class class1 = Account.class;
        System.out.println("class1 : " + class1);

        Class class2 = new Account().getClass();
        System.out.println("class2 : " + class2);

        try {
            Class class3 = Class.forName("com.ohgiraffers.section02.reflection.Account");
            System.out.println("class3 : " + class3);

            double[] arr = {0.1, 0.2};
            System.out.println(arr);
            Class class4 = Class.forName("[D");
            Class class5 = double[].class;
            System.out.println("class4 : " + class4);
            System.out.println("class5 : " + class5);

            /* 클래스의 메타 정보를 이용하여 여러가지 정보를 반환 받는 메소드를 제공한다. */

            // 상속 된 부모 클래스 반환
            Class superClass = class1.getSuperclass();
            System.out.println("superClass : " + superClass);

            // 필드 반환
            Field[] fields = class1.getDeclaredFields();
            for(Field field : fields) {
                System.out.println("modifier : " + Modifier.toString(field.getModifiers()));
                System.out.println("type : " + field.getType());
                System.out.println("name : " + field.getName());
            }

            // 생성자 반환
            Constructor[] constructors = class1.getConstructors();
            for(Constructor constructor : constructors) {
                System.out.println("name : " + constructor.getName());
                Class[] params = constructor.getParameterTypes();
                for(Class param : params) System.out.println("paramType : " + param.getTypeName());
            }

            /* 특정 생성자를 활용해서 객체 생성하기 */
//            Account acc = (Account) constructors[0].newInstance("20", "110-1234-567", "1234", 1000);
//            System.out.println(acc.getBalance());

            // 메소드 반환
            Method[] methods = class1.getMethods();
            for(Method method : methods) {
                System.out.print(Modifier.toString(method.getModifiers()) + " ");
                System.out.print(method.getReturnType().getSimpleName() + " ");
                System.out.println(method.getName());
            }

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
