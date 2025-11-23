
public class DisasterAlert extends Message {

	public DisasterAlert(String sender, String content) throws AlertException {
        super(sender, content);
        if (!"911".equals(sender)) {
            throw new AlertException("Sender must be '911' for DisasterAlert");}
    }

    public DisasterAlert(String content) {
        super("911", content);
    }

    @Override
    public String generatePreview() {
        return "[DisasterAlert] From: " + getSender();
    }

    @Override
    public String toString() {
        return "[DisasterAlert] " + super.toString();
    }
}


