package introducaoMaratonaJava;

public class Aula07Arrays_3 {
    public static void main(String[] args) {
        //foreach

          int[] numbers = new int[3];
          int[] numbers02 = {1,2,3,4,5};
          int[] numbers03 = new int[] {5,4,3,2,1};

          for(int i=0; i < numbers02.length; i++){
              System.out.println(numbers02[i] );
          }

          //foreach
          for(int num:numbers03){
              System.out.println(num);    //foreach percorre tudo, diretao, sem nenhuma regrinha igual no for normal que voce pode manipular
          }

          //mesma coisa doq esta acontecendo ali em cima (apenas para voce ver oq esta rolando no foreach)
        /*
        int num = numbers03[0];
        System.out.println(num);

        num = numbers03[1];
        System.out.println(num);

        num = numbers03[2];
        System.out.println(num);
         */



















    }
}
