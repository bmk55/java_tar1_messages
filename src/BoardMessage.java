
import java.util.Date;



public class BoardMessage extends Message {
	
    public enum Priority { REGULAR, URGENT }

    private Priority priority;
    private String boardName;
    
    
    public Priority getPriority() {
        return priority;
    }
    public String getBoardName() {
        return boardName;
    }

    public BoardMessage(String sender, String content, Date sendDate, Priority priority, String boardName) {
        super(sender, content, sendDate);
        setPriority(priority);
        setBoardName(boardName);
    }

    public BoardMessage(String sender, String content, String boardName) {
        super(sender, content);
        this.priority = Priority.REGULAR;
        setBoardName(boardName);
    }
    
    public void setPriority(Priority priority) {
        if (priority == null) throw new IllegalArgumentException("Priority cannot be null");
        this.priority = priority;
    }

    public void setBoardName(String boardName) {
        if (boardName == null || boardName.trim().isEmpty())
            throw new IllegalArgumentException("Board name cannot be empty");
        this.boardName = boardName;
    }

    public void promotePriority() {
        if (priority == Priority.REGULAR) priority = Priority.URGENT;
    }

    @Override
    public String toString() {
        return String.format("[BoardMessage] %s | Board: %s | Priority: %s",
                super.toString(), boardName, priority);
    }

    @Override
    public String generatePreview() {
        String snippet = getContent().length() <= 15 ? getContent() : getContent().substring(0, 15) + "...";
        return String.format("[Board] %s: %s", getSender(), snippet);
    }
}
