package com.disha.model;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;

import org.springframework.stereotype.Component;

@Entity
@Component
public class ProcessedMaterial 
{
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private int pId;
	private String pName;
	private float pQuantity;
	private float pUnit;
	private float pCPU;
	public ProcessedMaterial() {
		super();
		// TODO Auto-generated constructor stub
	}
	public ProcessedMaterial(int pId, String pName, float pQuantity, float pUnit, float pCPU) {
		super();
		this.pId = pId;
		this.pName = pName;
		this.pQuantity = pQuantity;
		this.pUnit = pUnit;
		this.pCPU = pCPU;
	}
	@Override
	public String toString() {
		return "ProcessedMaterial [pId=" + pId + ", pName=" + pName + ", pQuantity=" + pQuantity + ", pUnit=" + pUnit
				+ ", pCPU=" + pCPU + "]";
	}
	public int getpId() {
		return pId;
	}
	public void setpId(int pId) {
		this.pId = pId;
	}
	public String getpName() {
		return pName;
	}
	public void setpName(String pName) {
		this.pName = pName;
	}
	public float getpQuantity() {
		return pQuantity;
	}
	public void setpQuantity(float pQuantity) {
		this.pQuantity = pQuantity;
	}
	public float getpUnit() {
		return pUnit;
	}
	public void setpUnit(float pUnit) {
		this.pUnit = pUnit;
	}
	public float getpCPU() {
		return pCPU;
	}
	public void setpCPU(float pCPU) {
		this.pCPU = pCPU;
	}
	
}
