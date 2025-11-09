public class App {
    public static void main(String[] args) throws Exception {
        int altura = Integer.parseInt(System.console().readLine("Introduzca la altura (5 como mínimo): "));
        int espacios = Integer.parseInt(
                System.console().readLine("Introduzca el número de espacios entre los números (1 como mínimo): "));
        for (int i = 0; i < altura; i++) {
            System.out.print("*");
            System.out.printf("%" + espacios + "s", "");
            for (int j = 0; j < 4 + espacios; j++) {
                if ((i == 0 || i == 2 || i == altura - 1) && j < 4) {
                    System.out.print("*");
                } else if (i == 1 && j == 0) {
                    System.out.print("*");
                } else if (i > 2 && j == 3) {
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }
            }
            for (int j = 0; j < 4 + espacios; j++) {
                if ((i == 0 || i == 2 || i == altura - 1) && j < 4) {
                    System.out.print("*");
                } else if (i == 1 && j == 0) {
                    System.out.print("*");
                } else if (i > 2 && j == 3) {
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }
            }

            System.out.println();
        }
    }
}
