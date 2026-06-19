package low_level_design_patterns.compositeDesignPattern.file.model;

import low_level_design_patterns.compositeDesignPattern.file.composite.FileSystemItem;
import low_level_design_patterns.compositeDesignPattern.file.enums.FileType;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Directory extends FileSystemItem {

    private List<FileSystemItem>  children;

    public Directory(String name, Directory parent){
        super(name,parent);
        this.children = new ArrayList<>();
    }

    public void addItem(FileSystemItem item){
        boolean isExist = children.stream()
                .anyMatch(c -> c.getName().equals(item.getName()));

        if(isExist)
            throw new RuntimeException("Item already exists: " + item.getName());

        item.setParent(this);
        children.add(item);
        modifiedAt = LocalDateTime.now();
    }

    public void removeItem(FileSystemItem item){
        children.remove(item);
        modifiedAt = LocalDateTime.now();
    }

    public List<FileSystemItem> getChildren() {
        return Collections.unmodifiableList(children);
    }

    @Override
    public long getSize() {
      return children.stream()
                .mapToLong(FileSystemItem::getSize)
                .sum();
    }

    @Override
    public FileType getType() {
        return FileType.DIRECTORY;
    }

    @Override
    public FileSystemItem copy(Directory newParent) {
       Directory copy = new Directory(name, newParent);
       children.forEach(child -> {
           copy.addItem(child);
       });

       return copy;
    }

    public List<FileSystemItem> search(String keyword){
        List<FileSystemItem> results = new ArrayList<>();

        for(FileSystemItem child : children){
            if(child.getName().toLowerCase().contains(keyword.toLowerCase())){
                results.add(child);
            }

            if(child instanceof Directory d){
                results.addAll(((Directory) child).search(keyword));
            }
        }

        return results;
    }
}
