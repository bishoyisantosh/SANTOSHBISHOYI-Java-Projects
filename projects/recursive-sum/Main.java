import java.util.*;
public class Main {
    static int sum(int x){return x<=0?0:x+sum(x-1);}
    static String solve(String[] args) {
        if(args.length!=1)throw new IllegalArgumentException("Expected 1 integer arguments");
        for(String item:args){int v=Integer.parseInt(item);if(v<0||v>10000)throw new IllegalArgumentException("Use integers from 0 to 10000");}
        int a=Integer.parseInt(args[0]);
        if(a>1000)throw new IllegalArgumentException("Use 0–1000");
        return ""+sum(a);
    }
    public static void main(String[] args) {
        try { System.out.println(solve(args)); }
        catch(RuntimeException e) { System.err.println("Invalid input: "+e.getMessage()); System.exit(1); }
    }
}
