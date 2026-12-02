package composite;

public class Main {
    public static void main(String[] args){
        long mb = 1024L * 1024L;
        Directory root = new Directory("root");
        Directory docs = new Directory("docs");
        docs.add(new File("projeto.pdf", 2 * mb));
        docs.add(new File("relatorio.docx", 1 * mb));
        Directory fotos = new Directory("fotos");
        fotos.add(new File("vacacao.jpg", 3 * mb));
        Directory familia = new Directory("familia");
        familia.add(new File("casal.jpg", 2 * mb));
        familia.add(new File("filhos.jpg", 1 * mb));
        fotos.add(familia);
        root.add(docs);
        root.add(fotos);
        root.add(new File("readme.txt", (long) (0.5 * mb)));
        root.display("");
        System.out.println();
        System.out.println("Tamanho total: " + (root.getSize() / (double) mb) + " MB");
        System.out.println("Tamanho da pasta 'docs': " + (docs.getSize() / (double) mb) + " MB");
        System.out.println("Tamanho da pasta 'familia': " + (familia.getSize() / (double) mb) + " MB");
    }
}
