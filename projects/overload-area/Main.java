import java.util.*;
public class Main {
    static int area(int x){return x*x;} static int area(int x,int y){return x*y;}
    static String solve(String[] args) {
        if(args.length!=2)throw new IllegalArgumentException("Expected 2 integer arguments");
        for(String item:args){int v=Integer.parseInt(item);if(v<0||v>10000)throw new IllegalArgumentException("Use integers from 0 to 10000");}
        int a=Integer.parseInt(args[0]);int b=Integer.parseInt(args[1]);
        
        return area(a)+" / "+area(a,b);
    }
    public static void main(String[] args) {
        try { System.out.println(solve(args)); }
        catch(RuntimeException e) { System.err.println("Invalid input: "+e.getMessage()); System.exit(1); }
    }
}
