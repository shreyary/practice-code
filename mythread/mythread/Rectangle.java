class Rectangleshape{
   int length;
   int breadth;
   public int area(){
   return length*breadth;
   }
   public int peri(){
   return 2*(length+breadth);
     }
     }
public class Rectangle {
  
    public static void main(String[] args) {
        Rectangleshape ap=new Rectangleshape();
      ap.length=2;
      ap.breadth=3;
      System.out.println(ap.area());
      System.out.println(ap.peri());
  }
}
      