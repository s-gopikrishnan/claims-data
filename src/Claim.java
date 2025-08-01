import java.util.Date;

public class Claim {

	private int claimId;
	private double billedAmt;
	private Date memberEligibilityBegin;
	private Date memberEligibilityEnd;
	private Date dateFrom;
	private Date dateTo;
	
	private Date serviceDate;
	private Date submissionDate;

	public int getClaimId() {
		return claimId;
	}

	public void setClaimId(int claimId) {
		this.claimId = claimId;
	}

	public double getBilledAmt() {
		return billedAmt;
	}

	public void setBilledAmt(double billedAmt) {
		this.billedAmt = billedAmt;
	}

	public Date getMemberEligibilityBegin() {
		return memberEligibilityBegin;
	}

	public void setMemberEligibilityBegin(Date memberEligibilityBegin) {
		this.memberEligibilityBegin = memberEligibilityBegin;
	}

	public Date getMemberEligibilityEnd() {
		return memberEligibilityEnd;
	}

	public void setMemberEligibilityEnd(Date memberEligibilityEnd) {
		this.memberEligibilityEnd = memberEligibilityEnd;
	}

	public Date getDateFrom() {
		return dateFrom;
	}

	public void setDateFrom(Date dateFrom) {
		this.dateFrom = dateFrom;
	}

	public Date getDateTo() {
		return dateTo;
	}

	public void setDateTo(Date dateTo) {
		this.dateTo = dateTo;
	}

	public Date getServiceDate() {
		return serviceDate;
	}

	public void setServiceDate(Date serviceDate) {
		this.serviceDate = serviceDate;
	}

	public Date getSubmissionDate() {
		return submissionDate;
	}

	public void setSubmissionDate(Date submissionDate) {
		this.submissionDate = submissionDate;
	}

}
