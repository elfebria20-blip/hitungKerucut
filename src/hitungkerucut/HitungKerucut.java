/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package hitungkerucut;
import java.util.Scanner;

/**
 *
 * @author macproi52019
 */
public class HitungKerucut {
    public double hitungVolume(int diameter, int tinggi) {
        int r = diameter / 2;
        return (1.0/3) * Math.PI * r * r * tinggi;
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        HitungKerucut k = new HitungKerucut();
        
        System.out.print("Masukkan diameter : ");
        int d = input.nextInt();
        
        System.out.print("Masukkan tinggi : ");
        int t = input.nextInt();
        
        System.out.println("Volume Kerucut = " + k.hitungVolume(d, t));
    }
    
}


    
    

