  import java.util.ArrayList;
import java.util.Date;
    
public abstract class Message {
	private String sender;
    private String content;
    private Date sendDate;
    
   	public Message(String sender, String content, Date sendDate) {
   	 setSender(sender);
   	setContent(content);     
   	setSendDate(sendDate);  }
		
    public String getSender() {
        return sender;  }

    public String getContent() {
        return content; }

    public Date getSendDate() {
        return sendDate; }
	
    
    public void setSender(String sender) {
        if (sender == null || sender.trim().isEmpty()) {
            throw new IllegalArgumentException("Sender name cannot be empty");  }
        this.sender = sender;
    }

    public void setContent(String content) {
        if (content == null || content.trim().isEmpty()) {
            throw new IllegalArgumentException("Message content cannot be empty");   }
        this.content = content;
    }

    public void setSendDate(Date sendDate) {
        if (sendDate == null) {
            throw new IllegalArgumentException("sendDate cannot be null");    }
        this.sendDate = sendDate;
    }    
    
    public Message(String sender, String content) {
    	 setSender(sender);
    	 setContent(content); 
        this.sendDate = new Date();  }
    
       
    @Override
    public String toString() {
        return "Sender: " + sender + " | Date: " + sendDate + " | Content: " + content;
    }
    
    public boolean find(ArrayList<String> words) {
        if (words == null || words.isEmpty()) return false;
        String lowerContent = content.toLowerCase();
        for (String word : words) {
            if (word != null && lowerContent.contains(word.toLowerCase()))
            return true;
        }
        return false;
    }

    public int wordCount() {
        if (content == null || content.trim().isEmpty())
         return 0;     
        return content.trim().split("\\s+").length;
    }
    
    public abstract String generatePreview();
}
