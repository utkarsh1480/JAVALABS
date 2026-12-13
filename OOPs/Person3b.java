package DEQUE;
public class Person3b { private String name; private String country; private int age;

    public String getName(){ return name;
    }
    public void setName(String MyName){ name = MyName;
    }
    
    
    public int getAge(){ return age;
    }
    public void setAge(int MyAge){ age = MyAge;
    }
    
    
    public String getCountry(){ return country;
    }
    public void setCountry(String MyCountry){ country = MyCountry;
    }
    public static void main(String[] args) { Person3b p = new Person3b();
    
    p.setName("Yash"); p.setAge(21); p.setCountry("India");
    
    System.out.println("Name: " + p.getName()); System.out.println("Age: " + p.getAge()); System.out.println("Country: " + p.getCountry());
    }
    }
    