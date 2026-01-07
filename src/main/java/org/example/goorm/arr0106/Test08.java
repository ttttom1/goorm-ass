package org.example.goorm.arr0106;

public class Test08 {
    public static void main(String[] args){


        for(int i = 1; i <= 100 ; i++){
            StringBuilder result = new StringBuilder();
            result.append(i);
            if(i%3==0){
                result.append(" foo");
            }if(i%5==0){
                result.append(" bar");
            }if(i%7==0){
                result.append(" baz");
            }
            System.out.println(result.toString().trim());
        }
    }
}
