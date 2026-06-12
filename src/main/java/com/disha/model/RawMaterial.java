package com.disha.model;

import javax.annotation.Generated;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;

import org.springframework.stereotype.Component;

@Entity
@Component
public class RawMaterial 
{
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private int rId;
	private String rName;
	private float rQuantity;
	private float rUnit;
	private float rCPU;
	@Override
	public String toString() {
		return "RawMaterial [rId=" + rId + ", rName=" + rName + ", rQuantity=" + rQuantity + ", rUnit=" + rUnit
				+ ", rCPU=" + rCPU + "]";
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
	public float getrQuantity() {
		return rQuantity;
	}
	public void setrQuantity(float rQuantity) {
		this.rQuantity = rQuantity;
	}
	public RawMaterial() {
		super();
		// TODO Auto-generated constructor stub
	}
	public RawMaterial(int rId, String rName, float rQuantity, float rUnit, float rCPU) {
		super();
		this.rId = rId;
		this.rName = rName;
		this.rQuantity = rQuantity;
		this.rUnit = rUnit;
		this.rCPU = rCPU;
	}
	public float getrUnit() {
		return rUnit;
	}
	public void setrUnit(float rUnit) {
		this.rUnit = rUnit;
	}
	public float getrCPU() {
		return rCPU;
	}
	public void setrCPU(float rCPU) {
		this.rCPU = rCPU;
	}

}
