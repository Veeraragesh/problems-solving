// ****** JAVA Notes and Concepts ******

// Normal code > compiler changing  as a byte code > byte code goes to JVM > JVM converts machine readable code > and finally its getting excuted 

// main function only excutes like index page in the html 

// Java is object oriented programming language so we must give class

//importing the needs:

import java.lang.System;
import java.util.Scanner;

// First program

// class first{
//     public static void main(String args[])
//     {
//         System.out.print("first java program");
//     }
// }



// variables and datatypes:
//Datatypes: int, String, 

// class first {
//     public static void main(String args[]){
//         int no1 = 8;
//         int no2 = 10;
//         int no3 = 10;
//         int tot = no1 + no2 + no3;
//         System.out.print(tot);
//     }
// }


// java input: (we use scanner for getting input, system for showing output )

// To use scanner we need to create object for it

// class first{
//     public static void main(String args[]){
//        Scanner input = new Scanner(System.in);
//        System.out.println("enter no1");
//        int no1 = input.nextInt();          //nextInt is for the integer input  
//        System.out.println("enter no2");    
//        int no2 = input.nextInt();
//        int total = no1 + no2;
//        System.out.println(total);

//        // for string input use String data type and use nextLine
//        //eg: String a = input.nextLine();
//     }  
// }


// Practice question

//1.
// class first{
//     public static void main(String args[]){
//        Scanner input = new Scanner(System.in);
//        System.out.println("enter name: ");
//        String name = input.nextLine();          //nextInt is for the integer input  
//        System.out.println("enter age: ");    
//        int age = input.nextInt();

//        System.out.println("Name: " + name);
//        System.out.println("Age: " + age);
//     }}


//3.

// class first{
//     public static void main(String args[]){
//        Scanner input = new Scanner(System.in);
//        System.out.println("enter a: ");
//        int a = input.nextInt();          //nextInt is for the integer input  
//        System.out.println("enter b: ");    
//        int b = input.nextInt();
//         System.out.println("enter c: ");    
//        int c = input.nextInt();

//        int d  = a * b * c;
//        int e  = a + b + c;
//        int div = d/e;

// System.out.println("d: " + d);
// System.out.println("e: " + e);
// System.out.println("divided value d by e: " + div);


//     }}


//4.

// class first{
//     public static void main(String args[]){
//        Scanner input = new Scanner(System.in);
//            System.out.println("enter name: "); 
//       String name = input.nextLine();

//           System.out.println("enter score: "); 
//       int score = input.nextInt();
//        input.nextLine(); // add this before asking string input
//           System.out.println("enter dept: "); 
//       String dept = input.nextLine();

//   int con = score/10;

// System.out.println("values 1: " + name);

// System.out.println("values 2: " + con);

// System.out.println("values 3: " + dept);
  


//     }}

//If Else

// class first{
//     public static void main(String args[]){
//         boolean rain = false;

//         if (rain){
//             System.out.println("Enjoy rain"); 
//         }
//         else{
//              System.out.println("Enjoy sunlight");

//         }
//     }
// }

//If Else with comparative operators


// class first{
//     public static void main(String args[]){
     

//         if (5 > 4){
//             System.out.println("5 is bigger");
//         }
//         else{
//              System.out.println("5 is smaller");

//         }
//     }
// }


// class first{
//     public static void main(String args[]){

//         Scanner input = new Scanner(System.in);
        
//     System.out.println("enter a string: ");
    
//    String r = input.nextLine();;

//         if(r.equals("ee")){
//                 System.out.println("yes");
//         }
//         else{
//              System.out.println("no");
//         }
//     }
// }


// class first{
//     public static void main(String args[]){

//         Scanner input = new Scanner(System.in);
        
//     System.out.println("enter a no: ");
    
//      int no = input.nextInt();;

//       if(no % 3 == 0 && no % 5 == 0){
//         System.out.println("yes divisible");
//       }
//       else{
//         System.out.println("not divisible");
//       }
//     }
// }


// class first{
//     public static void main(String args[]){

//         Scanner input = new Scanner(System.in);
        
//     System.out.println("enter a no: ");
    
//      int no = input.nextInt();

//       if(no % 2 == 0){
//         System.out.println("EVEN No");
//       }
//       else{
//         System.out.println("ODD No");
//       }
//     }
// }


