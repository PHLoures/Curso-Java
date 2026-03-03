package introducaoMaratonaJava;

public class Aula06EstruturasDeRepeticao_1 {
    public static void main(String[] args){
        //while, do while, for

        //while
        int count = 0;
        while(count < 10){
            System.out.println(count++);
        }

        //do while
        do{
            System.out.println("Dentro do do while");
        }while(count < 10);

        //for
        //for (inicialização; condição; atualização)
        for(int i=0; i < 10; i = i++){
            System.out.println("For"+ i);

        }












    }
}
