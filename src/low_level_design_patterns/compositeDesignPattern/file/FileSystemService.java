package low_level_design_patterns.compositeDesignPattern.file;

import low_level_design_patterns.compositeDesignPattern.file.composite.FileSystemItem;
import low_level_design_patterns.compositeDesignPattern.file.model.Directory;
import low_level_design_patterns.compositeDesignPattern.file.model.File;

public class FileSystemService {

    private static FileSystemService instance;
    private final Directory root;

    private FileSystemService(){
        this.root = new Directory("root",null);
    }

    public static FileSystemService getInstance(){
        if(instance == null){
            synchronized (FileSystemService.class){
                if(instance == null)
                    instance = new FileSystemService();
            }
        }
        return instance;
    }

    public File createFile(Directory parent, String name, String content){
        File file = new File(name,parent,content);
        parent.addItem(file);
        return file;
    }

    public Directory createDirectory(Directory parent, String name){
        Directory dir = new Directory(name, parent);
        parent.addItem(dir);
        return dir;
    }

    public void delete(FileSystemItem item){
        Directory parent = item.getParent();
        if (parent == null) {
            throw new RuntimeException("Cannot delete root!");
        }
        parent.removeItem(item);
    }

    public void move(FileSystemItem item, Directory target){
        Directory old = item.getParent();

        old.removeItem(item);
        target.addItem(item);
    }
}
