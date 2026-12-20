import java.util.*;
public class Main {
    
    static String solve(String[] args) {
        if(args.length!=1)throw new IllegalArgumentException("Expected 1 integer arguments");
        for(String item:args){int v=Integer.parseInt(item);if(v<0||v>10000)throw new IllegalArgumentException("Use integers from 0 to 10000");}
        int a=Integer.parseInt(args[0]);
        
        Optional<Integer> x=a==0?Optional.empty():Optional.of(a);return x.map(Object::toString).orElse("No assigned value");
    }
    public static void main(String[] args) {
        try { System.out.println(solve(args)); }
        catch(RuntimeException e) { System.err.println("Invalid input: "+e.getMessage()); System.exit(1); }
    }
}
