//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Pagamento p1 = new PagamentoCartao(500, "1234567891234567", "1234");
        p1.processarPagamento(300.50);
        System.out.println("----------------");

        Pagamento p2 = new PagamentoPix(200, "123456789", 8797, 8797);
        p2.processarPagamento(100.00);
        System.out.println("----------------");
    }
}