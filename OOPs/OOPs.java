
import java.util.Observable;

class Pen {
   String Name;
    int size;
    
   
    Pen() {
        Name = "Pen";
    }
    Pen(String name) {
        this.Name = name;
    }
    Pen(int size){
        this.size = size;

    }
    // void set(String Name ) {
    //     this.Name = Name;
    // }
    // String getNames() {
    //     return Name;
    // }

    // void setSize(int size) {
    //     this.size = size;
    // }
    // int getSize() {
    //     return size;
    // }


    // Pen() {
    //     Name = "Pen";
    // }
    //    default void changeColor(String newName) {
    //   this.Name = newName;
    //   }
    // Pen(Pen s1){
    //     this.Name = s1.Name;
    //     this.Tip = s1.Tip;
    //     this.size = s1.size;
    //     this.marks= s1.marks;
        
    //   }
    // }
    // void setTip(int newTip) {
    //     this.Tip = newTip;
    // }
}
public class OOPs{
  public  static void main(String [] args){
   Pen obj = new Pen();
   System.out.println(obj.Name);
   Pen obj2 = new Pen("tkarsh");
   System.out.println(obj2.Name);
    Pen obj3 = new Pen(5);
    System.out.println(obj3.size);

//    System.out.println(obj.getNames());
//    obj.setSize(13);
//    System.out.println();

//    obj.Name = "paras";
//    obj.Tip = 12;
//    obj.size = 10;
//    obj.weight = 5;
//    System.out.println(obj.Name);
//    System.out.println(obj.Tip);
//    System.out.println(obj.size);
//    System.out.println(obj.weight);
//    obj.marks[0] =100;
//    obj.marks[1] =200;
//    obj.marks[2] =300;
//    System.out.println(obj.marks[1]);
//    Pen obj2 = new Pen(obj);
//    obj2.weight = 10;
//    System.out.println(obj.weight);
//    System.out.println(obj2.weight);
//    obj2.marks[1] = 300;
//    System.out.println(obj.marks[1]);
  
   


// //    obj.changeColor("Blue");
//    obj.setTip(10);

//    System.out.println(obj.Name);
//    System.out.println(obj.Tip);
// BankAccount obj = new BankAccount();
// obj.BankAccount();
// obj.name = "utkarsh";
//  obj.setPassward(12345);

// System.out.println(obj.name);

  }
}

// class BankAccount{
//     public String name;
//     private int Passward;
//     System.out.println(Passward);
     
//          public void setPassward(int newPassward) {
//        Passward = newPassward;
       
//          }
// }