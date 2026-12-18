package OOPs;

public class Basics {
    public static void main(String[] args) {
        Pen p1=new Pen();  // Constructor
        p1.setColour("Red");
        p1.setCost(13);
        System.out.println("Cost of "+p1.color+" color pen is : "+p1.cost);

        BankAccount myacc = new BankAccount();
        myacc.Name="Navaneet Upadhyay";
        // myacc.password="nvCJVjajkc"; only accesseble within class
    }
}

class BankAccount{
    public String Name;
    private String password;

    public void setPassword(String newpassword){
        password=newpassword;
    }
    String getPass(){
        return this.password;
    }
}

class Pen{
    String color; // class properties
    int cost;

    // Class Methods(Function inside a class)

    void setColour(String newClo){
        color=newClo;
    }
    void setCost(int newCost){
        cost=newCost;
    }
}

class Students{
    // Class properties
    String Name;
    int age;
    float percentage;

    // Class Methods(Function inside a class)
    void calPer(int phy ,int chem,int maths){
        percentage=((phy+chem+maths)/3)*100;
    }
}
