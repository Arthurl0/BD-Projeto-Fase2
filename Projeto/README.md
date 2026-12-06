# Projeto Banco de Dados 2 - Fase 2 (NoSQL / MongoDB)

## Criação do Banco de Dados e Inserção de dados iniciais
É necessário ter o serviço do MongoDB em execução local (`localhost:27017`) e o MongoDB Shell (`mongosh`) instalado. Para realizar a criação do banco `Academia`, índices, coleções e inserção dos dados iniciais, execute o seguinte comando no terminal na pasta "\Projeto_Fase2_Arthur_Longhi\AcademiaBD2\Projeto":

`mongosh backup_mongo.js`

## Alterando a conexão do banco de dados
Caso precise alterar o endereço ou o nome do banco MongoDB, edite o arquivo `src\Conexao.java`:

`String uri = "mongodb://localhost:27017";`
`String nomeBanco = "Academia";`

## Instruções de Compilação
Execute o seguinte comando no terminal na raiz do projeto para criar a pasta `bin`, e compilar a aplicação:

`New-Item -ItemType Directory -Force -Path bin`

`javac -cp ".;lib/*" -sourcepath src -d bin src/Principal.java src/Conexao.java src/Utils/*.java src/Alunos/*.java src/Instrutores/*.java src/Planos/*.java src/Equipamentos/*.java src/Exercicios/*.java src/Matricula/*.java src/AvaliacaoFisica/*.java src/Fichas/*.java src/Relatorios/*.java`

## Instruções de Execução
Execute o seguinte comando no terminal na raiz do projeto para executar a aplicação:

`java -cp "bin;lib/*" Principal`