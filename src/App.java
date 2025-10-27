public class App {
    public static void main(String[] args) throws Exception {
        System.out.println("Este programa muestra los n primeros numeros de la serie de Fibonacci.");
        int n = Integer.parseInt(System.console().readLine("Por favor, introduzca n: "));
        int i = 0;
        int a = 0;
        int b = 1;
        while (i < n) {
            System.out.print(a+" ");
            int c = b + a;
            b = a;
            a = c;
            i++;
        }
    }
}
