public class Elevador {
    private int andarAtual;
    private int totalAndares;
    private boolean portaAberta;

    // Co
    public Elevador(int totalAndares) {
        this.totalAndares = totalAndares;
        this.andarAtual = 0; // aqui serve para o elevador começar no terreo
        this.portaAberta = false; // aqui é para o elevador começar com a porta fechada
    }

    // aqui ele valida todas as regras para ver se pode realmente subir
    public void abrirPorta() {
        this.portaAberta = true;
        System.out.println("Ação: Abrindo a porta...");
    }

    public void fecharPorta() {
        this.portaAberta = false;
        System.out.println("Ação: Fechando a porta...");
    }

    public void subir() {
        System.out.println("Tentando subir...");
        if (portaAberta) {
            System.out.println("ERRO: Operação inválida. A porta está aberta!");
            return;
        }
        if (andarAtual >= totalAndares) {
            System.out.println("ERRO: Operação inválida. Já estamos no último andar.");
            return;
        }
        andarAtual++;
        System.out.println("Sucesso: Subiu para o " + andarAtual + "º andar.");
    }

    public void descer() {
        System.out.println("Tentando descer...");
        if (portaAberta) {
            System.out.println("ERRO: Operação inválida. A porta está aberta!");
            return;
        }
        if (andarAtual <= 0) {
            System.out.println("ERRO: Operação inválida. Já estamos no térreo.");
            return;
        }
        andarAtual--;
        System.out.println("Sucesso: Desceu para o " + (andarAtual == 0 ? "Térreo" : andarAtual + "º andar") + ".");
    }

    //mostra o status do elevador no terminal
    public void imprimirStatus() {
        System.out.println("---------- STATUS ELEVADOR ----------");
        System.out.println("Andar Atual: " + (andarAtual == 0 ? "Térreo" : andarAtual + "º"));
        System.out.println("Porta:       " + (portaAberta ? "ABERTA" : "FECHADA"));
        System.out.println("-------------------------------------");
    }
}