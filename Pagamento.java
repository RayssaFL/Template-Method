public  abstract class Pagamento {
    protected double saldoDisponivel;

    public Pagamento(double saldoDisponivel) {
        this.saldoDisponivel = saldoDisponivel;
    }
    public final void processarPagamento(double valor) {
        if(!validarDados()){
            throw new RuntimeException("Dados invalidos");
        }
        if(!autenticar()){
            throw new RuntimeException("Falha na autenticação");
        }
        debitar(valor);
        gerarComprovante(valor);
    }

    protected abstract boolean validarDados();

    protected abstract boolean autenticar();

    protected void debitar(double valor){
        if (saldoDisponivel < valor) {
            throw new RuntimeException("Saldo insuficiente");
        }
        saldoDisponivel -= valor;
    };

    protected void gerarComprovante(double valor) {
        System.out.println("Pagamento de R$" + valor + " realizado com sucesso!");
    }

}
