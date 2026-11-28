# Calculadora Científica - Java

Calculadora de linha de comando em Java, feita em grupo na PUC-SP (março de 2026).

## Funcionalidades
- **Modo básico** (dois números): soma `+`, subtração `-`, multiplicação `x` e divisão `/`, com aviso de divisão por zero.
- **Modo científico** (um número): seno em graus `s`, fatorial `!` e inverso `i`.
- **Duas formas de entrada:** argumentos na linha de comando ou digitação pelo teclado.

## Estrutura
- `AppCalc`: classe principal; lê a entrada e escolhe o modo.
- `CalcBasica`: operações com dois números.
- `CalcCientifica`: operações com um número; usa a `CalcBasica` para as operações básicas.
- `Entrada`: leitura do teclado com `Scanner`.

## Como executar
Requer JDK 11 ou superior.

```bash
javac *.java
java AppCalc 10 + 5     # modo básico
java AppCalc 5 !        # modo científico
java AppCalc            # pede os valores pelo teclado
```

## Autores
Guilherme Pereira de Rivoredo, João Batistella da Costa, Pedro Henrique Freire Pereira e Rafael Barros Infantini.
