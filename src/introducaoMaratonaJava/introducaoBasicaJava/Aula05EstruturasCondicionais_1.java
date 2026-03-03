package introducaoMaratonaJava;

public class Aula05EstruturasCondicionais_1 {
    public static void main(String[]args){

        int age = 15;
        boolean isAutorizadoComprarBebida = age >= 18; //Voce pode criar essa variavel, ou colocar a condicao diretamente no if, no caso if(idade >= 18){
        if(isAutorizadoComprarBebida){
            System.out.println("Pode comprar bebida alcolica");
        }else{
            System.out.println("Nao pode comprar bebida alcolica");
        }

        // !
        if(!isAutorizadoComprarBebida){
            System.out.println("Nao pode comprar bebida alcolica");
        }

        // &&
        // V && V = V
        // V && F = F
        // F && V = F
        // F && F = F

        // ||
        // V || V = V
        // V || F = V
        // F || V = V
        // F || F = F














    }
}
