import java.util.*;
public class Main {
    
    static String solve(String[] args) {
        if(args.length!=1)throw new IllegalArgumentException("Expected 1 integer arguments");
        for(String item:args){int v=Integer.parseInt(item);if(v<0||v>10000)throw new IllegalArgumentException("Use integers from 0 to 10000");}
        int a=Integer.parseInt(args[0]);
        if(a<1||a>3999)throw new IllegalArgumentException("Use 1–3999");
        int[] vals={1000,900,500,400,100,90,50,40,10,9,5,4,1};String[] names={"M","CM","D","CD","C","XC","L","XL","X","IX","V","IV","I"};StringBuilder s=new StringBuilder();for(int i=0;i<vals.length;i++)while(a>=vals[i]){s.append(names[i]);a-=vals[i];}return s.toString();
    }
    public static void main(String[] args) {
        try { System.out.println(solve(args)); }
        catch(RuntimeException e) { System.err.println("Invalid input: "+e.getMessage()); System.exit(1); }
    }
}
