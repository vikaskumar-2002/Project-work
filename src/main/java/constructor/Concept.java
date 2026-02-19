package constructor;

public class Concept {
   private int num1;
   private String name;
   private String hometown;
    public Concept(int num1, String name,String hometown) {
        this.num1 = num1;
        this.name = name;
        this.hometown = hometown;
    }

    public Concept(int num1, String name) {
        this.num1 = num1;
        this.name = name;
    }

    public Concept(String name, String hometown) {
        this.name = name;
        this.hometown = hometown;
    }

}


