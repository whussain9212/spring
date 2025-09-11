package com.whussain.springcore;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        System.out.println( "Hello World!" );
        ApplicationContext context = new ClassPathXmlApplicationContext("applicationContext.xml");
        //Get the context bean
        MyBean myBean= (MyBean) context.getBean("myBean");
        System.out.println(myBean.toString());

        //Get the reference type using Constructor injection
        ClassDependentOnMyBean classDependentOnMyBeanUsingConstructor=(ClassDependentOnMyBean) context.getBean("dependecyBeanConstructorInjection");
        System.out.println("The constructor injection using reference="+classDependentOnMyBeanUsingConstructor.toString());

       //Get the reference type of bean using setter injection
        ClassDependentOnMyBean classDependentOnMyBean= (ClassDependentOnMyBean) context.getBean("dependencyBean");
        //Now print the Bean
        System.out.println("The setter injection using reference" +classDependentOnMyBean.toString());
    }
}