//if else if

// practice question 1
// class first{
//     public static void main(String args[]){
//         int score  = 70;

//         if(score < 50){
//             System.out.println("you  need to improve");
//         }
//         else if(score > 50 && score <= 70){
//             System.out.println("Good job");
//         }
//         else{
//             System.out.println("Excellent performance");
//         }
//     }
// }

// Nested if else

// class first{
//     public static void main(String args[]){
   
//    int no = 15;

//    if(no > 0){

//     if(no % 2 == 0){
//         System.out.println("No is even no");        
//     }
//     else{
//                 System.out.println("No is not an even no");        

//     }
//     }
//      else{
//                         System.out.println("No is 0 so its not an even no");        

//     }
    

//     }
// }


//Ternary operator

// Condition ? true block : false block

// class first{
//     public static void main(String args[]){
//         boolean rain = false;

//         String result = rain ? "Yes" : "No";
//          System.out.println(result +" Raining");  

//     }
// }

//practice question

// class first{
//     public static void main(String args[]){
//        int no1 = 16;
//        int no2 = 11;



//         String result = no1>no2 ? "no1 is big" : "no2 is big";
//          System.out.println(result);  

//     }
// }

// for loop
//----------

// class first{
//     public static void main(String args[]){
//         for(int no = 10; no >= 1; no --){
//             System.out.println(no);
//         }
//     }
// }

//practice question 1 for loop

// class first{
//     public static void main(String args[]){

//         Scanner input = new Scanner(System.in);
        
//         System.out.println("Enter A: ");
//         int a = input.nextInt();

//         System.out.println("Enter B: ");
//         int b = input.nextInt();


//         for(int no = a; no <= b; no ++){     // input a = 1 , b = 5
//             System.out.println(no);
//         }
//     }
// }

//practice question 2 for loop

// class first{
//     public static void main(String args[]){

// int count = 0; 

//         for(int no = 1; no <= 10; no ++){   
//             // System.out.println(no);
//              if(no % 2 == 0){
//                   count++;
//             System.out.println("even no count: "+ count);
          
//              }
//              else{
//                 System.out.println("odd: "+no);
//              }
//         }
       
//     }
// }


//array 
//getting array and getting input using loop
// class first{
//     public static void main(String args[]){
//         Scanner input = new Scanner(System.in);

//     int[] arr = new int[5];
//     int sum = 0;
//     for(int i = 0;i < arr.length;i++){
//         System.out.println("Enter no " + (i + 1));
//         arr[i] = input.nextInt();
//         sum += arr[i];
//     }

//   // int total = arr[0] + arr[1] + arr[2] + arr[3] + arr[4];
//     System.out.println("total: " + sum);
//     }
// }


//taking input of 5nos and printing those input nos

// class first{
//     public static void main(String args[]){
//         Scanner scanner = new Scanner(System.in);
//         int[] numbers = new int[5];  // Declare an array of size 5

//         // Taking input
//         for (int i = 0; i < numbers.length; i++) {
//             System.out.print("Enter number " + (i + 1) + ": ");
//             numbers[i] = scanner.nextInt();
//         }

//         // Printing using for loop
//         System.out.println("You entered:");
//         for (int i = 0; i < numbers.length; i++) {
//             System.out.println("Number " + (i + 1) + ": " + numbers[i]);
//         }

//            // Printing the input numbers using foreach loop
//         // System.out.println("You entered:");
//         // for (int num : numbers) {
//         //     System.out.print(num + " ");  // Print numbers with space
//         // }


// }
// }


//printing two table using for loop

// class first{
//     public static void main(String args[]){
//         Scanner input = new Scanner(System.in);
//         int[] numbers = new int[21];  // Declare an array of size 5
//        System.out.println("which nos table you want :");
//        int no = input.nextInt();
//         for(int i=1;i<numbers.length;i++){
//             System.out.println(i + "x" + no + "=" + (i*no)); 
//         }
// }
// }


// printing middle element of array

// class first{
//     public static void main(String args[]){
//        Scanner scanner = new Scanner(System.in);

//         // Taking input for array size
//         System.out.print("Enter the size of the array: ");
//         int size = scanner.nextInt();

//         int[] numbers = new int[size];  // Declare array with user-defined size

