import java.util.*;
public class Main {
    
    static String solve(String[] args) {
        if(args.length!=1)throw new IllegalArgumentException("Expected 1 integer arguments");
        for(String item:args){int v=Integer.parseInt(item);if(v<0||v>10000)throw new IllegalArgumentException("Use integers from 0 to 10000");}
        int a=Integer.parseInt(args[0]);
        
        long x=a;int steps=0;while(x>1&&steps<10000){x=x%2==0?x/2:3*x+1;steps++;}return ""+steps;
    }
    public static void main(String[] args) {
        try { System.out.println(solve(args)); }
        catch(RuntimeException e) { System.err.println("Invalid input: "+e.getMessage()); System.exit(1); }
    }
}
