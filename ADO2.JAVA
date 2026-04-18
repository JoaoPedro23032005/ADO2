import java.util.Scanner;
import java.util.Random;

public class JogoRPG {

    public static void main(String[] args) {

        Scanner ler = new Scanner(System.in);
        Random sorte = new Random();

        int escolhaMenu;
        int escolhaJogo;

        int vida = 100;
        int experiencia = 0;
        int nivel = 1;

        do {
            System.out.println("\n==== MENU ====");
            System.out.println("1 - Como jogar");
            System.out.println("2 - Iniciar jogo");
            System.out.println("3 - Créditos");
            System.out.println("4 - Encerrar");
            System.out.print("Opção: ");
            escolhaMenu = ler.nextInt();

            if (escolhaMenu == 1) {
                System.out.println("\nExplore para ganhar experiência.");
                System.out.println("Descansar recupera vida.");
                System.out.println("Se a vida chegar a zero, o jogo termina.");

            } else if (escolhaMenu == 2) {

                do {
                    System.out.println("\n--- JOGANDO ---");
                    System.out.println("Vida: " + vida + " | XP: " + experiencia + " | Nível: " + nivel);
                    System.out.println("1 - Explorar");
                    System.out.println("2 - Descansar");
                    System.out.println("3 - Voltar");
                    System.out.print("Opção: ");
                    escolhaJogo = ler.nextInt();

                    if (escolhaJogo == 1) {

                        int evento = sorte.nextInt(2);

                        if (evento == 0) {
                            System.out.println("Você encontrou um inimigo e lutou.");
                            vida -= 10;
                            experiencia += 20;
                        } else {
                            System.out.println("Você encontrou um tesouro.");
                            experiencia += 20;
                        }

                    } else if (escolhaJogo == 2) {

                        System.out.println("Você descansou.");
                        vida += 15;

                        if (vida > 100) {
                            vida = 100;
                        }

                    } else if (escolhaJogo == 3) {
                        System.out.println("Saindo do jogo...");
                    } else {
                        System.out.println("Opção inválida.");
                    }

                    // subir de nível
                    if (experiencia >= nivel * 100) {
                        experiencia = experiencia - (nivel * 100);
                        nivel++;
                        System.out.println("Você subiu para o nível " + nivel);
                    }

                    if (vida <= 0) {
                        System.out.println("Você morreu.");
                    }

                } while (escolhaJogo != 3 && vida > 0);

            } else if (escolhaMenu == 3) {
                System.out.println("\nFeito para atividade de programação.");

            } else if (escolhaMenu == 4) {
                System.out.println("Encerrando...");

            } else {
                System.out.println("Opção inválida.");
            }

        } while (escolhaMenu != 4 && vida > 0);

        System.out.println("Fim.");
        ler.close();
    }
}