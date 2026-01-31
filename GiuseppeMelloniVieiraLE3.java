
import java.util.Scanner;
import java.util.InputMismatchException;

// class SemRaizRealException extends Exception {
//     public SemRaizRealException() {
//         super("Não existe raiz real para a equação.");
//     }
// }

// class RaizUnicaException extends Exception {
//     public RaizUnicaException() {
//         super("A equação possui apenas uma raiz.");
//     }
// }

// class Calculo {
//     int a, b, c;

//     public Calculo(Scanner scanner) {
//         System.out.print("Digite o valor de a: ");
//         a = scanner.nextInt();
//         System.out.print("Digite o valor de b: ");
//         b = scanner.nextInt();
//         System.out.print("Digite o valor de c: ");
//         c = scanner.nextInt();
//     }

//     public void resolver() throws SemRaizRealException, RaizUnicaException {
//         int delta = (b * b) - (4 * a * c);

//         if (delta < 0) {
//             throw new SemRaizRealException();
//         } else if (delta == 0) {
//             throw new RaizUnicaException();
//         } else {
//             double x1 = (-b + Math.sqrt(delta)) / (2.0 * a);
//             double x2 = (-b - Math.sqrt(delta)) / (2.0 * a);
//             System.out.println("As raízes são: " + x1 + " e " + x2);
//         }
//     }
// }

// public class ListaTres {
//     public static void main(String[] args) {
//         Scanner scanner = new Scanner(System.in);
        
//         try {
//             Calculo obj = new Calculo(scanner);
//             obj.resolver();
//         } catch (SemRaizRealException | RaizUnicaException e) {
//             System.out.println("Erro: " + e.getMessage());
//         } finally {
//             scanner.close();
//         }
//     }
// }




public class VetorInteiros {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] vetor = new int[10];
        int contador = 0;

        System.out.println("Digite números inteiros. Digite 0 para parar:");

        while (true) {
            try {
                System.out.print("Número " + (contador + 1) + ": ");
                int valor = scanner.nextInt();

                vetor[contador] = valor;
                contador++;

                if (valor == 0) {
                    break;
                }
            } catch (InputMismatchException e) {
                System.out.println("Erro: Entrada inválida! Digite apenas números inteiros.");
                scanner.next(); // Limpa o buffer do Scanner
            } catch (ArrayIndexOutOfBoundsException e) {
                System.out.println("Erro: O vetor já está cheio!");
                break;
            }
        }

        System.out.println("Valores armazenados no vetor:");
        for (int i = 0; i < contador; i++) {
            System.out.print(vetor[i] + " ");
        }
    }
}



