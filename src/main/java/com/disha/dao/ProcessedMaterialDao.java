package com.disha.dao;

import java.util.List;

import javax.persistence.Entity;
import javax.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.orm.hibernate5.HibernateTemplate;
import org.springframework.stereotype.Component;

import com.disha.model.ProcessedMaterial;
import com.disha.model.RawMaterial;

@Entity
@Component
public class ProcessedMaterialDao 
{
	@Autowired
	private HibernateTemplate hibernateTemplate;

	public HibernateTemplate getHibernateTemplate() {
		return hibernateTemplate;
	}

	public void setHibernateTemplate(HibernateTemplate hibernateTemplate) {
		this.hibernateTemplate = hibernateTemplate;
	}

	public ProcessedMaterialDao() {
		super();
		// TODO Auto-generated constructor stub
	}

	public ProcessedMaterialDao(HibernateTemplate hibernateTemplate) {
		super();
		this.hibernateTemplate = hibernateTemplate;
	}
	
	@Transactional
	public int addProcessedMaterial(ProcessedMaterial processedMaterial) 
	{
		int i = (Integer) this.hibernateTemplate.save(processedMaterial);
		return i;
	}
	
	@Transactional
	public List<ProcessedMaterial> getAllProcessedMaterial() 
	{
		List<ProcessedMaterial> processedMaterial = this.hibernateTemplate.loadAll(ProcessedMaterial.class);
		return processedMaterial;
		
	}

	@Transactional
	public void deleteAccount(int id) 
	{
		ProcessedMaterial processedMaterial = hibernateTemplate.get(ProcessedMaterial.class, id);
		hibernateTemplate.delete(processedMaterial);
		
		
	}
	
	@Transactional
	public ProcessedMaterial getOneProcessedMaterial(int pId) 
	{
		ProcessedMaterial processedMaterial=hibernateTemplate.get(ProcessedMaterial.class,pId);
		return processedMaterial;
	}
	
	
	@Transactional
	public int updateProcessedMaterial(ProcessedMaterial processedMaterial) 
	{
		hibernateTemplate.update(processedMaterial);
		return 0;
		
	}

}
