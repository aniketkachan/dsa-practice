package com;

public class HelloWorld {

    public static void main(String[] args){
        String name = "Daksh";
        System.out.println("My name is "+ name);
        for (char c : name.toCharArray()){
            System.out.println(c);
        }
    }
}
