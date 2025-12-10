package com.example.demo;

import net.bytebuddy.implementation.bind.annotation.Super;

public class son extends father{



    public void son()
    {
    }
    public void son(String name,int age)
    {

    }
    public void eat(){
        System.out.println("儿子吃饭");
    }
    public void sleep(){
        System.out.println("儿子睡觉");
    }
    public void work(){
        System.out.println("儿子工作");
    }
}
