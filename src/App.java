public class App {
    public static void main(String[] args) throws InterruptedException {
        // voy a intentar hacer la put bola q rebota
        // neceito los maximos

        System.out.print("Por favor introduzca la altura del marco: ");
        int alto = Integer.parseInt(System.console().readLine());
        System.out.println("");

        System.out.print("Por favor introduzca el ancho del marco: ");
        int ancho = Integer.parseInt(System.console().readLine());
        System.out.println("");

        // inicializamos las variables y establancemos la posición
        int x = ancho / 2;
        int y = alto / 2;
        int vx = 1;
        int vy = 1;

        // bucle animacion
        while (true) {
            // marco:
            for (int i = 1; i <= alto; i++) {
                for (int j = 1; j <= ancho; j++) {

                    // Si estamos en el borde, dibuja asterisco
                    if (i == 1 || j == 1 || i == alto || j == ancho) {
                        System.out.print("*");
                    } else if (i == x && j == y) // si la bola esta en posicion de la bola ponemos la bola
                    {
                        System.out.print("O");
                    } else // si no es ni bola ni borde se pinta un hueco
                    {
                        System.out.print(" ");
                    }
                }
                // Salto de línea después de cada fila
                System.out.println();
            }
            // se menea la bola
            x = x + vx;
            y = y + vy;
            // rebote lateral
            // Si la bola toca el borde izquierdo Y se estaba moviendo hacia la izquierda
            if (x <= 1 && vx < 0) {
                vx = -vx; 
                x = 2; 
                // Si la bola toca el borde derecho Y se estaba moviendo hacia la derecha
            } else if (x >= ancho && vx > 0) {
                vx = -vx; 
                x = ancho - 1; 
            }
            // rebote vertical
            // Si la bola toca el borde superior Y se estaba moviendo hacia arriba
            if (y <= 1 && vy < 0) {
                vy = -vy;
                y = 2; 
            }
            // Si la bola toca el borde inferior Y se estaba moviendo hacia abajo
            else if (y >= alto && vy > 0) {
                vy = -vy; 
                y = alto - 1; 
            }
            // pausa para animacion 
            Thread.sleep(50);

            // limpio pantalla
            
            System.out.print("\033[H\033[2J");

        } // Fin del while infinito

    } // Fin del main
}
