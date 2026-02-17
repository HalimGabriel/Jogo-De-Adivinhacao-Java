import java.util.Random;
import java.util.Scanner;

        public class SortearNumero {

             public static void main(String[] args) {

                Scanner scanner = new Scanner(System.in);
                Random random = new Random();

                boolean jogarNovamente = true;

                while (jogarNovamente) {

                    int numeroSorteado = random.nextInt(101);
                    boolean acertou = false;
                    int pontos = 100;

                        System.out.println("===== SORTEADOR DE NúMEROS =====\n");
                        System.out.println("Você começa com 100 pontos, cada erro é -10\n");
                        System.out.println("1 - Fácil (10 tentativas)");
                        System.out.println("2 - Médio (7 tentativas)");
                        System.out.println("3 - Díficil (5 tentativas)");
                        System.out.print("Escolha a dificuldade: ");

                        int tentativas = scanner.nextInt();

                        switch (tentativas){
                            case 1: tentativas = 10;
                                    break;
                            case 2: tentativas = 7;
                                    break;
                            case 3: tentativas = 5;
                                    break;
                            default: System.out.println("Opção inválida!");
                                     continue;
                        }

                        for (int cont = 1; cont <= tentativas; cont++) {

                            System.out.println("Tentativa " + cont + "/" + tentativas);
                            System.out.println("Digite um número: ");
                            int numero = scanner.nextInt();

                            if (numero < 0 || numero > 100) {
                                System.out.println("Digite um número entre 0 e 100!");
                                cont--;
                                continue;
                            }

                            if (numero == numeroSorteado) {
                                System.out.println("Parabéns, você acertou o número!");
                                System.out.println("Sua pontuação foi: " + pontos);
                                acertou = true;
                                break;
                            } else if (numero < numeroSorteado) {
                                System.out.println("O número é maior!");
                                pontos -= 10;
                            } else {
                                System.out.println("O número é menor!");
                                pontos-=10;
                            }
                        }
                        if (!acertou) {
                            System.out.println("\nAcabaram as chances... \n");
                            System.out.println("O número era: " + numeroSorteado + "\n");

                            }
                        System.out.println("Deseja jogar novamente? (s/n)");
                        String resposta = scanner.next();
                        if (resposta.equalsIgnoreCase("n")){
                            jogarNovamente = false;
                        }

                } scanner.close();
            }
        }