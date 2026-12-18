class Methods {

    String name;

    static void change(Methods u) {

        System.out.println(u.name);

        u = new Methods();
        u.name = "Rahul";

        System.out.println(u.name);
    }

    public static String count(String s,int... args){

        // name = "Hacker";

        int total = 0;

        for(int arg : args){
            total += arg;
        }

        return s;
    }

    // public static int calc(double a, double b){
    //     return Integer.parseInt(a+b);
    // }

    public static void main(String args[]){
        int b = 2;
        int a = 1;
        int c = 3;
        int d = 4, e = 5;

        // Object creation
        Methods meth1 = new Methods();
        Methods meth2 = new Methods();
        Methods meth3 = new Methods();
        meth1.name = "Nikhil";
        meth2.name = "Ajit";
        meth3.name = "Baap ka naam pradeep";
        String str = "Pradeep";

        // System.out.println(count(str,a,b,c,d,e));
        // System.out.println(calc(a,b));
        // System.out.println(meth1.name);

        Methods user = new Methods();
        user.name = "Pradeep";

        change(user);

        System.out.println(user.name);
    }

}