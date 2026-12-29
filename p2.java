import java.util.Scanner;
public  class p2{
    public static void main(String []args){
        Scanner input=new Scanner(System.in);
        int day,mounth,num;
        System.out.println("enter num :");
        num=input.nextInt();
        if(num<=31){

            if (num%31==0) {

                System.out.println("day "+" 31"+"of mounth 1");
                
            }
            else
                System.out.println("day "+num+"of mounth 1");
        }
        if (num>31&&num<187) {

              if (num%31==0) {
                  mounth=num/31;
                  System.out.println("day "+"31"+"mounth"+mounth);
              } 
           else{
                 day=num%31;
                 mounth=(num/31)+1;
                 System.out.println("day  "+day+"of mounth "+mounth);
           }  
        }
        if (num>187&&num<335) {

         if (num%30==0) {
                mounth=num/30;
                System.out.println("day "+"30"+"of mounth"+mounth);
            }
            else{
                day=num%30;
                mounth=(num/30)+1;
                System.out.println("day "+day+"of mounth"+mounth);
            }

            
        }
        if(num>334&&num<=364){
            if (num==365) {
                System.out.println("day "+"30"+" of mounth 12");
             }
             if (num==364) {
                 System.out.println("day "+"29"+" of mounth 12");
                
             }
             else{
                day=num%30;
                mounth=12;
                System.out.println("day"+day+"of mounth"+mounth);
             }

        }

    }//end of main
}//end of class 