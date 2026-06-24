Servico de Processamento de Pedidos (Worker SQS)

Este e um microsservico em Spring Boot que funciona como um worker. Ele escuta uma fila na AWS SQS, recebe os dados de um pedido e calcula se ele tem direito a desconto ou nao.

Justificativa da Arquitetura (Em Camadas)

Para esse projeto, escolhi a Arquitetura em Camadas.

Como o fluxo de dados aqui e uma linha reta muito simples (ouvir a mensagem, fazer a conta e gerar o log), usar modelos mais complexos como a arquitetura hexagonal seria um exagero e deixaria o codigo confuso sem necessidade no meu ver por isso escolhi novamente a arquitetura em camadas.