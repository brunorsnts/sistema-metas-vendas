# Sistema de Controle de Metas de Vendas

![Java](https://img.shields.io/badge/Java-17+-blue?style=for-the-badge&logo=java)
![Database](https://img.shields.io/badge/Database-H2-orange?style=for-the-badge&logo=h2)
![License](https://img.shields.io/badge/License-MIT-green.svg?style=for-the-badge)

## 📄 Descrição

Este projeto é uma aplicação de console em Java que simula um sistema de controle de metas de vendas. O objetivo é demonstrar a aplicação de conceitos fundamentais de desenvolvimento de software, incluindo a interação com um banco de dados relacional via JDBC, a separação de responsabilidades e a manipulação de dados em um ambiente Java puro.

O sistema permite o cadastro de vendedores, o registro de metas e vendas mensais, e a geração de relatórios de desempenho, oferecendo uma solução completa para o problema proposto.

## ✨ Funcionalidades Principais

- **Gerenciamento de Vendedores:**
    - ➕ Adicionar novos vendedores.
    - 🔄 Atualizar informações de vendedores existentes.
    - ❌ Excluir vendedores (com validação de integridade referencial).
- **Registro de Atividades:**
    - 💰 Registrar vendas individuais para cada vendedor.
    - 🎯 Definir metas de vendas mensais.
- **Relatórios:**
    - 📊 Gerar um relatório de desempenho detalhado para um vendedor em um determinado mês/ano, comparando o total vendido com a meta estabelecida.

## 🛠️ Tecnologias Utilizadas

- **Linguagem:** Java 17+
- **Banco de Dados:** H2 Database (em modo arquivo)
- **Conectividade:** JDBC (Java Database Connectivity)
- **Controle de Versão:** Git & GitHub
- **IDE:** IntelliJ IDEA Community Edition

## 🚀 Como Executar o Projeto

Este projeto foi desenvolvido para ser compilado e executado diretamente pelo terminal, necessitando apenas do JDK.

### Pré-requisitos

- **Java Development Kit (JDK)** - Versão 17 ou superior.
- **Git** para clonar o repositório.

### Passos para Execução

1.  **Clone o repositório:**
    ```bash
    git clone https://github.com/brunorsnts/sistema-metas-vendas.git
    cd sistema-metas-vendas
    ```

2.  **Compile o código-fonte:**
    Este comando compila todos os arquivos `.java` da pasta `src`, utilizando o driver H2 que está na pasta `lib`, e coloca os arquivos compilados (`.class`) em uma nova pasta chamada `bin`.

    *No Linux/macOS:*
    ```bash
    javac -cp lib/h2-2.3.232.jar -d bin $(find src -name "*.java")
    ```
    *No Windows (CMD):*
    ```bash
    javac -cp "lib\h2-2.3.232.jar" -d bin src\application\Program.java src\db\*.java src\model\entities\*.java
    ```

3.  **Execute o programa:**
    Este comando roda a aplicação, garantindo que o Java consiga encontrar tanto as suas classes compiladas (na pasta `bin`) quanto a biblioteca do H2 (na pasta `lib`).

    *No Linux/macOS:*
    ```bash
    java -cp bin:lib/h2-2.3.232.jar application.Program
    ```
    *No Windows (CMD):*
    ```bash
    java -cp "bin;lib\h2-2.3.232.jar" application.Program
    ```

4.  **Siga as instruções no menu interativo** para usar o sistema.

##  licença

Este projeto está sob a licença MIT. Veja o arquivo [LICENSE](LICENSE) para mais detalhes.

## 👨‍💻 Autor

Feito por **Bruno Santos**

- **GitHub:** https://github.com/brunorsnts
- **LinkedIn:** www.linkedin.com/in/bruno-rodrigues-517368206