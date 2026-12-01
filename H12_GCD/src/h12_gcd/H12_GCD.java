/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package h12_gcd;

/**
 *
 * @author Darius
 */
public class H12_GCD {

    /**
     * @param args the command line arguments
     */
    
    public static double gcd(int x, int y) {
        if(y<0) y=-y;
        if(x<0) x=-x;
        
        if(y==0)
            return x;
        else
            return gcd(y, x%y);
    }
    
    public static void main(String[] args) {
        System.out.println(H12_GCD.gcd(24, 6));
    }
    
}
