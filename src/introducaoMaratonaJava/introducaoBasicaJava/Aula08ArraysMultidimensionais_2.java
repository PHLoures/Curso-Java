package introducaoMaratonaJava;

public class Aula08ArraysMultidimensionais_2 {
    public static void main(String[] args) {
        int[] array1 = {1,2,3};

        int[][] arrayInt = new int[3][];
        //Primeiro [] e a posicao do array base, o segundo [] e a quantidade de posicoes que vai ter nesse array
        arrayInt[0] = new int[2];
        arrayInt[1] = array1;
        arrayInt[2] = new int[] {1,2,3,4,5,6};
        //(Varias formas de colocar valores no array)

        //int array2[][] = {{1,2}, {1,2,3}, {1,2,3,4,5,6}}; (Outra forma de declarar array)


        for(int[] arrayBase: arrayInt ){
            System.out.println("-------");
            for(int num: arrayBase){
                System.out.println(num);

            }
        }
    }
}
