import java.util.Random;
import java.util.Scanner;
class numberguessing{
   int randomnum;
   int usernum;
   int noOfguess=0;
   
   Scanner sc=new Scanner(System.in);
   public numberguessing(){
      Random rand= new Random();
      randomnum= rand.nextInt(100)+1;
      }
      
    public void takeUserInput(){
       
       System.out.println("Enter your guess: ");
       usernum=sc.nextInt();
        noOfguess+=1; 
        } 
         
    public boolean isCorrectNum(){
       if(usernum==randomnum) {
        System.out.println("Your guess is correct!!");
        return true;}
       else if(usernum < randomnum) {
       System.out.println("numberr is lower");
       return false; }
       else {
       System.out.println("number is highhh");
       return false;
       } 
       }
      
     public int getnoOfguess(){
       return noOfguess; 
       }
       
     public void setnoOfguess(int noOfguess){
      //stem.out.println("enter your guess:");
      this.noOfguess=noOfguess;
      } 
      }
      
    public class Numberguess {
  public static void main(String[] args) {
      numberguessing g= new numberguessing();
       boolean b=false;
       while(!b){
       g.takeUserInput();
       b=g.isCorrectNum();
       }
     System.out.println("total number of guess: "+g.getnoOfguess());
     }
     }
      