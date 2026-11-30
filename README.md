# 📦 Armazem_Project

Projeto em Java que simula o gerenciamento de um armazém pelo terminal.

## 👥 Autores

- Pedro Augusto Leão Queiroz
- Rodrigo Ryoji Oliveira Monma

## ⚙️ Funcionalidades

### Comuns
- Informar a data atual ao iniciar o sistema e alterá-la pelo menu inicial
- Cadastro de usuário com perfil de **Cliente** ou **Gerente**
- Login com e-mail e senha

### 🧑‍💼 Gerente
- Cadastro e edição do seu armazém: nome, endereço (rua, número e cidade) e capacidade máxima em kg
- Cadastro de produtos com nome, descrição, preço, peso, quantidade, estoque mínimo e tempo de separação
- Dados específicos por tipo de produto:
  - **Alimento:** validade, temperatura, categoria e se é orgânico
  - **Bebida:** validade, temperatura, volume e se é alcoólica
  - **Eletrônico:** voltagem e garantia
- Listagem de produtos com alertas de **estoque baixo** e **produto vencido**
- Edição, remoção e reabastecimento de produtos (perecíveis pedem a validade do novo lote)

### 🛒 Cliente
- Visualização dos armazéns cadastrados
- Escolha de um armazém e consulta dos produtos disponíveis
- Montagem do pedido com um ou mais produtos
- Cálculo do valor total e do tempo estimado de espera
- Finalização do pedido, com baixa automática no estoque, ou cancelamento

## 📋 Regras de negócio

- O código do produto é gerado automaticamente
- O estoque não pode ultrapassar a capacidade do armazém
- Produtos vencidos ou sem estoque não são exibidos ao cliente
- Taxa de manuseio por unidade: Alimento 2%, Bebida 3% e Eletrônico 5% do preço
- Bebidas e eletrônicos pagam R$ 4,00 por unidade de embalagem especial
- Os dados informados são validados antes de serem aceitos

## ▶️ Como executar

**Requisitos:** JDK e VS Code com a extensão *Extension Pack for Java*.

1. Baixe ou clone o repositório
2. No VS Code, abra a pasta que contém `src` e `.vscode`
3. Abra o arquivo `src/App.java`
4. Clique em **Run** ou pressione **F5**
5. Digite as opções no terminal

Também é possível executar pelo terminal:

```bash
javac -d bin src/*.java
java -cp bin App
```

## ⚠️ Limitações

- Os dados não são salvos: ao fechar o programa, os cadastros são perdidos
- O sistema funciona apenas pelo terminal, sem interface gráfica

## 😢 Observação dos autores

Nós sabemos que o projeto original exigia o uso do JavaFX, mas não pudemos implementar devido à limitações técnicas dos nossos computadores pessoais.
Esperamos que com esse projeto, mesmo sem o JavaFX, poderemos demonstrar conhecimento quanto ao estudo de programação em java.
