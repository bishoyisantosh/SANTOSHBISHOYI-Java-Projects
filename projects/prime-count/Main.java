import java.util.*;
public class Main {
    
    static String solve(String[] args) {
        if(args.length!=1)throw new IllegalArgumentException("Expected 1 integer arguments");
        for(String item:args){int v=Integer.parseInt(item);if(v<0||v>10000)throw new IllegalArgumentException("Use integers from 0 to 10000");}
        int a=Integer.parseInt(args[0]);
        if(a>10000)throw new IllegalArgumentException("Use 0–10000");
        int count=0;for(int i=2;i<=a;i++){boolean p=true;for(int j=2;j<=i/j;j++)if(i%j==0){p=false;break;}if(p)count++;}return ""+count;
    }
    public static void main(String[] args) {
        try { System.out.println(solve(args)); }
        catch(RuntimeException e) { System.err.println("Invalid input: "+e.getMessage()); System.exit(1); }
    }
}
