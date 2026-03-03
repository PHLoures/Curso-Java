package introducaoMaratonaJava;

public class Aula02TiposPrimitivos {
    public static void main(String[]args){
        //int, double, float, char, byte, short, long, boolean
        int age = 10;
        long bigNumber = 100000;
        double wageDouble = 2000.0;                                                        //wage = salario
        float wageFloat = 2500.0F;   //f no final e obrigatorio
        byte ageByte = 10;
        short ageShort = 10;
        boolean verdadeiro = true;
        boolean falso = false;
        char character = 'M';              //tabela ascii                                 //character = caractere

        String name = "Pedro";             //String e uma classe, nao tipo primitivo



        System.out.println("A idade e: " + age + " anos");
        System.out.println(falso);
        System.out.println(character);
        System.out.println("Meu nome e " + name);
    }
}