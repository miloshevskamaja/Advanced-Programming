package aud7.file;

public class FileNameExistsException extends Exception{
    public FileNameExistsException(String fileName, String fileName2) {
        super(String.format("There is already a file named %s in the folder %s",fileName,fileName2));
    }
}
