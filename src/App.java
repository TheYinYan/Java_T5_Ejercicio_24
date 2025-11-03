public class App {
    public static void main(String[] args) throws Exception {
        int altura = Integer.parseInt(System.console().readLine("Diem la altura de la piamide: "));
        String caracter = System.console().readLine("Introduce el caracter de la piramide: ");
        for (int i = 1; i <= altura; i++) {
            
            // for (int j = altura; j >= 0; j-- ){

            //     System.out.print(" ");
            // }
            for (int j = altura; j>i;j--){
                System.out.print(" ");
            }            
            for (int j = 0; j < (2 * i - 1); j++) {
                
                System.out.print(caracter);
            }
            System.out.println();
        }
    }
}
