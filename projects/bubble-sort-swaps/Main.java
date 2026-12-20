import java.util.*;
public class Main {
    
    static String solve(String[] args) {
        if(args.length!=3)throw new IllegalArgumentException("Expected 3 integer arguments");
        for(String item:args){int v=Integer.parseInt(item);if(v<0||v>10000)throw new IllegalArgumentException("Use integers from 0 to 10000");}
        int a=Integer.parseInt(args[0]);int b=Integer.parseInt(args[1]);int c=Integer.parseInt(args[2]);
        
        int[] x={a,b,c};int swaps=0;for(int i=0;i<x.length;i++)for(int j=0;j<x.length-1-i;j++)if(x[j]>x[j+1]){int t=x[j];x[j]=x[j+1];x[j+1]=t;swaps++;}return ""+swaps;
    }
    public static void main(String[] args) {
        try { System.out.println(solve(args)); }
        catch(RuntimeException e) { System.err.println("Invalid input: "+e.getMessage()); System.exit(1); }
    }
}
