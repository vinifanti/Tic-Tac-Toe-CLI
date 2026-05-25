# Jogo da Velha em Java

Implementação do Jogo da Velha (Tic-Tac-Toe) via terminal como exercício de Orientação a Objetos em Java.

## Estrutura

```
src/
  Board.java   — tabuleiro 3x3, validação de jogadas e detecção de vitória/empate
  Player.java  — representa um jogador com nome e símbolo (X ou O)
  Game.java    — controla o fluxo do jogo: turnos, validação e resultado
  Main.java    — ponto de entrada, coleta os nomes e inicia o jogo

tests/
  BoardTest.java  — testes unitários da classe Board
  PlayerTest.java — testes unitários da classe Player
  GameTest.java   — testes de integração da classe Game
  MainTest.java   — testes de integração da classe Main
```

## Como rodar

**Compilar:**
```bash
javac -d out src/*.java
```

**Executar:**
```bash
java -cp out Main
```

**Rodar os testes:**
```bash
javac -d out src/*.java tests/*.java
java -cp out BoardTest
java -cp out PlayerTest
java -cp out GameTest
java -cp out MainTest
```

## Regras

- Tabuleiro 3x3 com células numeradas de 1 a 9
- X sempre começa
- Vence quem completar uma linha, coluna ou diagonal
- Tabuleiro cheio sem vencedor resulta em empate
- Ao fim de cada partida é possível jogar novamente
