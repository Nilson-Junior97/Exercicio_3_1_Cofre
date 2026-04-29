package br.com.jr.cofre;

public class Cofre {

    private int senhaNumerica = 123458;
    public int senhaDigitada;

    public int getSenhaDigitada() {
        return senhaDigitada;
    }

    public void setSenhaDigitada(int senhaDigitada) {
        this.senhaDigitada = senhaDigitada;
    }

    public boolean validarAcesso(int tentativa){
        if (senhaNumerica == tentativa) {
            System.out.println("A senha está correta, acesso concedido !!!");
            return true;

        } else {
            System.out.println("Senha invalida, acesso negado !!!");
            return false;
        }


    }
}
