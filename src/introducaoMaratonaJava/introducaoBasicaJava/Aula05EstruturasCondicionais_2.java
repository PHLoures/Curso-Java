package introducaoMaratonaJava;

public class Aula05EstruturasCondicionais_2  {
    public static void main(String[] args){
        //old < 15 categoria infantil
        //old >= 15 && idade < 18 categoria juvenil
        //old >= 18 categoria adulto

        int age = 15 ;
        String category;


        if(age < 15){
            System.out.println("Categoria infantil");
        }else if(age >= 15 && age < 18){
            System.out.println("Categoria juvenil");
        }else{
            System.out.println("Categoria adulto");
        }












    }
}
