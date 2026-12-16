<div align="center">

# 🌐 HorizonSoftware

**Aplicação desktop em JavaFX que reúne globo 3D, previsão meteorológica, agenda de contatos e autenticação**

Explore lugares, consulte informações meteorológicas e gerencie contatos em uma única aplicação.

![Java](https://img.shields.io/badge/Java-17-orange?style=flat-square&logo=openjdk&logoColor=white)
![JavaFX](https://img.shields.io/badge/JavaFX-21-5382a1?style=flat-square)
![Banco](https://img.shields.io/badge/banco-H2%20local-1f6feb?style=flat-square)
![Maven](https://img.shields.io/badge/build-Maven-c71a36?style=flat-square&logo=apachemaven&logoColor=white)
![Testes](https://img.shields.io/badge/testes-JUnit%205-25A162?style=flat-square&logo=junit5&logoColor=white)
![Licença](https://img.shields.io/badge/licen%C3%A7a-MIT-green?style=flat-square)

[Sobre](#-sobre-o-projeto) •
[Funcionalidades](#-funcionalidades) •
[Tecnologias](#-tecnologias) •
[Executar](#-como-executar) •
[Configuração](#-configurações-opcionais) •
[Dados](#-dados-e-privacidade) •
[Desenvolvimento](#-desenvolvimento) •
[Licença](#-licença)

</div>

---

## 📖 Sobre o projeto

O **HorizonSoftware** é uma aplicação desktop desenvolvida em **Java** e **JavaFX** que integra diferentes recursos em uma única interface. O sistema reúne autenticação de usuários, exploração interativa de um globo 3D, consulta meteorológica e gerenciamento de contatos.

Após a autenticação, o usuário pode acessar as funcionalidades do aplicativo sem precisar abrir programas separados. Os dados de contas e contatos são armazenados localmente com o banco H2.

## ✨ Funcionalidades

### 🔐 Autenticação
- Cadastro e autenticação local de usuários.
- Login opcional com Google por OAuth 2.0.
- Controle de sessão.

### 🌍 Globo 3D e informações meteorológicas
- Globo 3D interativo.
- Busca de cidades e países.
- Consulta meteorológica e previsão usando a API [Open-Meteo](https://open-meteo.com/).
- Histórico local de lugares pesquisados.

### 📇 Agenda de contatos
- Cadastro de contatos.
- Pesquisa de registros.
- Edição e remoção de contatos.

### 💾 Persistência local
- Armazenamento de contas e contatos com H2.
- Histórico de pesquisas salvo localmente.

## 🛠️ Tecnologias

| Categoria | Tecnologia |
|---|---|
| Linguagem | Java 17 |
| Interface | JavaFX 21 |
| Banco de dados | H2 |
| Serialização e dados | Gson |
| Build | Maven |
| Testes | JUnit 5 |
| Serviço meteorológico | Open-Meteo API |
| Autenticação externa | OAuth 2.0 |

## 🚀 Como executar

### Requisitos

- JDK 17 ou superior.
- Maven 3.8 ou superior.
- Conexão com a internet para pesquisar locais, consultar o clima e utilizar o login Google.

> Não é necessário instalar MySQL ou Docker. O banco H2 é criado automaticamente pelo aplicativo.

### ▶️ Executar pelo Maven

Na raiz do projeto, execute:

```bash
mvn clean javafx:run
```

## 📦 Testar e gerar o JAR

Para executar a verificação do projeto:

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

## 🔑 Configurações opcionais

### Login com Google

O cadastro e o login tradicionais funcionam sem serviços externos. Para habilitar o login Google, configure suas próprias credenciais OAuth 2.0 do tipo **Aplicativo para computador (Desktop)**.

Use `resources/google.properties.example` como modelo e crie `resources/google.properties` com suas credenciais. Esse arquivo não deve ser enviado ao repositório.

### 🌐 Conexão com a internet

A busca de locais e as consultas meteorológicas dependem de serviços externos e precisam de conexão com a internet. Os recursos locais, como cadastro, login tradicional e agenda de contatos, utilizam o banco H2 armazenado no computador.

## 🗄️ Dados e privacidade

As contas, os contatos e o histórico de pesquisas são armazenados localmente em `.horizonsoftware`, na pasta pessoal do usuário.

Instalações anteriores continuam reconhecendo os arquivos já existentes em `.horizon-earth`, preservando os dados. O aplicativo não exige um servidor de banco de dados externo.

As consultas de localização e meteorologia enviam solicitações aos serviços externos correspondentes.

## 🧪 Desenvolvimento

Para compilar o projeto e executar os testes automatizados:

```bash
mvn --batch-mode clean verify
```

O artefato gerado fica em `target/horizonsoftware-3.0.3.jar`. Para validar a inicialização do pacote e do banco de dados:

```bash
java -jar target/horizonsoftware-3.0.3.jar --smoke-test
```

## 📂 Estrutura do projeto

```text
src/main/java/
├── br/edu/principal/              # Globo 3D e serviços meteorológicos
├── loginsystem/                   # Autenticação e sessão
└── com/mycompany/agendacontatos/  # Agenda de contatos

resources/                         # FXML, CSS, ícones e imagens
database/                          # Esquemas e exemplos de dados
```

## 📄 Licença

Este projeto está disponível sob a **licença MIT**. Consulte o arquivo [LICENSE](LICENSE) para mais detalhes.

---

<div align="center">

Desenvolvido por [@MuriStack](https://github.com/MuriStack)

</div>
