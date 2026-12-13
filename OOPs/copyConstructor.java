 class Copy{
    int age;
   String name;
   Copy() {
    }
  void Setvalue(int age, String name){
    this.age = age;
    this.name = name;
    
   }
   Copy( Copy c1){
      this.age = c1.age;
      this.name = c1.name;
   }

}
public class copyConstructor {

    public static void main(String[] args) {
       Copy c1 = new Copy();
       c1.Setvalue(23, "Utkarsh");
       Copy c2 = new Copy(c1);
       System.out.println(c2.name);
       
       System.out.println(Copy.age);
       
    }
}
