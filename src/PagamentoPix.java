public class PagamentoPix extends Pagamento{
    private String chavePix;
    private int codigoDigitado;
    private int codigoGerado;

    public PagamentoPix(double saldo, String chavePix, int codigoDigitado, int codigoGerado){
        super(saldo);
        this.chavePix = chavePix;
        this.codigoDigitado = codigoDigitado;
        this.codigoGerado = codigoGerado;
    }

    @Override
    protected boolean validarDados() {
        return chavePix != null && !chavePix.isEmpty();
    }

    @Override
    protected boolean autenticar() {
        return codigoDigitado == codigoGerado;
    }

}
