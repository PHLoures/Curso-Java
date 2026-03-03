package introducaoMaratonaJava;

public class Aula05EstruturasCondicionais_3 {
    public static void main(String[] args) {
        //Operador ternrio

        //Doar se wage > 5000
        double wage = 6000;
        String mensagemDoar = "Eu vou doar 500 reais para o Loures";
        String mensagemNaoDoar = "Nao tenho grana ainda!";
        //Estrutura operador ternario: (condicao) ? verdadeiro : falso;
        String resultado = wage > 5000 ? mensagemDoar : mensagemNaoDoar;
        // String resultado = wage > 5000 ? "Eu vou doar 500 reais para o Loures" : "Nao tenho grana ainda!"; Forma mais limpa de fazer

        System.out.println(resultado);














    }
}
