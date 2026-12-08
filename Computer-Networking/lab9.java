//Develop a program for a simple RSA algorithm to encrypt and decrypt the data

import java.util.*;
import java.math.*;

public class RSA{
  public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
    BigInteger p = BigInteger.valueOf(61);
    BigInteger q = BigInteger.valueOf(53);
    BigInteger n = p.multiply(q);
    BigInteger phi = p.subtract(BigInteger.ONE).multiply(q.subtract(BigInteger.ONE));
    BigInteger e = BigInteger.valueOf(17);
    BigInteger d = e.modInverse(phi);
    
    System.out.println("Public Key: ("+e+","+n+")");
    System.out.println("Private Key: ("+d+","+n+")");
    
    System.out.println("Enter Message: ");
    String msg = sc.nextLine();
    String dec = "";
    System.out.println("Encrypted: ");
    for(char ch:msg.toCharArray()){
      BigInteger c = BigInteger.valueOf(ch).modPow(e,n);
      System.out.println(c+" ");
      dec+=(char)c.modPow(d,n).intValue();
    }
    System.out.println("\nDecrypted: "+dec);
  }
}
