public class Mago extends Personagem {
    private int forca;

    public Mago(String nome, int vida, int forca) {
        super(nome, vida);
        this.forca = forca;
    }

    public int getForca() {
        return forca;
    }

    @Override
    public void atacar() {
        System.out.println(getNome() + " golpeia com bola de fogo!");
    }

}
