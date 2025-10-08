package com.yt.maven;
import java.util.Scanner;

import org.apache.commons.lang3.StringUtils;
public class App 
{
    public static void main( String[] args )
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Provide a non numeric String:");
        
        if(isNumeric(sc.nextLine())) {
        	System.out.println("The provided String is numeric!");
        }else {
        	System.out.println("The provided String is valid.");
        }
        sc.close();
    }
    
    private static boolean isNumeric(String nextLine) {
    	return StringUtils.isNumeric(nextLine);
    	
    }
}
