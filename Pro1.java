import java.io.*;
import java.util.*;
class Cart {
    private int proId;
    private String proTitle;
    private double proPrice;
    Cart(int id ,String title,double price){
       this.proId=id;
       this.proTitle=title;
       this.proPrice=price;
    }
    public String toString(){
       return '\n'+"ProductId:- "+ proId+'\n'+"ProductTitle:- "+proTitle+'\n'+"ProductPrice:- "+proPrice+'\n'+"-----------------------------------"+'\n';
    }
    public boolean equals(Object e){ 
       if(e instanceof Cart){
        return this.proId==((Cart)e).proId;
       }
      return false;
    }
    public int getId(){
     return proId;
    }
    public String getTitle(){
     return proTitle;
    }
    public double getPrice(){
     return proPrice;
    }

    public void setId(int id){
       this.proId=id;  
     }  

} 
class Sample {
  
     public static int safeInt(Scanner sc){
     
   while(true){
       try{
         return sc.nextInt();
         }
         catch(InputMismatchException e){
            System.out.println("Please Enter Valid Integer Number "); 
            sc.nextLine();
          }
        }

     }


public static double safeDouble(Scanner sc){
    
   while(true){
       try{
         double a= sc.nextDouble();
           if(a<0){
              System.out.println("Price can't be negative ");
              System.out.println("Please enter again ");
              continue;
           }
           else
           return a;
         }
         catch(InputMismatchException e){
            System.out.println("Please Enter Valid  Number "); 
            sc.nextLine();
          }
        }

     }


   public static void main(String[] args){
    Scanner sc=new Scanner(System.in);
    List<Cart> cList=new ArrayList<Cart>();
    List<Integer> listOfId=new ArrayList<Integer>();
    int ch=0;
      while(true){
         System.out.println("1. Add New Product :");
         System.out.println("2. Remove The Product :"); 
         System.out.println("3. Clear The Cart :");
         System.out.println("4. Search The Product :");
         System.out.println("5. Total Bill Of Cart :");
         System.out.println("6. Total Size Of Cart :");
         System.out.println("7. Total List of id's :");
         System.out.println("8. See the cart :");
         System.out.println("9. Exit ");
         System.out.println("Choose an option(1-9): ");
         System.out.println("--------------------------------");

      

         System.out.println();
         try{
         ch=sc.nextInt();
         
         }
         catch(InputMismatchException e){
            System.out.println("Please Enter Valid Number Between 1 To 9"); 
            sc.nextLine();
          }

         switch(ch){
            case 1:{
                    System.out.println("Enter the product ID: ");
                    System.out.println();


                    int id=safeInt(sc);

                    while(listOfId.contains(id)){
                          System.out.println("Product ID already exists! Please enter a unique ID.");
                          System.out.println("PLEASE enter the unique id of the product: ");
                          id=safeInt(sc);
                     }                        
                   
                    listOfId.add(id);
                    System.out.println("enter the title of product: ");
                    System.out.println();
                    sc.nextLine();
                    String title=sc.nextLine();

                    System.out.println("enter the price of product: ");
                    System.out.println();

                    double price=safeDouble(sc);
                

                    Cart c=new Cart(id,title,price);
                    cList.add(c);
                    break;
                   }
           case 2:{
                     System.out.println("Enter the product ID:");
                    System.out.println();

                     int id=safeInt(sc); 
                     if(listOfId.isEmpty()){
                        System.out.println("Your cart is empty");
                         break;
                      }
                     else if(!listOfId.contains(id)){  
                         System.out.println("Product not found in cart.");
                         break;
                      }
                     Cart c1=new Cart(00,"XXX",00);
                     c1.setId(id); 
                     listOfId.remove((Integer)id);
                     cList.remove(c1);
                     break;
                   }
          case 3:{
                     cList.clear();
                     listOfId.clear();
                     System.out.println("Cart cleared successfully.");
                    System.out.println();


                     break;
                   }
          case 4:{
                     System.out.println("Enter the product ID:");
                    System.out.println();

                     int id=safeInt(sc); 
                      if(listOfId.isEmpty()){
                         System.out.println("Your cart is empty");
                      }

                     else if(listOfId.contains(id)){
                          for(Cart c:cList){
                               if(c.getId()==id){
                               System.out.println("your product is present :- ");
                               System.out.println(c);
                               }
                           }
                      }
                      else
                      System.out.println("Product not found in cart.");
                      break;
                   }
         case 5:{
                 double sum=0;
                 for(int i=0;i<cList.size();i++){
                    sum=sum+(cList.get(i).getPrice());
                 }
                System.out.println("the total bill is : "+sum);
                    System.out.println();

                break;
                }
         case 6:{
                     System.out.println("The current size of your cart is : "+cList.size());
                    System.out.println();

                     break;
                   }
        case 7:{ 
                       System.out.println("List of product id "+ listOfId);
                        break;
               }
        case 8:{
                  for(Cart c:cList)
                     System.out.println(c);
                  break;
               }
       case 9:{ 
                System.out.println("--------------------------------");
                System.out.println("Thanks for choosing us");
                System.out.println("THANK YOU");
                System.out.println("--------------------------------");
                System.exit(0);
              }
         default:{
                System.out.println("invalid choice .Please try again.");
                    System.out.println();

                }
            }
      }
   }
}
