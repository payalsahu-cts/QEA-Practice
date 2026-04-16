package TestNGPractice;

import org.testng.annotations.*;

public class ParamtersDemo {

    @Test
    @Parameters({"a","b"})
    public void add(int a, int b){
        System.out.println(a+b);
    }
    @Test
    @Parameters({"a","b"})
    public void sub(int a, int b){
        System.out.println(a-b);
    }
    @Test
    @Parameters({"a","b"})
    public void mul(int a, int b){
        System.out.println(a*b);
    }
    @Test
    @Parameters({"a","b"})
    public void div(int a, int b){
        System.out.println(a/b);
    }

}
