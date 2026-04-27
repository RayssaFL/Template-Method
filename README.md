# 💳 Template Method — Pagamentos

Este projeto demonstra o padrão **Template Method**, que define a estrutura de um algoritmo e permite que subclasses implementem etapas específicas.

A classe `Pagamento` controla o fluxo de processamento (`validar → autenticar → debitar → gerar comprovante`). As subclasses `PagamentoCartao` e `PagamentoPix` implementam as etapas variáveis, mantendo a estrutura fixa.

**Vantagens:** reutilização de código e aplicação do OCP.
**Atenção:** pode aumentar o acoplamento e impactar o LSP.
