package com.test1;

public class BigIDDataAsset {
	private long assetId;
	private String assetName;
	private String assetType;
	private String dataSourceName;
	private String sourceSystem;
	private String domainName;
	private String ownerName;
	private String sensitivityCategory;
	private String classificationTag;
	private String policyName;
	private String riskScore;
	private String retentionCategory;
	private String lastScannedDate;

	public BigIDDataAsset() {

	}

	public BigIDDataAsset(long assetId, String assetName, String assetType, String dataSourceName, String sourceSystem,
			String domainName, String ownerName, String sensitivityCategory, String classificationTag,
			String policyName, String riskScore, String retentionCategory, String lastScannedDate) {
		super();
		this.assetId = assetId;
		this.assetName = assetName;
		this.assetType = assetType;
		this.dataSourceName = dataSourceName;
		this.sourceSystem = sourceSystem;
		this.domainName = domainName;
		this.ownerName = ownerName;
		this.sensitivityCategory = sensitivityCategory;
		this.classificationTag = classificationTag;
		this.policyName = policyName;
		this.riskScore = riskScore;
		this.retentionCategory = retentionCategory;
		this.lastScannedDate = lastScannedDate;
	}

	public long getAssetId() {
		return assetId;
	}

	public void setAssetId(long assetId) {
		this.assetId = assetId;
	}

	public String getAssetName() {
		return assetName;
	}

	public void setAssetName(String assetName) {
		this.assetName = assetName;
	}

	public String getAssetType() {
		return assetType;
	}

	public void setAssetType(String assetType) {
		this.assetType = assetType;
	}

	public String getDataSourceName() {
		return dataSourceName;
	}

	public void setDataSourceName(String dataSourceName) {
		this.dataSourceName = dataSourceName;
	}

	public String getSourceSystem() {
		return sourceSystem;
	}

	public void setSourceSystem(String sourceSystem) {
		this.sourceSystem = sourceSystem;
	}

	public String getDomainName() {
		return domainName;
	}

	public void setDomainName(String domainName) {
		this.domainName = domainName;
	}

	public String getOwnerName() {
		return ownerName;
	}

	public void setOwnerName(String ownerName) {
		this.ownerName = ownerName;
	}

	public String getSensitivityCategory() {
		return sensitivityCategory;
	}

	public void setSensitivityCategory(String sensitivityCategory) {
		this.sensitivityCategory = sensitivityCategory;
	}

	public String getClassificationTag() {
		return classificationTag;
	}

	public void setClassificationTag(String classificationTag) {
		this.classificationTag = classificationTag;
	}

	public String getPolicyName() {
		return policyName;
	}

	public void setPolicyName(String policyName) {
		this.policyName = policyName;
	}

	public String getRiskScore() {
		return riskScore;
	}

	public void setRiskScore(String riskScore) {
		this.riskScore = riskScore;
	}

	public String getRetentionCategory() {
		return retentionCategory;
	}

	public void setRetentionCategory(String retentionCategory) {
		this.retentionCategory = retentionCategory;
	}

	public String getLastScannedDate() {
		return lastScannedDate;
	}

	public void setLastScannedDate(String lastScannedDate) {
		this.lastScannedDate = lastScannedDate;
	}

}
