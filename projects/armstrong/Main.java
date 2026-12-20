import java.util.*;
public class Main {
    
    static String solve(String[] args) {
        if(args.length!=1)throw new IllegalArgumentException("Expected 1 integer arguments");
        for(String item:args){int v=Integer.parseInt(item);if(v<0||v>10000)throw new IllegalArgumentException("Use integers from 0 to 10000");}
        int a=Integer.parseInt(args[0]);
        
        String s=""+a;int sum=0;for(char ch:s.toCharArray())sum+=(int)Math.pow(ch-'0',s.length());return ""+(sum==a);
    }
    public static void main(String[] args) {
        try { System.out.println(solve(args)); }
        catch(RuntimeException e) { System.err.println("Invalid input: "+e.getMessage()); System.exit(1); }
    }
}
