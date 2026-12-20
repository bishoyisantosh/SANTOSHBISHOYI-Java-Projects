import java.util.*;
public class Main {
    
    static String solve(String[] args) {
        if(args.length!=2)throw new IllegalArgumentException("Expected 2 integer arguments");
        for(String item:args){int v=Integer.parseInt(item);if(v<0||v>10000)throw new IllegalArgumentException("Use integers from 0 to 10000");}
        int a=Integer.parseInt(args[0]);int b=Integer.parseInt(args[1]);
        if(a==0||b==0)return "0";
        int x=a,y=b;while(y!=0){int r=x%y;x=y;y=r;}return ""+(a==0?0:a/x*b);
    }
    public static void main(String[] args) {
        try { System.out.println(solve(args)); }
        catch(RuntimeException e) { System.err.println("Invalid input: "+e.getMessage()); System.exit(1); }
    }
}
