public
class Personagem {
    private String nome;
    private int vida;
    private int nivel;
    private Arma arma;

    public Personagem() {
        this.nome = "Super";
        this.vida = 50;
        nivel = 1;
    }

    public Personagem(String nome, int vida) {
        this.nome = nome;
        this.vida = vida;
        this.nivel = 1;
    }

    public String getNome() {
        return nome;
    }

    public int
    getVida() {
        return vida;
    }

    public void setNome(String novoNome) {
        nome = novoNome;
    }

    public void setVida(int novaVida) {
        if (novaVida > 0) {
            vida = novaVida;
        }
    }

    public boolean estaVivo() {
        return vida > 0;
    }

    public void mostrarDados() {
        System.out.println("Nome = " + nome + " | " +
                "Vida = " + vida + " | " + "Nivel = " + nivel);
    }

    public void atacar() {
        System.out.println(getNome() + " golpeia");
    }

    @Override
    public String toString() {
        return "\n" + "Personagem{" +
                "nome='" + nome + '\'' +
                ", vida=" + vida +
                ", nivel=" + nivel +
                '}';
    }

    public Arma getArma() {
        return arma;
    }

    public void setArma(Arma arma) {
        this.arma = arma;
    }
}

