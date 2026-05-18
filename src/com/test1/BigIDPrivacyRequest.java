package com.test1;

public class BigIDPrivacyRequest {
	private long requestId;
	private String requestType;
	private String requestSubjectId;
	private String requestSubjectName;
	private String requestChannel;
	private String receivedDate;
	private String dueDate;
	private String assignedTo;
	private String verificationStatus;
	private String fulfillmentStatus;
	private String relatedPolicyName;

	public BigIDPrivacyRequest() {

	}

	public BigIDPrivacyRequest(long requestId, String requestType, String requestSubjectId, String requestSubjectName,
			String requestChannel, String receivedDate, String dueDate, String assignedTo, String verificationStatus,
			String fulfillmentStatus, String relatedPolicyName) {
		super();
		this.requestId = requestId;
		this.requestType = requestType;
		this.requestSubjectId = requestSubjectId;
		this.requestSubjectName = requestSubjectName;
		this.requestChannel = requestChannel;
		this.receivedDate = receivedDate;
		this.dueDate = dueDate;
		this.assignedTo = assignedTo;
		this.verificationStatus = verificationStatus;
		this.fulfillmentStatus = fulfillmentStatus;
		this.relatedPolicyName = relatedPolicyName;
	}

	public long getRequestId() {
		return requestId;
	}

	public void setRequestId(long requestId) {
		this.requestId = requestId;
	}

	public String getRequestType() {
		return requestType;
	}

	public void setRequestType(String requestType) {
		this.requestType = requestType;
	}

	public String getRequestSubjectId() {
		return requestSubjectId;
	}

	public void setRequestSubjectId(String requestSubjectId) {
		this.requestSubjectId = requestSubjectId;
	}

	public String getRequestSubjectName() {
		return requestSubjectName;
	}

	public void setRequestSubjectName(String requestSubjectName) {
		this.requestSubjectName = requestSubjectName;
	}

	public String getRequestChannel() {
		return requestChannel;
	}

	public void setRequestChannel(String requestChannel) {
		this.requestChannel = requestChannel;
	}

	public String getReceivedDate() {
		return receivedDate;
	}

	public void setReceivedDate(String receivedDate) {
		this.receivedDate = receivedDate;
	}

	public String getDueDate() {
		return dueDate;
	}

	public void setDueDate(String dueDate) {
		this.dueDate = dueDate;
	}

	public String getAssignedTo() {
		return assignedTo;
	}

	public void setAssignedTo(String assignedTo) {
		this.assignedTo = assignedTo;
	}

	public String getVerificationStatus() {
		return verificationStatus;
	}

	public void setVerificationStatus(String verificationStatus) {
		this.verificationStatus = verificationStatus;
	}

	public String getFulfillmentStatus() {
		return fulfillmentStatus;
	}

	public void setFulfillmentStatus(String fulfillmentStatus) {
		this.fulfillmentStatus = fulfillmentStatus;
	}

	public String getRelatedPolicyName() {
		return relatedPolicyName;
	}

	public void setRelatedPolicyName(String relatedPolicyName) {
		this.relatedPolicyName = relatedPolicyName;
	}

}
