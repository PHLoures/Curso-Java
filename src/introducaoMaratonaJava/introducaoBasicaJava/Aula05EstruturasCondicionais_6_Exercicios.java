package introducaoMaratonaJava;

public class Aula05EstruturasCondicionais_6_Exercicios {
    public static void main(String[] args) {
        //Utilizando Switch. Dado os valores de 1 a 7, imprima se e dia util ou final de semana, considerando 1 como domingo

        int day = 1;
        switch (day){
            case 1:
                System.out.println("Domingo / Dia de semana");
                break;
            case 2:
                System.out.println("Segunda / Dia util");
                break;
            case 3:
                System.out.println("Terca / Dia util");
                break;
            case 4:
                System.out.println("Quarta / Dia util");
                break;
            case 5:
                System.out.println("Quinta / Dia util");
                break;
            case 6:
                System.out.println("Sexta / Dia util");
                break;
            case 7:
                System.out.println("Sabado / Dia de semana");
                break;
            default:
                System.out.println("Opcao invalida");
                break;
        }

        //Outra forma de resolver

        int dia = 3;
        switch (dia){
            case 1:
            case 7:
                System.out.println("Dia de semana");
                break;
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
                System.out.println("Dia util");
                break;
            default:
                System.out.println("Opcao invalida");
                break;
        }

    }
}
