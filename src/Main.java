//Simplificação sintatica com lambda

public class Main {
    public static void main(String[] args) {
        MyInterface my = getMyInterface();
        MyInterface myLambda =getMyInterfaceLambida();

        my.metodo1("teste");
        myLambda.metodo1("teste");
    }

    // forma de instanciar antiga
    // instanciei uma interface já criando e implementando um método
    private static MyInterface getMyInterface() {
        MyInterface my = new MyInterface() {
            public void metodo1 (String msg) {
                System.out.println("Executando método da instancia Anonima "+ msg);
            }
        };
        return my;
    }

    //o compilador já sabe que a interface só tem esse método
    //= new MyInterface()  é explicito p/ o compilador
    //public void metodo1 () {} é explicito p/ o compilador
    private static MyInterface getMyInterfaceLambida() {
        return (String msg) -> {
            System.out.println("Executando método com lambda " + msg );
        };
    }

}