//         // Taking input for array elements
//         System.out.println("Enter " + size + " elements:");
//         for (int i = 0; i < size; i++) {
//             numbers[i] = scanner.nextInt();
//         }

//           // Finding the middle element
//         if (size % 2 == 1) {
//             // If size is odd, print the exact middle element
//             System.out.println("Middle element: " + numbers[size / 2]);
//         } else {
//             // If size is even, print both middle elements
//             System.out.println("Middle elements: " + numbers[(size / 2) - 1] + ", " + numbers[size / 2]);
//         }

// }
// }


//Nested for loop

// patterns   *
//            **
//            ***

// class first{
//     public static void main(String args[]){

//         for(int j=1;j<=3;j++){
//             for(int i=1;i<=j;i++){
//             System.out.print("*"); 
//         }
//         System.out.println(); 
//         }
       
// }
// }

//  ***
//  **
//  *
// class first{
//     public static void main(String args[]){

//         for(int j=3;j>=1;j--){
//             for(int i=1;i<=j;i++){
//             System.out.print("*"); 
//         }
//         System.out.println(); 
//         }
       
// }
// }

//while loop

//while loop will run until the condition satisfied 

// class first{
//     public static void main(String args[]){

//        int i = 1;
//        while(i<=10){
//         System.out.println(i);
//         i++;
//        }
// }
// }

//Creating random number

//loop will stop until find that number

// import java.util.Random;  // to create random number

// class first{
//     public static void main(String args[]){

//       Random random = new Random();
//       int newnum = 0; //bound is with in that particular number
//     //   System.out.println(newnum); 
    
//     while(newnum != 5){
//         newnum = random.nextInt(11);
     
//         System.out.println("no : "+ newnum);

//     }
// }
// }

//Do while loop
// if while condition is true it will again excute the do statement
// import java.util.Random;  // to create random number

// class first{
//     public static void main(String args[]){
// int count = 0;
//    do{
//     System.out.println("Hello");
//     count ++;
//  }while(count<=3);

//       }
// }

// getting input unitil user enters right input
// here best example for loop will run until the condition satisfies
// class first{
//     public static void main(String args[]){
// int count = 0;

// Scanner input = new Scanner(System.in);
//    do{
//     System.out.println("enter above 5");
//     count = input.nextInt();
//  }while(count<5);
        
//       }
// }

//---------***********------------

// class and objects  
// in one class we can have many many classes

// class first{

//     int pen = 20;
//     int pencil = 10;

//     public static void main(String args[]){

//     first stationary = new first(); // creating objects for class

//     System.out.println("price of pen :" + stationary.pen);
        
//       }
// }


//creating many objects example

// public class first{
//     String name = "";
//     int age = 0;

//     public static void main(String[] args){


//         first person1 = new first();  // creating first object

//         person1.name = "veera";
//         person1.age = 21;

//         first person2 = new first();

//         person2.name = "ragesh";
//         person2.age = 22;

//         System.out.println("person 1 name: " + person1.name);
//         System.out.println("person 1 name: " + person1.age);

//         System.out.println("person 2 name: " + person2.name);
//         System.out.println("person 2 name: " + person2.age);


        
//     }
// }


//Functions 

//if set of code needed to run repeatedly that is called functions

// public class first{
//     void hello(){
//         System.out.println("Hello function functioned");
//     }
//     public static void main(String args[]){
//       first fun1 =  new first();
//        fun1.hello();
//     }
// }

//practice questions for function
// public class first{

//     int a=10;
//     int b=20;          

//     void hello(){
//         int c = a + b;
//         System.out.println("total: " + c);
//     }
//     public static void main(String args[]){
//       first fun1 =  new first();
//        fun1.hello();
//     }
// }

//function with parameter

// public class first{
//     void hello(int money){
        
//          System.out.println("Money: " + money);
//           System.out.println("Hello function functioned");
//     }
//     public static void main(String args[]){
//       first func1 =  new first();
//        func1.hello(10000000);

//     }
// }

//function with parameter practice question
// public class first{
//     void add(int no1,int no2){
//         System.out.println("Add: " + (no1+no2));
//     }

//       void sub(int no1,int no2){
//         System.out.println("sub: " + (no1-no2));
//     }

//       void mul(int no1,int no2){
//         System.out.println("mul: " + (no1*no2));
//     }

