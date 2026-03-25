package banco;

import java.util.ArrayList;

public class Banco {
    private ArrayList<Conta> contas;

    public Banco() {
        contas = new ArrayList<>();
    }

    public void adicionarConta(Conta conta) {
        contas.add(conta);
        System.out.println("Conta criada com sucesso!");
    }

    public Conta buscarConta(int numeroConta) {
        for(Conta c : contas) {
            if(c.getNumeroConta() == numeroConta) {
                return c;
            }
        }
        System.out.println("Conta não encontrada.");
        return null;
    }
}