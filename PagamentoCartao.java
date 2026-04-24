public class PagamentoCartao extends Pagamento {
    private String numeroCartao;
    private String senha;

    public PagamentoCartao(double saldo, String numeroCartao, String senha) {
        super(saldo);
        this.numeroCartao = numeroCartao;
        this.senha = senha;
    }

    @Override
    protected boolean validarDados() {
        return numeroCartao != null && numeroCartao.length() == 16;
    }

    @Override
    protected boolean autenticar() {
        return "1234".equals(senha) && "1234567891234567".equals(numeroCartao);
    }
}
