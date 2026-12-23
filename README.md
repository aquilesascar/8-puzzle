# Racha Cuca (8-puzzle) em Java

Versão de terminal do quebra-cabeça de 8 peças (tabuleiro 3x3). O jogador desliza as peças até deixá-las em ordem crescente, com o espaço vazio na posição inferior direita. Trabalho Prático 1 da disciplina de Programação Orientada a Objetos do curso de Sistemas de Informação do IFMG - Campus Ouro Branco (novembro de 2024).

## O que foi implementado

- Tabuleiro representado por uma matriz `int[3][3]`, com o `0` como espaço vazio.
- Menu principal com as opções: novo jogo, instruções e sair.
- Três níveis de dificuldade, definidos pelo número de movimentos aleatórios usados para embaralhar o tabuleiro: fácil (20), médio (40) e difícil (80).
- Embaralhamento feito a partir do estado resolvido, só com movimentos válidos do espaço vazio. Assim, o tabuleiro gerado sempre tem solução. O algoritmo evita desfazer o movimento anterior.
- Movimento de peça pelo número digitado, aceito apenas se a peça estiver ao lado do espaço vazio.
- Contador de jogadas válidas e verificação de vitória (`estaOrdenada`).

## Tecnologias

- Java (o projeto do NetBeans está configurado para `javac.source=22`)
- NetBeans / Ant (`build.xml`, `nbproject/`)

## Estrutura

```
RachaCuca/
├── src/pkgpuzzle/CucaRacha.java      # todo o jogo: menu, embaralhamento, movimentos e verificação
├── Documentação do Racha Cuca.pdf    # relatório do trabalho, com fluxogramas
├── Quebra cabeça 8 peças.pdf         # material do trabalho
├── build.xml / nbproject/            # configuração do NetBeans
```

## Como executar

Pelo NetBeans: abra a pasta `RachaCuca` como projeto e execute (classe principal `pkgpuzzle.CucaRacha`).

Pelo terminal, dentro de `RachaCuca/`:

```sh
javac -d out src/pkgpuzzle/CucaRacha.java
java -cp out pkgpuzzle.CucaRacha
```

## Autores

- Aquiles Ascar
- Arthur Coelho

Professor: Saulo Henrique Cabral Silva
