public class FileItem implements FileSystemItem{

    private final String name;
    private final int size;

    public FileItem(String name, int size) {

        if(size<0)
            throw new IllegalArgumentException("File size must be zero or positive");

        this.name = name;
        this.size = size;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public int getSize() {
        return size;
    }

    @Override
    public void print(String indent) {

        System.out.println(indent+name+" ("+size+")");
    }
}
