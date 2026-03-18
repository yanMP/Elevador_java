public class MainElevador {
    public static void main(String[] args) {
        // Elevador que vai até o terceiro andar
      Elevador elevador = new Elevador(3);
        
        elevador.imprimirStatus();

        // aqui o elevador sobe com a porta aberta
        elevador.abrirPorta();
        elevador.subir(); 
        
        // aqui é para o elevador subir quando a porta estiver fechada
        elevador.fecharPorta();
        elevador.subir();
        elevador.subir();
        elevador.imprimirStatus();

        // aqui é para o elevador tentar subir depois de ja estar no ultimo andar
        elevador.subir();
        elevador.subir();
        
        elevador.imprimirStatus();
    }
}