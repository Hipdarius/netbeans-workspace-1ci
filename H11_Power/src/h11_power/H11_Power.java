/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package h11_power;

/**
 *
 * @author Darius
 */
public class H11_Power {

    /**
     * @param args the command line arguments
     */
    
    public static double power(int x, int n) {
        
        if(n < 0) 
            return 1/power(x, -n);
        else if(n==0)
            return 1;
        else
            return x*power(x,n-1);
    }
    
    public static void main(String[] args) {
        System.out.println(H11_Power.power(10,7));
    }
    
}
