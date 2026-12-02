package prototype;

public class Main {
    public static void main(String[] args) {
       Personagem base = new Personagem("Guerreiro Base", "Guerreiro", 1, 100, 15);
       Personagem clone1 = base.clone();
       clone1.mudarNome("Arthur");
       Personagem clone2 = base.clone();
       clone2.mudarNome("Merlin");
       Personagem clone3 = base.clone();
       clone3.mudarNome("Lancelot");
       System.out.println("=== Personagem Base ===");
       base.exibir();
       System.out.println();
       System.out.println("=== Personagens Clonados ===");
       clone1.exibir();
       clone2.exibir();
       clone3.exibir();
    }
}
