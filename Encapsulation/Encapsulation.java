class Parent_encapsule {
    private int a = 5;

    Parent_encapsule(int a){
        a = 10;
    }

    public int getValue(){
        return a;
    }
}

class Encapsulation extends Parent_encapsule {
    super(){
        System.out.println("encapsulation called");
    }

    public Encapsulation() {
        System.out.println("Constructor called");
    }

    private Encapsulation(String s) {
        System.out.println("2nd Constructor called");
    }
    
    public static void main(String[] args){

        System.out.println("Encapsultaion in java");

        Encapsulation obj = new Encapsulation("Pradeep");
        Parent_encapsule parent = new Encapsulation();
        // Encapsulation p1 = new Parent_encapsule();

        System.out.println(obj);
        System.out.println(parent.getValue());
    }
}