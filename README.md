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

Existem duas maneiras de executar este projeto: via terminal ou diretamente por uma IDE.

### Método 1: Via Terminal (Linha de Comando)

Este método requer que você tenha o **Java Development Kit (JDK)** instalado e configurado nas variáveis de ambiente do seu sistema.

1.  **Clone o repositório** e entre na pasta do projeto:
    ```bash
    git clone https://github.com/brunorsnts/sistema-metas-vendas.git
    cd sistema-metas-vendas
    ```

2.  **Crie a Estrutura do Banco de Dados:**
    Antes de executar o programa, o banco de dados precisa ser inicializado. O H2 criará o arquivo do banco na primeira conexão, mas as tabelas precisam ser criadas.
    - Use um cliente de banco de dados de sua preferência (DBeaver, SQuirreL SQL, etc.).
    - Crie uma nova conexão H2 Embedded apontando para um arquivo na raiz do projeto. A URL de conexão, conforme `db.properties`, é: `jdbc:h2:./metas_vendas_db`
    - Copie o conteúdo do arquivo `schema.sql` e execute-o neste cliente. Isso criará todas as tabelas necessárias.

3.  **Compile o código-fonte:**
    Este comando compila todos os arquivos `.java`, utilizando o driver H2 da pasta `lib`, e coloca os arquivos `.class` em uma nova pasta `bin`.

    *No Linux/macOS:*
    ```bash
    javac -cp lib/h2-2.3.232.jar -d bin $(find src -name "*.java")
    ```
    *No Windows (CMD):*
    ```bash
    javac -cp "lib\h2-2.3.232.jar" -d bin src\application\Program.java src\db\*.java src\model\entities\*.java
    ```

4.  **Execute o programa:**
    Este comando roda a aplicação, garantindo que o Java encontre suas classes (na pasta `bin`) e a biblioteca do H2 (na pasta `lib`).

    *No Linux/macOS:*
    ```bash
    java -cp bin:lib/h2-2.3.232.jar application.Program
    ```
    *No Windows (CMD):*
    ```bash
    java -cp "bin;lib\h2-2.3.232.jar" application.Program
    ```
5.  **Siga as instruções no menu interativo** para usar o sistema.

---
### Método 2: Via uma IDE Java (Eclipse, IntelliJ, VS Code, etc.)

1.  **Clone o repositório**.
2.  **Abra ou importe o projeto na sua IDE de preferência**.
3.  **Crie a Estrutura do Banco de Dados:** Assim como no método via terminal, você precisará executar o script `schema.sql` em um cliente de banco de dados (como o DBeaver ou a própria ferramenta da IDE, se disponível) para criar as tabelas antes de rodar a aplicação pela primeira vez.
4.  **Execute a classe principal**:
    - Encontre o arquivo `Program.java` (em `src/application/Program.java`).
    - Clique com o botão direito sobre ele e escolha a opção para executar o método `main` (algo como "Run As > Java Application" ou "Run 'Program.main()'").

##  Licença

Este projeto está sob a licença MIT. Veja o arquivo [LICENSE](LICENSE) para mais detalhes.

## 👨‍💻 Autor

**Bruno Rodrigues**

- **GitHub:** [@brunorsnts](https://github.com/brunorsnts)