//       void div(int no1,int no2){
//         System.out.println("div: " + (no1/no2));
//     }
//     public static void main(String args[]){
//          first sum =  new first();
//          sum.add(10,10);
         
//          first sub =  new first();
//          sum.sub(20,10);
         
//          first mul =  new first();
//          sum.mul(10,10);

//          first div =  new first();
//          sum.div(10,10);
//     }
// }

// return keyword

// public class first{
//     int hello(int money){
//        int remaining = money - 8;
//        return remaining;
//     }
//     public static void main(String args[]){
//       first func1 =  new first();
//       int ans = func1.hello(10);
//       System.out.println(ans);

//     }
// }

// public class first{
//     int add(int no1, int no2){
    
//        return no1 + no2;
//     }
//     public static void main(String args[]){
//       first func1 =  new first();
//       int ans = func1.add(10,5);
//       System.out.println(ans);

//     }
// }

// practice question

// public class first{
//     void evenoradd(int no){
    
//     if(no % 2 == 0){
//         System.out.println(no +" is Even no.");
//     }
//     else{
//         System.out.println(no +" is Odd no.");
//     }
//         //  return;
//     }
//     public static void main(String args[]){
//     Scanner input = new Scanner(System.in);

//     System.out.println("Enter no: ");
//     int no = input.nextInt();

//     first obj = new first();

//     obj.evenoradd(no);

//     }
// }

//pattern printing

// step 1: run the outer loop for number of lines of pattern

// step 2: identify for every row no how many columns are there and
// types of elements in column

// step 3: what do you need to print


//*
//**
//***
//**** 

// public class first{
    
//     public static void main(String args[]){
    
//     for(int row=1;row<=5;row++){
//         for(int col=1;col<=row;col++){
//             System.out.print("*");
//         }
//         System.out.println();
//     }

//     }
// }


//*****
//*****
//*****
//***** 

// public class first{
    
//     public static void main(String args[]){
    
//     for(int row=1;row<=5;row++){
//         for(int col=1;col<=5;col++){
//             System.out.print("*");
//         }
//         System.out.println();
//     }

//     }
// }


//if dont know about patterns logic find the formula relating rows and columns

//****
//***
//**
//*

//2nd for loop col<=n+1-row  (n means no of size like 5 stars)
// public class first{
    
//     public static void main(String args[]){
    
//     for(int row=1;row<=5;row++){
//         for(int col=1;col<=5+1-row;col++){
//             System.out.print("*");
//         }
//         System.out.println();
//     }
//   }
// }


//1
//12
//123
//1234
//12345


// public class first{
    
//     public static void main(String args[]){
    
//     for(int row=1;row<=5;row++){
//         for(int col=1;col<=row;col++){
//             System.out.print(col);
//         }
//         System.out.println();
//     }

//     }
// }


//*
//**
//***
//****
//****
//***
//**
//*













//Array with 2D arrays and Array List

//getting input in arrays using loop


// public class first{
    
//     public static void main(String args[]){
//     int[] arr = new int[5];
    
//     Scanner input = new Scanner(System.in);


//     for(int i = 0; i < arr.length; i++){
//         System.out.println("enter "+(i+1));
//         arr[i] = input.nextInt();
//     }


//     }
// }

//getting input in arrays using foreach loop


// public class first{
    
//     public static void main(String args[]){
//     int[] arr = new int[5];
    
//     Scanner input = new Scanner(System.in);


//     for(int i = 0; i < arr.length; i++){
//         System.out.println("enter "+(i+1));
//         arr[i] = input.nextInt();
//     }

//     for(int printnos: arr){
//         System.out.println("nos: " + printnos);
//     }
    

//     }
// }


//array of objects which is non primitives

//2D array
//     public class first{
//     public static void main(String args[]){
//  //   int[][] arr2D = new int[5][];  // 2d array created in new int 1st is row 2nd is column
    
//    int[][] arr2D = {
//     {1,2,3},
//     {4,5},
//     {6,7,8,9}

//     }
//    }


//     }


//Linear search

// public class first{
//     public static void main(String args[]){    
//       int[] arr = {2,5,6,8,9};

// Scanner input  =  new Scanner(System.in);

// System.out.println("Enter a no to find: ");

// int no = input.nextInt();
// boolean found = false;
// for(int i = 0; i < arr.length; i++){
//     if(arr[i] == no){
//         found = true;
//         System.out.println(no + "is found in index no "+ i);
//         break;
//  }
// }

