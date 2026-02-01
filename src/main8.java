///import java.util.*;
import java.io.BufferedReader;

import java.io.IOException;
import java.io.InputStreamReader;

public class main8{
    public static void main(String[] args)throws IOException {

        BufferedReader input=new BufferedReader(new InputStreamReader(System.in));
        System.out.println("enter the value");

        String name=input.readLine();
        System.out.println("input value is :"+name);
    }
}


