package builder;

public class Computador {
    private final String processador;
    private final String memoriaRam;
    private final String armazenamento;
    private final String placaDeVideo;
    private final String sistemaOperacional;

    Computador(String processador, String memoriaRam, String armazenamento, String placaDeVideo, String sistemaOperacional) {
        this.processador = processador;
        this.memoriaRam = memoriaRam;
        this.armazenamento = armazenamento;
        this.placaDeVideo = placaDeVideo;
        this.sistemaOperacional = sistemaOperacional;
    }

    private String valorOuNA(String valor) {
        return valor == null ? "N/A" : valor;
    }

    public void exibir() {
        System.out.println("Processador: " + valorOuNA(processador));
        System.out.println("RAM: " + valorOuNA(memoriaRam));
        System.out.println("Armazenamento: " + valorOuNA(armazenamento));
        System.out.println("Placa de vídeo: " + valorOuNA(placaDeVideo));
        System.out.println("Sistema operacional: " + valorOuNA(sistemaOperacional));
    }
}
