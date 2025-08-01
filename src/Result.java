import java.util.ArrayList;

public class Result {
	private String claimStatus;
	private ArrayList<String> messages;

	public String getClaimStatus() {
		return claimStatus;
	}

	public void setClaimStatus(String claimStatus) {
		this.claimStatus = claimStatus;
	}

	public ArrayList<String> getMessages() {
		return messages;
	}

	public void setMessages(ArrayList<String> messages) {
		this.messages = messages;
	}

	public Result() {
		this.claimStatus = "Rejected";
		this.messages = new ArrayList<String>();
	}

	public void addToMessages(String msg) {
		this.messages.add(msg);
	}
	
	public Result createResult() {
		return new Result();
	}
}
