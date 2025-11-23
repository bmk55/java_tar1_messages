import java.util.ArrayList;
import java.util.Date;


public class EmailMessage extends Message implements IDigital {
    private String subject;
    private ArrayList<File> attachments;

    public EmailMessage(String sender, String content, Date sendDate, String subject, ArrayList<File> attachments) {
        super(sender, content, sendDate);
        setSubject(subject);
        if (attachments == null) {
            this.attachments = new ArrayList<>();
        } else {
            this.attachments = new ArrayList<>(attachments);
        }
    }

    public EmailMessage(String sender, String content, String subject) {
        super(sender, content);
        setSubject(subject);
        this.attachments = new ArrayList<>();
    }

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        if (subject == null || subject.trim().isEmpty()) {
            throw new IllegalArgumentException("Subject cannot be empty");
        }
        this.subject = subject;
    }

    public ArrayList<File> getAttachments() {
        return new ArrayList<>(attachments);
    }

    public void setAttachments(ArrayList<File> attachments) {
        if (attachments == null) {
            this.attachments = new ArrayList<>();
        } else {
            this.attachments = new ArrayList<>(attachments);
        }
    }

    public void addAttachment(File file) {
        if (file == null) throw new IllegalArgumentException("Attachment cannot be null");
        attachments.add(file);
    }

    public void removeAttachment(File file) throws AttachmentException {
        if (file == null) throw new IllegalArgumentException("Attachment cannot be null");

        boolean removedAny = attachments.removeIf(f -> f.equals(file));
        if (!removedAny) {
            throw new AttachmentException("Attachment not found: " + file.getFileName());
        }
    }

    @Override
    public String printCommunicationMethod() {
        return " Sent via Email Server";
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("[EmailMessage] ").append(super.toString()).append(" | Subject: ").append(subject);
        sb.append(" | Attachments: ");
        if (attachments.isEmpty()) sb.append("(none)");
        else {
            for (File f : attachments) {
                sb.append("\n  - ").append(f.toString());
            }
        }
        return sb.toString();
    }

    @Override
    public String generatePreview() {
        return String.format("[Email] Subject: %s | From: %s", subject, getSender());
    }
}
