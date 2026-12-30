public class StorageReport {

    private final FileSystemItem fileSystemItem;

    public StorageReport(FileSystemItem fileSystemItem) {
        this.fileSystemItem = fileSystemItem;
    }

    public void printFileSystemItem(){

        System.out.println(fileSystemItem.getName()+" uses "+fileSystemItem.getSize()+" KB");
    }
}

