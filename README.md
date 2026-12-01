# CRUD de Usuários com JDBC — Módulo 38

Exercício EBAC de inserção, consulta, atualização e exclusão
de usuários usando Java, JDBC puro e MySQL.

## Tecnologias

- Java 25
- Maven
- MySQL
- MySQL Connector/J 26.10.0

Não utiliza JPA, Hibernate ou outro ORM.

## Estrutura

- ConexaoBanco.java: abre a conexão com o MySQL.
- UsuarioDAO.java: implementa as quatro operações CRUD.
- Aplicacao.java: demonstra as operações no console.
- 01_estrutura.sql: cria o banco e a tabela usuarios.

As classes estão no pacote br.com.ebac.jdbc,
dentro de src/main/java.

## Preparação do banco

Execute o arquivo 01_estrutura.sql no MySQL.

O script cria o banco ebac_modulo38 e a tabela usuarios,
com os campos id, nome e email.

Execute a criação apenas se o banco ainda não existir.

## Configuração da conexão

A URL está definida em ConexaoBanco.java:

```text
jdbc:mysql://localhost:3307/ebac_modulo38
```

Caso seu MySQL utilize outra porta, ajuste a URL.

Configure as seguintes variáveis de ambiente na configuração
de execução da classe Aplicacao:

- DB_USUARIO: usuário do MySQL com permissão para as operações CRUD.
- DB_SENHA: senha desse usuário.

As credenciais não devem ser incluídas no código nem no repositório.

## Execução no IntelliJ IDEA

1. Abra o projeto pelo pom.xml.
2. Configure o JDK 25.
3. Aguarde a sincronização das dependências do Maven.
4. Prepare o banco executando 01_estrutura.sql.
5. Configure DB_USUARIO e DB_SENHA.
6. Execute br.com.ebac.jdbc.Aplicacao.

## Operações demonstradas

1. Inserção de Ana Souza e Bruno Lima.
2. Consulta de todos os usuários.
3. Atualização do email de Ana Souza, buscando pelo nome.
4. Consulta após a atualização.
5. Exclusão de Bruno Lima pelo nome.
6. Consulta final.

Com a tabela inicialmente vazia, a consulta final apresenta
somente Ana Souza, com o email ana.souza@example.com.

Os IDs são gerados automaticamente pelo MySQL.

Cada execução realiza novas inserções. Portanto, executar
novamente pode gerar nomes repetidos. A atualização e a exclusão
afetam todos os registros cujo nome corresponda ao informado.

## Recursos JDBC

Todas as operações usam PreparedStatement.
Os valores recebidos são vinculados por parâmetros, sem
concatenação na instrução SQL.

A consulta utiliza ResultSet para percorrer e exibir
id, nome e email.

Conexões, PreparedStatements e ResultSets são fechados
com try-with-resources. As exceções SQLException são
tratadas na classe Aplicacao.