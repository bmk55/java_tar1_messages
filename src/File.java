
public class File {
    private String fileName;
    private String fileType;
    private long fileSize;
	
    public File(String fileName, String fileType, long fileSize) {
        setFileName(fileName); 
        setFileType(fileType);
        this.fileSize = fileSize; 
        }
	
	
    public String getFileName() {
        return fileName;
    }

    public String getFileType() {
        return fileType;
    }

    public long getFileSize() {
        return fileSize;
    }
    

    public void setFileName(String fileName) {
        if (fileName == null || fileName.trim().isEmpty()) {
            throw new IllegalArgumentException("File name cannot be empty");
        }
        this.fileName = fileName;
    }

    public void setFileType(String fileType) {
        if (fileType == null || fileType.trim().isEmpty()) {
            throw new IllegalArgumentException("File type cannot be empty");
        }
        this.fileType = fileType;
    }
    

    public void setFileSize(long fileSize) {
        this.fileSize = fileSize;
    }
    
	
    @Override
    public String toString() {
        return "File{" + "fileName='" + fileName + '\'' +  ", fileType='" + fileType + '\'' +  ", fileSize=" + fileSize + '}';
    }
	
	
	
}
