static void main() {
    int opcao;
    Scanner entrada = new Scanner(System.in);
    ArrayList<Personagem> grupo = new ArrayList<>();
    Personagem guerreiro = new Guerreiro("Otavio", 69, 67);
    Arma espada = new Arma("Katana", 42);
    guerreiro.setArma(espada);
    System.out.println(guerreiro.getArma().getNome());

/*
    do {
       System.out.println("1- Cadastar Personagem");
       System.out.println("2- listar grupo");
       System.out.println("3- Curar o grupo");
       System.out.println("4- Sair");
      opcao = entrada.nextInt();
      switch (opcao) {
          case 1:
             entrada.nextLine();
             System.out.println("Nome: ");
             String nome = entrada.nextLine();
             System.out.println("Vida: ");
            int vida = entrada.nextInt();
          grupo.add(new Personagem(nome, vida));
          System.out.println("Personagem cadastrado!");
          break;
    case 2:
          System.out.println(grupo);
        break;
     case 3:
       for (Personagem p : grupo) {
          p.setVida(p.getVida() + 10); ;
     }
    System.out.println("Curado");
   break;
  case 4:
  System.out.println("Encerrando...");
   break;
 default:
    System.out.println("Opção invalida");
   break;
 }
 } while (opcao != 4);
 }
*/
}
