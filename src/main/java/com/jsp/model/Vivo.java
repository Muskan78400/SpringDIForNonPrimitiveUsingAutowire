package com.jsp.model;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
public class Vivo implements Mobile {

    @Override
    public void call(){
        System.out.println("Vivo is calling");
    }
}
