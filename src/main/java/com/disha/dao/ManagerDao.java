package com.disha.dao;

import javax.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.orm.hibernate5.HibernateTemplate;
import org.springframework.stereotype.Component;

import com.disha.model.IssueRaw;
import com.disha.model.Manager;
import com.disha.model.RawMaterial;

@Component
public class ManagerDao 
{
	@Autowired
	private HibernateTemplate hibernateTemplate;
	
	
	@Transactional
	public String adminManager(Manager manager)
	{
		String i = (String) hibernateTemplate.save(manager);
		return i;
		
	}
	
	@Transactional
	public Manager getManager(String email)
	{
		Manager manager = hibernateTemplate.get(Manager.class,email);
		return null;
		
	}
	
	public HibernateTemplate getHibernateTemplate() {
		return hibernateTemplate;
	}

	public void setHibernateTemplate(HibernateTemplate hibernateTemplate) {
		this.hibernateTemplate = hibernateTemplate;
	}

	public ManagerDao() {
		super();
		// TODO Auto-generated constructor stub
	}

	public ManagerDao(HibernateTemplate hibernateTemplate) {
		super();
		this.hibernateTemplate = hibernateTemplate;
	}

	@Transactional
	public int insertIssue(IssueRaw issueRaw) 
	{
		int i=(Integer)hibernateTemplate.save(issueRaw);
		
		return i;
	}

	@Transactional
	public RawMaterial viewOneRaw(int id) 
	{
		return (RawMaterial) this.hibernateTemplate.get(RawMaterial.class, id);
	}

	@Transactional
	public void updateRaw(RawMaterial raw) 
	{
		hibernateTemplate.update(raw);
		
	}
	
	
	

}
