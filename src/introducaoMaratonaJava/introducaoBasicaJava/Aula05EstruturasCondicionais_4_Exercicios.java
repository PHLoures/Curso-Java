package introducaoMaratonaJava;

public class Aula05EstruturasCondicionais_4_Exercicios {
    public static void main(String[] args) {
        //Se wage for de 0 ate 34,712 = 9,70%
        //Se wage for de 34,713 ate 68,507 = 37,35%
        //Se wage for maior que 68,508 = 49,50%
        //Valor a pagar = valor total * (porcentagem / 100)

        double wageAnual = 45000;
        if(wageAnual <= 34712){
            double porcentagem = 9.70;
            double valorAPagar = wageAnual * (porcentagem / 100);
            System.out.println("Voce deve pagar: " + valorAPagar);
        }else if(wageAnual >= 34713 && wageAnual <= 68507){
            double porcentagem = 37.35;
            double valorAPagar = wageAnual * (porcentagem / 100);
            System.out.println("Voce tem que pagar: "+ valorAPagar);
        }else{
            double porcentagem = 49.50;
            double valorAPagar = wageAnual * (porcentagem / 100);
            System.out.println("Valor a pagar: "+ valorAPagar);
        }











    }
}
