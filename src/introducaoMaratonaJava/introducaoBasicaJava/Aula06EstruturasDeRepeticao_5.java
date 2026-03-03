package introducaoMaratonaJava;

public class Aula06EstruturasDeRepeticao_5 {
   public static void main(String[] args) {

       //Dado um valor de um carro, descubra em quantas vezes, ele pode ser parcelado
       //Condicao: valorParcela tem que ser >= 1000
       //continue

       double valorCarro = 30000;

       for (int parcela = (int) valorCarro; parcela >= 1; parcela--) {
           double valorParcela = valorCarro / parcela;
           if (valorParcela < 1000) {
               continue;
           }
           System.out.println("Parcela: " + parcela + " R$: " + valorParcela);


       }

    }
}
