import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String rev;
        System.out.println("Enter a String to revers it ");
        rev=sc.nextLine();
        for(int i=rev.length()-1;i>-1;i--){
            System.out.print(""+rev.charAt(i));
            System.out.println();
        }

       // Q2
        String vow;

        System.out.println("Enter your Word");
        vow=sc.nextLine();
        int vowels=0;
        for(int i=0;i<vow.length();i++){
          if(vow.charAt(i)=='a'){
              vowels++;
          } else if (vow.charAt(i)=='e') {
              vowels++;
          } else if (vow.charAt(i)=='i') {
              vowels++;

          }else if(vow.charAt(i)=='o'){
              vowels++;
          }else if(vow.charAt(i)=='u')
          {
              vowels++;
          }
        }
        System.out.println("The number of vowels:"+vowels);

        //Q3
        String palin,prr;
        System.out.println("Enter your word to check if it's palindrome:");
        palin=sc.nextLine();

        for(int i=palin.length()-1;i>-1;--i){
          for(int j=0;j<palin.length();j++){
              if(palin.charAt(i)==palin.charAt(j)){

              }
          }

        }

//Q4
        int size,number,sum=0;
        System.out.println("Enter the size of the array");
        size= sc.nextInt();
        int[] arr=new int[size];
        for(int i=0;i<size;i++){
            number=sc.nextInt();
            arr[i]=number;
            sum=sum+arr[i];

        }
        System.out.println("the sum of them is: "+sum);
        System.out.println("Average: "+sum/size);

        //Q5
        int[]arr2={15,8,23,4,19,7};
        int largest=0,smallest=0;

        for(int i=0 ; i< arr2.length;i++){
            if(largest<arr2[i])
            {
                largest=arr2[i];
                smallest=largest;
            }else if(smallest>arr2[i]){
                smallest=arr2[i];
            }
        }
        System.out.println("the largest number of the given array is: "+largest);
        System.out.println("the smallest number in the given array is: "+smallest);


        //Q6

        int[]arr3={12, 7, 4, 9, 8, 15, 20};
        int even=0, odd=0;
        for(int i=0;i<arr3.length;i++){
            if(arr3[i]%2==0){
                even++;
            }else {
                odd++;
            }
        }
        System.out.println("Even numbers: "+even);
        System.out.println("Odd numbers: "+odd);

//Q7
        int[] find={ 10 ,25 ,7 ,30 ,25 ,18};
        int user;
        System.out.println("Enter your number to check if it is in the array");
        user=sc.nextInt();
        for(int i=0;i<find.length;i++){

            if(find[i]==user){
                System.out.println("number found at: "+i);
                break;
            }

        }


        //Q8
        int[] find1={5 ,2 ,5 ,8 ,5 ,9 ,2};
        int user1,count=0;
        System.out.println("number");
        user1=sc.nextInt();
        for(int i=0;i<find.length;i++){

            if(find1[i]==user1){
              count++;
            }

        }
        System.out.println(user1+" appears "+count+" times ");

        //Q9
        int[]ar={10 ,20 ,35 ,40 ,50};
        for(int i=ar.length-1;i>-1;i--){
            System.out.print(ar[i]+" ");
        }
        System.out.println();

        //Q10
        int[]ar1={10 ,25 ,8 ,25 ,17 ,30};
        int first=0,second=0;
        for(int i =0 ; i<ar1.length;i++){
            if(first<ar1[i]){
                second=first;
                first=ar1[i];

            }

        }
        System.out.println();
       // System.out.println(first);
        System.out.println("the second Largest number in the given array is: "+second);

//Q11

        int [] dub={4 ,2 ,7 ,2 ,4 ,9 ,7 ,1};
        ArrayList<Integer>dub1=new ArrayList<>();
        for(int i=0;i<dub.length;i++){
            for(int j=0;j<dub.length;j++){
                dub1.add(dub[i]);
                if(dub[j]==dub[i]){
                  i++;
                }

            }
        }
        for (int i=0;i<dub.length;i++){
            System.out.print(dub1.get(i));
        }












//Q12

        int[] ze={0 ,5 ,0 ,3 ,8 ,0 ,2};
        ArrayList<Integer> ze1=new ArrayList<>();

        for(int i=0 ; i<ze.length;i++){
            if(ze[i]==0){
               i++;
                ze1.add(0);
            }
            System.out.print(ze[i]);
        }
        for(int i=0;i<ze1.size();i++){
            System.out.print(ze1.get(i));
        }







    }
}