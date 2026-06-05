# API Agência de Viagens ✈️

API RESTful desenvolvida em Java e Spring Boot para gerenciar destinos de viagem, pacotes e avaliações. Este projeto foi desenvolvido com foco na separação clara de responsabilidades entre Controladores e Serviços, utilizando estruturas em memória.

## 🚀 Tecnologias Utilizadas
* **Java** 25
* **Spring Boot** 4.x (Spring Web)
* **Maven** (Gerenciamento de dependências)

## ⚙️ Como Executar o Projeto
1. Clone o repositório ou baixe o código-fonte.
2. Certifique-se de ter o Java 25+ e o Maven instalados.
3. No terminal, na raiz do projeto, execute o comando:
   `./mvnw spring-boot:run`
4. A aplicação estará disponível em `http://localhost:8080`.

## 📌 Endpoints Disponíveis

| Método | Rota | Descrição |
| :--- | :--- | :--- |
| **POST** | `/destinos` | Cadastra um novo destino de viagem. |
| **GET** | `/destinos` | Retorna a lista de todos os destinos disponíveis. |
| **GET** | `/destinos/pesquisa?termo={nome}` | Pesquisa destinos por nome ou localização. |
| **GET** | `/destinos/{id}` | Retorna as informações detalhadas de um destino específico. |
| **PATCH** | `/destinos/{id}/avaliar?nota={nota}`| Recebe uma nota (1 a 10) e recalcula a média do destino. |
| **DELETE** | `/destinos/{id}` | Exclui um destino de viagem pelo seu ID. |

## 💡 Estrutura e Boas Práticas
* **Isolamento de Regras:** Todas as validações (como limite de notas entre 1 e 10) e lógicas de recálculo de médias foram isoladas na camada de `Service` e `Model`, deixando os `Controllers` exclusivamente responsáveis por receber requisições e devolver respostas HTTP adequadas (`200 OK`, `201 Created`, `204 No Content`, `404 Not Found`).


