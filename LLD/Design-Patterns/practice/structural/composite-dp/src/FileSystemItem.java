public interface FileSystemItem {
    String getName();
    int getSize();              // in KB
    void print(String indent);
}
