package io.github.TheHimanshuSpot.stackTrace;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.stream.Collectors;

public class StrackWalkerTest {

    public static void main(String... string){
        System.out.println("Test 1 with factorial method");

        int r = factorial(3);
        System.out.println(r+" is the answer");

        System.out.println("Test 2 with method calls");
        callOne();;

    }

    public static int factorial(int n){

        StackWalker walker = StackWalker.getInstance();
        System.out.println("factorial("+n+"):");
        walker.forEach(System.out::println);
        if(n<=1)
            return 1;
        else {
            int r= n*factorial(n-1);
            System.out.println(r);
            return r;
        }
    }

    public static void callOne(){
        callTwo();
        var t  = new Throwable();
        t.printStackTrace(System.out);

    }
    public static void callTwo(){
        callThree();
    }
    public static void callThree(){
        StackWalker walker = StackWalker.getInstance();
        walker.forEach(System.out::println);
        callFour();
    }
    public static void callFour(){
        StackWalker walker = StackWalker.getInstance();
        ArrayList<String> list = walker.walk(stream->{
            return stream.map(frame->frame.getMethodName()).collect(Collectors.toCollection(ArrayList::new));
        });
        System.out.println(list);
    }
}
