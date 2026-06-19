package low_level_design_patterns.compositeDesignPattern.file.model;

import low_level_design_patterns.compositeDesignPattern.file.composite.FileSystemItem;
import low_level_design_patterns.compositeDesignPattern.file.enums.FileType;
import low_level_design_patterns.compositeDesignPattern.file.enums.Permission;

import java.time.LocalDateTime;

public class File extends FileSystemItem {

    private String content;
    private String extension;


    public File(String name, Directory parent, String content) {
        super(name, parent);
        this.content = content != null ? content : "";
        this.extension = extractExtention(name);
    }

    private String extractExtention(String name) {
        int dot = name.lastIndexOf(".");
        return dot >= 0 ? name.substring(dot + 1) : "";
    }

    public String read(){
        if(!permissions.contains(Permission.READ))
            throw new RuntimeException("Don't have enough permissions " + name);

        return content;
    }

    public void write(String newContent){
        if(!permissions.contains(Permission.WRITE))
            throw new RuntimeException("Don't have enough permissions " + name);

        this.content = newContent;
        this.modifiedAt = LocalDateTime.now();
    }

    public void append(String text){
        this.content  += text;
        this.modifiedAt = LocalDateTime.now();
    }

    @Override
    public long getSize() {
        return content.getBytes().length;
    }

    @Override
    public FileType getType() {
        return FileType.FILE;
    }

    @Override
    public FileSystemItem copy(Directory newParent) {
        return new File(name,newParent,content);
    }

    public String getExtension() {
        return extension;
    }

    public String getContent() {
        return content;
    }
}
