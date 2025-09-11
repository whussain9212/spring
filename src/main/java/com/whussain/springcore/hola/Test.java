package com.whussain.springcore.hola;

import org.springframework.context.support.AbstractApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Test {
    public static void main(String args[]){
        AbstractApplicationContext context=new ClassPathXmlApplicationContext("config.xml");
        //Now get the object
        Message message= (Message) context.getBean("messageHola");
        System.out.println("The message ==="+message);
        //I need to invoke shutdownhook, to invokde the destry method of bean
        context.close();
    }
}
