package com.disha.model;

import javax.persistence.Entity;
import javax.persistence.Id;

import org.springframework.stereotype.Component;

@Entity
@Component
public class IssueRaw 
{
	@Id
	private int iId;
	private int rId;
	private String rName;
	@Override
	public String toString() {
		return "IssueRaw [iId=" + iId + ", rId=" + rId + ", rName=" + rName + ", iName=" + iName + ", iQuantity="
				+ iQuantity + ", iDate=" + iDate + ", iTime=" + iTime + "]";
	}
	public IssueRaw(int iId, int rId, String rName, String iName, float iQuantity, String iDate, String iTime) {
		super();
		this.iId = iId;
		this.rId = rId;
		this.rName = rName;
		this.iName = iName;
		this.iQuantity = iQuantity;
		this.iDate = iDate;
		this.iTime = iTime;
	}
	public IssueRaw() {
		super();
		// TODO Auto-generated constructor stub
	}
	private String iName;
	private float iQuantity;
	private String iDate;
	private String iTime;
	public int getiId() {
		return iId;
	}
	public void setiId(int iId) {
		this.iId = iId;
	}
	public int getrId() {
		return rId;
	}
	public void setrId(int rId) {
		this.rId = rId;
	}
	public String getrName() {
		return rName;
	}
	public void setrName(String rName) {
		this.rName = rName;
	}
	public String getiName() {
		return iName;
	}
	public void setiName(String iName) {
		this.iName = iName;
	}
	public float getiQuantity() {
		return iQuantity;
	}
	public void setiQuantity(float iQuantity) {
		this.iQuantity = iQuantity;
	}
	public String getiDate() {
		return iDate;
	}
	public void setiDate(String iDate) {
		this.iDate = iDate;
	}
	public String getiTime() {
		return iTime;
	}
	public void setiTime(String iTime) {
		this.iTime = iTime;
	}
}
