package introducaoMaratonaJava;

public class Aula07Arrays_2 {
    public static void main(String[] args) {
        //byte, short, int, long, float, double = 0
        //char = '\u0000' ''             \u0000 = espaco em branco
        //boolean = false
        //String = null

        String[] names = new String[4];
        names[0] = "Pedro";
        names[1] = "Matheus";
        names[2] = "Kaio";
        names[3] = "Cassio";

        for(int i = 0; i < names.length; i++){        //Se usa o variavel.length, para nao precisar ficar mudando o valor no codigo, ele ja sabe quantos que tem
            System.out.println(names[i]);

        }
    }
}
