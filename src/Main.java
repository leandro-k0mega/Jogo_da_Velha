import java.util.Scanner;

public class Main {
    public static void exibir(char[][] tabuleiro){
        for(int i = 0; i < 3; i++){
            for(int j = 0; j < 3; j++) {
                System.out.print("|" + tabuleiro[i][j] + "|");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char[][] tabuleiro = new char[3][3];
        char jogadorAtual = 'X';
        int jogadas = 0;
        boolean venceu = false;

        for(int i = 0; i < 3; i++){
            for(int j = 0; j < 3; j++){
                tabuleiro[i][j] = ' ';
            }
        }

        while(jogadas < 9){
            exibir(tabuleiro);
            System.out.println("\nVez do jogador " + jogadorAtual);
            System.out.print("Digite a linha (0, 1 ou 2): ");
            int i = sc.nextInt();
            System.out.print("Digite a coluna (0, 1 ou 2): ");
            int j = sc.nextInt();

            while(i < 0 || j > 2 || j < 0 || i > 2 || tabuleiro[i][j] != ' '){
                System.out.println("Essa posição não existe ou já está ocupada! Tente novamente.");
                System.out.print("Digite a linha (0, 1 ou 2): ");
                i = sc.nextInt();
                System.out.print("Digite a coluna (0, 1 ou 2): ");
                j = sc.nextInt();
            }

            tabuleiro[i][j] = jogadorAtual;
            jogadas++;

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

            jogadorAtual = (jogadorAtual == 'X') ? 'O' : 'X';
        }

        if (!venceu) {
            exibir(tabuleiro);
            System.out.println("Deu velha! A partida terminou empatada.");
        }
    }
}