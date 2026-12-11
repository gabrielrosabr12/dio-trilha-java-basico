# ContaBanco — Sintaxe Java (DIO)

Projeto desenvolvido para o desafio de **Sintaxe** da Trilha Java Básico da DIO (instrutor Gleyson Sampaio). O programa recebe informações de uma conta bancária via terminal e exibe uma mensagem consolidada ao usuário.

## Objetivo

Praticar na prática:
- Declaração e tipagem de variáveis (`int`, `String`, `double`).
- Entrada de dados pelo terminal com `Scanner` e `Locale.US`.
- Tratamento de quebra de linha no buffer do `Scanner` (`nextLine()`).
- Concatenação de strings com o método `.concat()`.

## Pré-requisitos

- **JDK** instalado na máquina (ex.: Java 17 ou 21).
- Terminal ou IDE Java (VS Code, IntelliJ, Eclipse).

## Como executar

1. Acesse a pasta onde está o arquivo `ContaTerminal.java`:
   ```bash
   cd caminho/do/projeto
   ```
   
2. Compile a classe:
```bash
javac ContaTerminal.java

```


3. Execute o programa:
```bash
java ContaTerminal

```



## Exemplo de uso

```text
Por favor, digite o número da Conta !
1021
Por favor, digite o número da Agência !
067-8
Por favor, digite o Nome Cliente !
MARIO ANDRADE
Por favor, digite o Saldo !
237.48
Olá MARIO ANDRADE, obrigado por criar uma conta em nosso banco, sua agência é 067-8, conta 1021 e seu saldo 237.48 já está disponível para saque

```

## Notas de implementação

* **Agência como `String`:** Permite valores alfanuméricos ou com traço, como `067-8`.
* **Limpeza de buffer:** Chamada de `sc.nextLine()` após `sc.nextInt()` para evitar que a quebra de linha pule a leitura de texto.
* **Separador decimal:** Configurado com `Locale.US` para leitura de valores decimais com ponto (ex.: `237.48`).
