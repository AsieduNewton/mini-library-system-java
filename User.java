public class User {

    //private static int nextId = 1;
    private int id;
    private String name;
    private int age;

    public User(int id,String name, int age){
        if((name == null) ||(name.trim().isEmpty())) throw new IllegalArgumentException("Name Cannot be Empty");
        if(age <= 0) throw new IllegalArgumentException("Age cannot be negative");

        this.id = id;
        this.name = name.trim();
        this.age = age; 
    }

    public int getId(){
        return id;
    }

    public String getName(){
        return name;
    }

    public int getAge(){
        return age;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setName(String name){
        if((name == null) ||(name.trim().isEmpty())) throw new IllegalArgumentException("Name Cannot be Empty");
        this.name = name.trim();
    }

    public void setAge(int age) {
        if(age <= 0) throw new IllegalArgumentException("Age cannot be negative");
        this.age = age;
    }

   @Override
    public String toString() {
        return "User{id=" + id + ", name='" + name + "', age=" + age + "}";
    } 
}
