package pkgpuzzle;

import java.util.Random;
import java.util.Scanner;

public class CucaRacha {

    //constantes que representam os níveis de dificuldade do jogo
    //as constantes estão como private pq só podem ser acessadas dentro dessa classe
    //são usadas em iniciarJogo para definir o nível de dificuldade
    private static final int FACIL = 20;
    private static final int MEDIO = 40;
    private static final int DIFICIL = 80;

    //método para exibir o menu
    public static void exibirMenu() {
        Scanner entrada = new Scanner(System.in);
        while (true) {
            System.out.println("Seja muito bem-vindo ao Racha Cuca, onde vc "
                    + "racha a cuca pra resolver e nos ja rachamos para desenvolver! "
                    + "Escolha uma opcao: ");
            //instruções de menu
            System.out.println("(0) Sair");
            System.out.println("(1) Comecar um novo jogo");
            System.out.println("(2) Ver instrucoes");
            int opcao = entrada.nextInt();

            //opções, seleciona a opção de acordo com o escolhido
            switch (opcao) {
                case 0:
                    System.out.println("Saindo do jogo. Ate mais!");
                    return; //Encerra o programa
                case 1:
                    iniciarJogo(); //inicia um jogo
                    break;
                case 2:
                    exibirInstrucoes();//exibe as instruções
                    break;
                default:
                    System.out.println("Opcao inválida. Tente novamente, por favor.");
            }
        }
    }

    //métpdo que exibe as instruções do jogo
    public static void exibirInstrucoes() {
        System.out.println("\nInstrucoes do Racha Cuca: ");
        System.out.println("Vc deve ordenar os numeros em ordem crescente da "
                + "esquerda para a direira, deixando o numero 0 por ultimo.");
        System.out.println("Durante o jogo, voce vai ver o tabuleiro com os numeros. Para mover uma peca,");
        System.out.println("basta digitar o numero da peca adjacente ao espaco vazio que deseja mover.");
        System.out.println("As pecas so podem se mover para uma posicao adjacente ao espaco vazio.\n");
        System.out.println("3 niveis de dificuldades disponiveis: ");
        System.out.println("1. Facil: 20 movimentos para embaralhar.");
        System.out.println("2. Medio: 40 movimentos para embaralhar.");
        System.out.println("3. Dificil: 80 movimentos para embaralhar.\n");
    }
//método que inicia o jogo

