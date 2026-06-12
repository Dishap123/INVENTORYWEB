package com.disha.dao;

import java.util.List;

import javax.persistence.Entity;
import javax.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.orm.hibernate5.HibernateTemplate;
import org.springframework.stereotype.Component;

import com.disha.model.RawMaterial;

@Entity
@Component
public class RawMaterialDao 
{
	@Autowired
	private HibernateTemplate hibernateTemplate;

	public HibernateTemplate getHibernateTemplate() {
		return hibernateTemplate;
	}

	public void setHibernateTemplate(HibernateTemplate hibernateTemplate) {
		this.hibernateTemplate = hibernateTemplate;
	}

	public RawMaterialDao() {
		super();
		// TODO Auto-generated constructor stub
	}

	public RawMaterialDao(HibernateTemplate hibernateTemplate) {
		super();
		this.hibernateTemplate = hibernateTemplate;
	}
	
	@Transactional
	public int addRawMaterial(RawMaterial rawMaterial) 
	{
		int i = (Integer) this.hibernateTemplate.save(rawMaterial);
		return i;
	}
	
	@Transactional
	public List<RawMaterial> getAllRawMaterial() 
	{
		List<RawMaterial> rawMaterial = this.hibernateTemplate.loadAll(RawMaterial.class);
		return rawMaterial;
		
	}

	@Transactional
	public void deleteAccount(int id) 
	{
		RawMaterial rawMaterial = hibernateTemplate.get(RawMaterial.class, id);
		hibernateTemplate.delete(rawMaterial);
		
	}

	@Transactional
	public RawMaterial getOneRawMaterial(int rId) 
	{
		RawMaterial rawMaterial=hibernateTemplate.get(RawMaterial.class,rId);
		return rawMaterial;
	}

	@Transactional
	public int updateRawMaterial(RawMaterial rawMaterial)
	{
		hibernateTemplate.update(rawMaterial);
		return 0;
		
	}
	
	

}
