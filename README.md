# HorizonSoftware

Aplicação desktop desenvolvida em Java e JavaFX que reúne autenticação de usuários, exploração interativa de um globo 3D, consulta meteorológica e gerenciamento de contatos em uma única interface.

## Funcionalidades

- Cadastro e autenticação local de usuários.
- Login opcional com Google por OAuth 2.0.
- Globo 3D interativo com busca de cidades e países.
- Consulta meteorológica e previsão usando a API Open-Meteo.
- Histórico local de lugares pesquisados.
- Agenda de contatos com cadastro, pesquisa, edição e remoção.
- Persistência local de contas e contatos usando H2.

## Tecnologias

- Java 17
- JavaFX 21
- Maven
- H2 Database
- Gson
- JUnit 5
- Open-Meteo API
- OAuth 2.0

## Requisitos

- JDK 17 ou superior.
- Maven 3.8 ou superior.
- Conexão com a internet para pesquisar locais, consultar o clima e utilizar o login Google.

Não é necessário instalar MySQL ou Docker. O banco H2 é criado automaticamente pelo aplicativo.

## Executar

Na raiz do projeto, execute:

```bash
mvn clean javafx:run
```

## Testar e gerar o JAR

```bash
mvn --batch-mode clean verify
```

O JAR será gerado em:

```text
target/horizonsoftware-3.0.3.jar
```

Para executar o pacote:

```bash
java -jar target/horizonsoftware-3.0.3.jar
```

A verificação de inicialização do pacote pode ser executada com:

```bash
java -jar target/horizonsoftware-3.0.3.jar --smoke-test
```

## Configurar o login Google

O cadastro e o login tradicionais funcionam sem serviços externos. Para habilitar o login Google, configure suas próprias credenciais OAuth 2.0 do tipo Aplicativo para computador.

Use `resources/google.properties.example` como modelo e crie `resources/google.properties` com suas credenciais. Esse arquivo não deve ser enviado ao repositório.

## Dados e privacidade

As contas, os contatos e o histórico de pesquisas são armazenados localmente em `.horizonsoftware`, na pasta pessoal do usuário. Instalações anteriores continuam reconhecendo os arquivos já existentes em `.horizon-earth`, preservando os dados. O aplicativo não exige um servidor de banco de dados externo. As consultas de localização e meteorologia enviam solicitações aos serviços externos correspondentes.

## Estrutura

```text
src/main/java/
├── br/edu/principal/              # Globo 3D e serviços meteorológicos
├── loginsystem/                   # Autenticação e sessão
└── com/mycompany/agendacontatos/  # Agenda de contatos

resources/                         # FXML, CSS, ícones e imagens
database/                          # Esquemas e exemplos de dados
```

## Licença

Consulte o arquivo [LICENSE](LICENSE).
