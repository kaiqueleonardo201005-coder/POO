public class Guerreiro extends Personagem {
  private int forca;

  public Guerreiro(String nome, int vida, int forca) {
      super(nome,vida);
      this.forca = forca;
  }

  public int getForca() {
      return forca;
  }
  @Override
    public void atacar() {
      System.out.println(getNome() + " golpeia com força total!");
  }

}
