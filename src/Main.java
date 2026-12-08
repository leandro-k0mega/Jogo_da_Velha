import java.util.Scanner;

public class Main {

    //Exibição do tabuleiro
    public static void exibir(char[][] tabuleiro){
        for(int i = 0; i < 3; i++){
            for(int j = 0; j < 3; j++) {
                System.out.print("|" + tabuleiro[i][j] + "|");
            }
            //Pula uma linha para os blocos não ficarem todos em uma mesma linha
            System.out.println();
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char[][] tabuleiro = new char[3][3];
        char jogadorAtual = 'X';
        int jogadas = 0;
        boolean venceu = false;

        //Adiciona um espaço vazio em cada bloco da matriz
        for(int i = 0; i < 3; i++){
            for(int j = 0; j < 3; j++){
                tabuleiro[i][j] = ' ';
            }
        }

        //Realiza a escolha do bloco, a troca do jogador e o vencedor enquanto as jogadas foram abaixo de 9
        while(jogadas < 9){
            exibir(tabuleiro);

            //Programa pede para o jogador atual escolher a linha e coluna que deseja inserir o seu símbolo
            System.out.println("\nVez do jogador " + jogadorAtual);
            System.out.print("Digite a linha (0, 1 ou 2): ");
            int i = sc.nextInt();
            System.out.print("Digite a coluna (0, 1 ou 2): ");
            int j = sc.nextInt();

            //Se o jogador digitar uma linha ou coluna inválida ou já ocupada, e enquanto o jogador não digitar um valor
            //de linha ou coluna válida o while continuará solicitando
            while(i < 0 || j > 2 || j < 0 || i > 2 || tabuleiro[i][j] != ' '){
                System.out.println("Essa posição não existe ou já está ocupada! Tente novamente.");
                System.out.print("Digite a linha (0, 1 ou 2): ");
                i = sc.nextInt();
                System.out.print("Digite a coluna (0, 1 ou 2): ");
                j = sc.nextInt();
            }

            //Coloca o símbolo do jogador atual na bloco selecionado pelo jogador e soma mais 1 a variável jogadas
            tabuleiro[i][j] = jogadorAtual;
            jogadas++;

            //Verifica se o número mínimo de jogadas para vencer foram alcançadas e também, se os símbolos de um só jogador
            //conseguiram aparecer em 3 blocos, seja na horizontal, vertical, diagonal ou na diagonal invertida
            if(jogadas >= 5 && tabuleiro[i][0] == jogadorAtual && tabuleiro[i][1] == jogadorAtual && tabuleiro[i][2] == jogadorAtual){
                exibir(tabuleiro);
                System.out.println("O jogador " + jogadorAtual + " ganhou essa partida!");
                venceu = true;
                break;
            }
            else if(jogadas >= 5 && tabuleiro[0][j] == jogadorAtual && tabuleiro[1][j] == jogadorAtual && tabuleiro[2][j] == jogadorAtual){
                exibir(tabuleiro);
                System.out.println("O jogador " + jogadorAtual + " ganhou essa partida!");
                venceu = true;
                break;
            }
            else if(jogadas >= 5 && tabuleiro[0][0] == jogadorAtual && tabuleiro[1][1] == jogadorAtual && tabuleiro[2][2] == jogadorAtual){
                exibir(tabuleiro);
                System.out.println("O jogador " + jogadorAtual + " ganhou essa partida!");
                venceu = true;
                break;
            }
            else if(jogadas >= 5 && tabuleiro[0][2] == jogadorAtual && tabuleiro[1][1] == jogadorAtual && tabuleiro[2][0] == jogadorAtual){
                exibir(tabuleiro);
                System.out.println("O jogador " + jogadorAtual + " ganhou essa partida!");
                venceu = true;
                break;
            }

            //Troca o jogador do símbolo 'X' para o jogador do símbolo 'O'
            jogadorAtual = (jogadorAtual == 'X') ? 'O' : 'X';
        }

        //Se venceu for igual a false, o programa irá exibir o tabuleiro e a mensagem que deu velha
        if (!venceu) {
            exibir(tabuleiro);
            System.out.println("Deu velha! A partida terminou empatada.");
        }
    }
}