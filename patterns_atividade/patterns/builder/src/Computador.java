public class Computador {
    private String processador;
    private String ram;
    private String armazenamento;
    private String placaDeVideo;
    private String sistemaOperacional;

    // Construtor privado: só o Builder pode criar
    private Computador() {}

    public String getProcessador()       { return processador; }
    public String getRam()               { return ram; }
    public String getArmazenamento()     { return armazenamento; }
    public String getPlacaDeVideo()      { return placaDeVideo; }
    public String getSistemaOperacional(){ return sistemaOperacional; }

    @Override
    public String toString() {
        return "Processador: " + processador + "\n"
             + "RAM: " + ram + "\n"
             + "Armazenamento: " + armazenamento + "\n"
             + "Placa de vídeo: " + (placaDeVideo != null ? placaDeVideo : "N/A") + "\n"
             + "Sistema operacional: " + (sistemaOperacional != null ? sistemaOperacional : "N/A");
    }

    // ── Builder interno ──────────────────────────────────────────────────────
    public static class ComputadorBuilder {
        private Computador computador = new Computador();

        public ComputadorBuilder processador(String processador) {
            computador.processador = processador;
            return this;
        }

        public ComputadorBuilder ram(String ram) {
            computador.ram = ram;
            return this;
        }

        public ComputadorBuilder armazenamento(String armazenamento) {
            computador.armazenamento = armazenamento;
            return this;
        }

        public ComputadorBuilder placaDeVideo(String placaDeVideo) {
            computador.placaDeVideo = placaDeVideo;
            return this;
        }

        public ComputadorBuilder sistemaOperacional(String sistemaOperacional) {
            computador.sistemaOperacional = sistemaOperacional;
            return this;
        }

        public Computador build() {
            return computador;
        }
    }
}
