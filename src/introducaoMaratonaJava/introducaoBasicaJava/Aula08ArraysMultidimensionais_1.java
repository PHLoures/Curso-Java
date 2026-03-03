package introducaoMaratonaJava;

public class Aula08ArraysMultidimensionais_1 {
    public static void main(String[] args) {
        //Arrays Multidimensionais sao basicamente arrays dentro de um array
        //1,2,3,4,5 Meses
        //31,28,31,30,31 Dias

         int[][] days = new int[3][3];
         //array 0
         days[0][0] = 31;
         days[0][1] = 28;
         days[0][2] = 31;

         //array 1
        days[1][0] = 31;
        days[1][1] = 28;
        days[1][2] = 31;

        //array 2
        days[2][0] = 31;
        days[2][1] = 28;
        days[2][2] = 31;

        for(int i = 0; i < days.length; i++ ){
            for(int j = 0; j < days[i].length; j++){
                System.out.println(days[i][j]);

            }
        }
        System.out.println("-----------------------------------");

        for(int[]arrayBase:days){
            for(int num: arrayBase){
                System.out.println(num);

            }

        }



    }
}
