package low_level_design_patterns.compositeDesignPattern.file.composite;

import low_level_design_patterns.compositeDesignPattern.file.enums.FileType;
import low_level_design_patterns.compositeDesignPattern.file.enums.Permission;
import low_level_design_patterns.compositeDesignPattern.file.model.Directory;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

public abstract class FileSystemItem {
    protected String itemId;
    protected String name;
    protected Directory parent;
    protected LocalDateTime createdAt;
    protected LocalDateTime modifiedAt;
    protected Set<Permission> permissions;

    public FileSystemItem(String name, Directory parent){
        itemId = UUID.randomUUID().toString();
        this.name = name;
        this.parent = parent;
        this.createdAt = LocalDateTime.now();
        this.modifiedAt = LocalDateTime.now();
        this.permissions = Set.of(Permission.READ,Permission.WRITE);
    }

    public abstract long getSize();
    public abstract FileType getType();
    public abstract FileSystemItem copy(Directory newParent);

    public String getName() {
        return name;
    }

    public String getItemId() {
        return itemId;
    }

    public Directory getParent() {
        return parent;
    }

    public void setParent(Directory parent) {
        this.parent = parent;
    }

    public void rename(String rName){
        this.name = rName;
        this.modifiedAt = LocalDateTime.now();
    }

    public String getPath(){
        if(parent == null)
            return "/" + name;
        String parentPath = parent.getPath();
        return parentPath.equals("/")
                ? "/" + name
                : parentPath + "/" + name;

    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public LocalDateTime getModifiedAt() {
        return modifiedAt;
    }
}
