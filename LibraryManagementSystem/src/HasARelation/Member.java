package HasARelation;

public class Member {

	 private String memberID;
	    private String name;
	    private String email;

	    public Member() {
	        this.memberID = "Unknown";
	        this.name = "Unknown";
	        this.email = "Unknown";
	    }

	    public Member(String memberID, String name, String email) {
	        this.memberID = memberID;
	        this.name = name;
	        this.email = email;
	    }

	    public String getMemberID() {
	        return memberID;
	    }

	    public void setMemberID(String memberID) {
	        this.memberID = memberID;
	    }

	    public String getName() {
	        return name;
	    }

	    public void setName(String name) {
	        this.name = name;
	    }

	    public String getEmail() {
	        return email;
	    }

	    public void setEmail(String email) {
	        this.email = email;
	    }
	    
	    @Override
	    public String toString() {
	        return "Member ID: " + memberID +
	                ", Name: " + name +
	                ", Email: " + email;
	    }
}
