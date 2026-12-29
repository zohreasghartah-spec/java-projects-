import java.util.Scanner;
 public class p1{
    public static void main(String []args){
        Scanner input=new Scanner(System.in);
        int num;
        System.out.print("enter num :");
        num=input.nextInt();
        int mounth;
         if(num<=31){
                System.out.println("mounth 1");
            }
    
         if(num>31&&num<187){
            
                if(num%31==0)
                    mounth=(num/31);
                else
                    mounth=(num/31)+1;
                System.out.println("mounth"+" "+mounth);
            }
        
         if(num>186 && num<=334){
                 if (num%30==0) 
                    mounth=(num/30);
                else
                    mounth=(num/30)+1;
            
                System.out.println("mounth"+" "+mounth);
            }
         if(num>334 && num>=365){
                System.out.println("mounth 12");
            }

      
    }//end of main
}//end of class