// if(!found){
//     System.out.println(no + " is not found");
// }

//     }
//    }


//linear search with strings
//if looping should be done with foreach make an array that string using to array function

// public class first{
//     public static void main(String args[]){    
     
// String str = "hello";

// char target = 'z';

// boolean found = false;

//     if(str.length() == 0){
// System.out.println("no character to find");
//     }

// for(int i = 0; i < str.length(); i++){   //string function is important
//     if(target == str.charAt(i)){
//         found = true;
//         System.out.println(target + " is there at index no: " + i);
//         break;
//  }
// }

// if(!found){
//     System.out.println(target + " is not found");
// }

//     }
//    }

//---------------------------

//Questions based on linear search


//1.
//in the range of index [1,4] which means searching only in the 1 to 4 so start loop with the
// 1st  index like i = 1 instead of i = 0 and in the loop condition ending range like i<=4

// public class first{
//     public static void main(String args[]){    
//       int[] arr = {2,5,6,8,9,4,1};

// Scanner input  =  new Scanner(System.in);

// System.out.println("Enter a no to find: ");

// int no = input.nextInt();
// int start = 1;    // starting range
// int end = 4;      // ending range
// boolean found = false;
// for(int i = start; i < end; i++){
//     if(arr[i] == no){
//         found = true;
//         System.out.println(no + " is found in index no "+ i);
//         break;
//  }
// }

// if(!found){
//     System.out.println(no + " is not found");
// }

//     }
//    }


//2.
//Find the minimum value in the array
// it will iterate whole array and it will check like first number then it will compare next whether it smaller or not and that is like it will loop through the whole array

// public class first{
//     public static void main(String args[]){    
//       int[] arr = {2,5,6,8,9,10,-7,38};
      
//      int minimumVal = arr[0];

//       for(int i=0;i<arr.length;i++){
//         if(arr[i] < minimumVal){
//             minimumVal = arr[i];
//         }
//       }
// System.out.println("Minimum Value is: " + minimumVal);

//     }
//    }

//3.
//maximum value in the array
// just change the condtion of the if arr[i] > maximumval

// public class first{
//     public static void main(String args[]){    
//       int[] arr = {2,5,6,8,9,10,-7,38};
      
//      int maximumVal = arr[0];

//       for(int i=0;i<arr.length;i++){
//         if(arr[i] > maximumVal){
//             maximumVal = arr[i];
//         }
//       }
// System.out.println("Maximum Value is: " + maximumVal);

//     }
//    }


//4.Searching in 2D array (pending...)
//


//5.
//print how many even digit nos in the array
// public class first{
//     public static void main(String args[]){
       
//       //  int no = 2987;
//       int[] arr = {22,456,34,555,3472,3867};
//         int evenCount = 0;

//     for(int i=0;i<arr.length;i++){
//          int count = 0;
//      //   int temp = arr[i];
//              while(arr[i] > 0){
//                 arr[i] = arr[i]/10;
//                 count++;
//             }
//               System.out.println("digits count: " + count);

//       //  System.out.println("count: " + count);
//         if(count % 2 == 0){
//             evenCount++;
//         }
//     }
//       System.out.println("Even digits count: " + evenCount);
//     }
// }

//below same program as above but not modifying original array
// public class first {
//     public static void main(String args[]) {
//      int[] arr = {22, 456, 34, 555, 347, 3867};
//         int evenCount = 0;

//         for (int i = 0; i < arr.length; i++) {
//             int count = 0;
//             int temp = arr[i];  // Don't modify original array

//             while (temp > 0) {
//                 temp = temp / 10;
//                 count++;
//             }

//             System.out.println("Digits count of " + arr[i] + ": " + count);

//             if (count % 2 == 0) {
//                 evenCount++;
//             }
//         }

//         System.out.println("Total numbers with even digit count: " + evenCount);

//     }
// }


//Binary search 
//first need to order ascendingly the splitting half


public class first {
    public static void main(String args[]) {
     int[] arr = {22, 456, 34, 555, 347, 3867};
        int max = arr[0];

        for(int i=0;i<arr.length;i++){
            int element = arr[i];
            if(element > max){
                max = element;
            }
        }

        System.out.println("Biggest no: " + max);

    }
}
