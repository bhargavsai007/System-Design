import java.util.ArrayList;
import java.util.List;

public class Folder implements FileSystemItem{

    private final String name;
    private final List<FileSystemItem> components;

    public Folder(String name) {
        this.name = name;
        this.components = new ArrayList<>();
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public int getSize() {

        int size=0;

        for(FileSystemItem item: components)
            size+=item.getSize();

        return size;
    }

    @Override
    public void print(String indent) {

        System.out.println(indent+name+"/ ("+getSize()+")");

        for(FileSystemItem item: components)
            item.print("  "+indent);
    }

    public void addComponent(FileSystemItem fileSystemItem){

        if(this.equals(fileSystemItem))
            throw new IllegalArgumentException("Same folder must not be added");

        components.add(fileSystemItem);
    }

    public void removeComponent(FileSystemItem fileSystemItem){
        components.remove(fileSystemItem);
    }

}
