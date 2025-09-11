package com.whussain.springcore.hola;

public class Message {

    private static String message;

    public Message() {
    }
    public Message(String message) {
        this.message=message;
    }

    public static String getMessage() {
        return message;
    }
    public static void setMessage(String message) {
        Message.message = message;
    }

    @Override
    public String toString() {
        return "Message{}"+message;
    }
    public void init(){
        System.out.println("The Initiazilation method invoked!!!!");
    }
    public void destroy(){
        System.out.println("The destro method has been invoked..!!!");
    }


}
