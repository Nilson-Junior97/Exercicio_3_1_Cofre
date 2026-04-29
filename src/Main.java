import br.com.jr.cofre.Cofre;

public class Main {
    public static void main(String[] args) {

        Cofre cof = new Cofre();
        cof.setSenhaDigitada(123458);
        cof.validarAcesso(cof.senhaDigitada);
    }
}