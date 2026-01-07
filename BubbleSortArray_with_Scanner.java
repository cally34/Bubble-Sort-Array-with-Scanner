/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.hellojava;

/**
 *
 * @author gmlol
 */

import java.util.Scanner;
public class BubbleSortArray_with_Scanner {
    public static void main(String[] args) {
        Scanner scanner = new java.util.Scanner(System.in);
        
        System.out.println("Enter number of elements: ");
        int size = scanner.nextInt();
        
        int[] array = new int[size];
        for(int i = 0; i < size; i++){
            System.out.print("Enter a number: ");
            array[i] = scanner.nextInt();
            
        }
        
        scanner.close();
        
        bubbleSort(array);
        
        for(int i : array){
            System.out.print(i + " ");
        }
    }
    
    public static void bubbleSort(int array[]){
        for(int i = 0; i < array.length - 1; i++){
            for(int j = 0; j < array.length - i - 1; j++){
                if(array[j] > array[j+1]){
                    int temp = array[j];
                    array[j] = array[j+1];
                    array[j+1] = temp;
                  }
         }
        
        }
    }
    
}