    public static void iniciarJogo() {
        Scanner entrada = new Scanner(System.in);

        //define o estado inicial do tabuleiro 
        int[][] matrizInicial = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 0}, //o 0 representa o espaço vazio
        };

        System.out.println("Escolha o nivel de dificuldade:\n1. Facil\n2. Medio\n3. Dificil");
        int nivel = entrada.nextInt(); //leia o nível de dificuldade

        //define o número de movimentos de embaralhamento 
        //utilizamos um operador ternário, que funciona como um if-else
        //se nível for 1, utilize o nível fácil, caso nível não seja igual 1, nível 2 é médio
        //se não for nenhum dos dois, é 3 (difícil)
        int movimentos = nivel == 1 ? FACIL : (nivel == 2 ? MEDIO : DIFICIL);

        //embaralhamento com o número de movimentos definido
        embaralharJogo(matrizInicial, movimentos);

        int jogadas = 0; // Inicializa o contador de jogadas

        //loop principal que continua até o tabuleiro ser ordenado
        while (!estaOrdenada(matrizInicial)) {
            exibirMatriz(matrizInicial); //exibe o tabuleito
            System.out.println("Quantidade de jogadas ate agora: \n" + jogadas);
            System.out.println("Digite o numero da peca que deseja mover: ");
            int jogada = entrada.nextInt(); //lê o número da peça que foi movida

            //tentativa de movimento e avisa se for válido ou não
            if (moverPeca(jogada, matrizInicial)) {
                jogadas++; // incrementa o contador de jogadas após um movimento válido
                System.out.println("Movimento realizado!\n");
            } else {
                System.out.println("Movimento invalido. Tente novamente.");
            }
        }

        System.out.println("Uhuuuuu. Parabens! Você completou o Racha Cuca! Aceita uma Neosaldina?");
    }

    //método que embaralha o tabuleito com um numero especificado de movimentos
    public static void embaralharJogo(int[][] matriz, int movimentos) {
        Random random = new Random();//criamos um gerador de números aleatórios
        int[] ultimaPosicao = {-1, -1};//armazenamos a última posição movida para evitar conflitos

        //realiza o numero que falamos de movimentos aleatórios
        for (int i = 0; i < movimentos; i++) {
            int[] posicaoZero = acharZero(matriz); //localiza a posição do zero
            int[][] movimentosPossiveis = {
                {posicaoZero[0] - 1, posicaoZero[1]}, //Esta é a posição imediatamente acima do zero. Subtrair 1 do índice da linha move a posição uma linha para cima.
                {posicaoZero[0] + 1, posicaoZero[1]}, //Esta é a posição imediatamente abaixo do zero. Adicionar 1 ao índice da linha move uma linha para baixo.
                {posicaoZero[0], posicaoZero[1] - 1}, //Esta é a posição imediatamente à esquerda do zero. Subtrair 1 do índice da coluna move uma coluna para a esquerda.
                {posicaoZero[0], posicaoZero[1] + 1} //Esta é a posição imediatamente à direita do zero. Adicionar 1 ao índice da coluna move uma coluna para a direita.
            };

            int[] movimentoValido = null;
            //gera movimentos aleatórios até encontrar um válido
            while (movimentoValido == null) {
                int movimentoEscolhido = random.nextInt(4);
                int[] proximaPosicao = movimentosPossiveis[movimentoEscolhido];

                //validação se o movimento está dentro dos limites e evitar movimentos repetitivos
                if (eMovimentoValido(proximaPosicao, matriz.length)
                        && !(proximaPosicao[0] == ultimaPosicao[0] && proximaPosicao[1] == ultimaPosicao[1])) {
                    movimentoValido = proximaPosicao;
                }
            }

            //realiza o movimento trocando o valro com o zero
            int linhaZero = posicaoZero[0];
            int colunaZero = posicaoZero[1];
            matriz[linhaZero][colunaZero] = matriz[movimentoValido[0]][movimentoValido[1]];
            matriz[movimentoValido[0]][movimentoValido[1]] = 0;

            ultimaPosicao[0] = linhaZero;
            ultimaPosicao[1] = colunaZero;
        }
    }

    //método que localiza a posição do 0 no tabuleiro
    public static int[] acharZero(int[][] matriz) {
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                if (matriz[i][j] == 0) {
                    return new int[]{i, j};
                }
            }
        }
        return null;
    }

    //verifica se a posição está dentro dos limites do nosso tabuleiro
    public static boolean eMovimentoValido(int[] posicao, int tamanho) {
        int linha = posicao[0];
        int coluna = posicao[1];
        return linha >= 0 && linha < tamanho && coluna >= 0 && coluna < tamanho;
    }

    //método que move uma peça adjacente ao zero, se possível
    public static boolean moverPeca(int peca, int[][] matriz) {
        int[] posicaoZero = acharZero(matriz);//acha a posição do 0

        int[][] movimentosPossiveis = {
            {posicaoZero[0] - 1, posicaoZero[1]},//cima
            {posicaoZero[0] + 1, posicaoZero[1]},//baixo
            {posicaoZero[0], posicaoZero[1] - 1},//esquerda
            {posicaoZero[0], posicaoZero[1] + 1}//direita
        };

        //procura peça nas posições adjacentes ao zero emove se for encontrada
        for (int[] movimento : movimentosPossiveis) {
            if (eMovimentoValido(movimento, matriz.length) && matriz[movimento[0]][movimento[1]] == peca) {
                int linhaZero = posicaoZero[0];
                int colunaZero = posicaoZero[1];
                matriz[linhaZero][colunaZero] = peca;
                matriz[movimento[0]][movimento[1]] = 0;
                return true;//movimento foi realizado 
            }
        }

        return false;//movimento não é válido
    }

    //verifica se o tabuleito está ordenado 
    public static boolean estaOrdenada(int[][] matriz) {
        int contador = 1;
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                if (i == matriz.length - 1 && j == matriz[i].length - 1) {
                    return matriz[i][j] == 0;
                }
                if (matriz[i][j] != contador++) {
                    return false;
                }
            }
        }
        return true;//está ordenado
    }

    //exibe como está o tabuleiro no momento
    public static void exibirMatriz(int[][] matriz) {
        for (int[] linha : matriz) {
            for (int valor : linha) {
                System.out.print((valor == 0 ? " " : valor) + " ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        exibirMenu();
    }
}
