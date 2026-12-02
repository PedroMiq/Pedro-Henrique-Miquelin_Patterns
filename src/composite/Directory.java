package composite;
import java.util.ArrayList;
import java.util.List;

public class Directory implements FileSystemComponent {
    private String name;
    private List<FileSystemComponent> children = new ArrayList<>();
    public Directory(String name) {
        this.name = name;
    }
    @Override
    public String getName() {
        return name;
    }
    @Override
    public long getSize() {
        long total = 0;
        for (FileSystemComponent c : children) {
            total += c.getSize();
        }
        return total;
    }
    @Override
    public void display(String indentation) {
        System.out.println(indentation + name + "/");
        for (FileSystemComponent c : children) {
            c.display(indentation + "  ");
        }
    }
    @Override
    public void add(FileSystemComponent component) {
        children.add(component);
    }
    @Override
    public void remove(FileSystemComponent component) {
        children.remove(component);
    }
}
