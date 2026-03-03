package introducaoMaratonaJava;

public class Aula06EstruturasDeRepeticao_4_Exercicios {
   public static void main(String[] args) {

       //Dado um valor de um carro, descubra em quantas vezes, ele pode ser parcelado
       //Condicao: valorParcela tem que ser >= 1000
       //break

       double valorCarro = 30000;

       for (int parcela = 1; parcela <= valorCarro; parcela++) {
           double valorParcela = valorCarro/parcela;
           if (valorParcela < 1000){
               break;
           }
           System.out.println("Parcela: "+parcela +"R$: "+ valorParcela);




       }

    }
}
