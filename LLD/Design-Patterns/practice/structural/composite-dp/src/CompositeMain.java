

/*

root/ (660)
  resume.pdf (120)
  photos/ (500)
    goa.jpg (300)
    delhi.jpg (200)
  projects/ (40)
    notes.txt (30)
    java/ (10)
      Main.java (10)
    empty/ (0)
 */

public class CompositeMain {



    public static void main(String[] args) {

        Folder empty = new Folder("empty");

        FileItem main = new FileItem("Main.java", 10);
        Folder java = new Folder("java");
        java.addComponent(main);

        FileItem notes = new FileItem("notes.txt", 30);
        Folder projects = new Folder("projects");
        projects.addComponent(notes);
        projects.addComponent(java);
        projects.addComponent(empty);

        FileItem goa = new FileItem("goa.jpg", 300);
        FileItem delhi = new FileItem("delhi.jpg", 200);
        Folder photos = new Folder("photos");
        photos.addComponent(goa);
        photos.addComponent(delhi);

        FileItem resume = new FileItem("resume.pdf", 120);
        Folder root = new Folder("root");
        root.addComponent(resume);
        root.addComponent(photos);
        root.addComponent(projects);

        root.print("");
        System.out.println("-----------------------------------");


        StorageReport resumeReport = new StorageReport(resume);
        resumeReport.printFileSystemItem();

        StorageReport rootReport = new StorageReport(root);
        rootReport.printFileSystemItem();

        photos.removeComponent(goa);
        rootReport.printFileSystemItem();

        StorageReport emptyReport = new StorageReport(empty);
        emptyReport.printFileSystemItem();

        try {
            root.addComponent(root);
        }catch (IllegalArgumentException exception){
            System.out.println(exception.getMessage());
        }




    }
}
