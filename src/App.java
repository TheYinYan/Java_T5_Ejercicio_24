public class App {
    public static void main(String[] args) throws Exception {
        int altura = Integer.parseInt(System.console().readLine("Diem la altura de la piamide: "));

        for (int i = 1; i <= altura; i++) {

            int caracter = 1;

            for (int j = altura; j > i; j--) {
                System.out.print(" ");
            }
            for (int j = 1; j <= (2 * i - 1); j++) {
                if (j <= (2 * i - 1) / 2) {
                    System.out.print(caracter);
                    caracter ++;
                } else if (j <= (2 * i - 1)) {
                    System.out.print(caracter);
                    caracter--;
                }

            }
            System.out.println();
        }
    }
}
