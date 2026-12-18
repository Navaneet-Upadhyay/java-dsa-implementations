package OOPs;

public class getterSetter {
    public static void main(String[] args) {
        Pen p = new Pen();
        p.setColour("Red");
        p.setCost(23);
        System.out.println(p.getColor());
        System.out.println(p.getCost());
    }
}

class Pen {
    private String color; // class properties
    private int cost;

    // Class Methods(Function inside a class)
    // Getters
    String getColor(){
        return this.color; //this points to current object
    }

    int getCost(){
        return this.cost;
    }
    // Setters
    void setColour(String newClo) {
        this.color = newClo; // can use this here too but most helpfull when variables have same name.
    }

    void setCost(int newCost) {
        cost = newCost;
    }
}
