package introducaoMaratonaJava;

public class Aula04Operadores {
    public static void main (String[]args){
        //Operadores atitimeticos: + - / *
        // sempe usar double para numero decimal
        int number1 = 10;
        int number2 = 20;
        int result = number1 / number2;
        System.out.println(number2+number1 + "Valor" + number2+number1);
        System.out.println(result) ;

        //% = resto
        int rest = 20 % 2;                                             //rest = resto
        System.out.println(rest);


        //Operadores Relacionais: < > <= >= == !=
        boolean isDezMaiorQueVinte = 10 > 20;
        boolean isDezMenorQueVinte = 10 < 20;
        boolean isDezIgualVinte = 10 == 20;
        boolean isDezIgualDez = 10 == 10;
        boolean isDezDiferenteDez = 10 != 10;
        System.out.println("isDezMaiorQueVinte: "+ isDezMaiorQueVinte);
        System.out.println("isDezMenorQueVinte: "+ isDezMenorQueVinte);
        System.out.println("isDezIgualVinte: "+ isDezIgualVinte);
        System.out.println("isDezIgualDez: "+ isDezIgualDez);
        System.out.println("isDezDiferenteDez: "+ isDezDiferenteDez);

        //Operadores Logicos: &&(AND)  ||(or) !(Negacao/NOT)

        // &&
        int old = 35;
        double wage = 3500;
        boolean isDentroDaLeiMaiorQueTrinta = old > 30 && wage >= 4612;
        boolean isDentroDaLeiMenorQueTrinta = old < 30 && wage >= 3381;

        System.out.println("isDentroDaLeiMaiorQueTrinta: "+ isDentroDaLeiMaiorQueTrinta);
        System.out.println("isDentroDaLeiMenorQueTrinta: "+ isDentroDaLeiMenorQueTrinta);

        // ||
        double valorTotalContaCorrente = 300;
        double valorTotalContaPoupanca = 10000;
        double valorPlayStation = 5000;
        boolean isPlayStationCompravel = valorTotalContaCorrente > valorPlayStation || valorTotalContaPoupanca > valorPlayStation;

        System.out.println("isPlayStationCompravel: "+ isPlayStationCompravel);

        //Operadores de atribuicao: = += -= *= /= %=

        double bonus = 1800; //1800
        bonus += 1000; //2800                   //bonus = bonus + 1000;
        bonus -= 1000; //180                    //bonus = bonus - 1000;
        bonus *= 2; //3600                      //bonus = bonus * 1000;
        bonus /= 2; //1800                      //bonus = bonus / 1000;
        bonus %= 2; //0                         //bonus = bonus % 1000;
        System.out.println(bonus);

        // ++ --
        int contador = 0; //0
        contador += 1;    //1                    //contador = contador + 1;
        contador++;       //2
        contador--;       //1
        ++contador;       //2
        --contador;       //1
        System.out.println(contador);
        //Diferenca do ++ ou -- antes ou depois: ++antes → altera antes de usar, depois++ → usa antes de alterar







    }
}
