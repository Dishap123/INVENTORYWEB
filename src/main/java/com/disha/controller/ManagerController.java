package com.disha.controller;


import java.util.List;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;


import com.disha.dao.ManagerDao;
import com.disha.dao.ProcessedMaterialDao;
import com.disha.dao.RawMaterialDao;
import com.disha.model.IssueRaw;
import com.disha.model.Manager;
import com.disha.model.ProcessedMaterial;
import com.disha.model.RawMaterial;

import net.bytebuddy.agent.builder.AgentBuilder.RawMatcher;

@Controller
public class ManagerController 
{
	@Autowired
	Manager manager;
	@Autowired
	ManagerDao managerDao;
	@Autowired
	RawMaterial rawMaterial;
	@Autowired
	RawMaterialDao rawMaterialDao;
	@Autowired
	ProcessedMaterial processedMaterial;
	@Autowired
	ProcessedMaterialDao processedMaterialDao;
	@Autowired
	IssueRaw issueRaw;
	
	
	
	@RequestMapping("/")
	public String openIndexPage()
	{
		return "index";
	}
	
	@RequestMapping(path="/loginAdmin",method=RequestMethod.POST)
	public String AdminManager(HttpServletRequest request, Model model)
	{
		String aemail = request.getParameter("email");
		String apass = request.getParameter("password");
		
		System.out.println(aemail);
		System.out.println(apass);
		
		if(aemail.equals("admin@gmail.com")&& apass.equals("admin"))
		{
		
			return "welcome";
		}
		else
		{
			return "index";
		}
		
	}
	
	@RequestMapping("/add")
	public String openAddRawMaterialPage()
	{
		return "addRawMaterial";
	}
	
	@RequestMapping(path="/addRawMaterial",method=RequestMethod.POST)
	public String addNewAcc(@ModelAttribute RawMaterial rawMaterial, HttpServletRequest request)
	{
		System.out.println(rawMaterial);
		int i = rawMaterialDao.addRawMaterial(rawMaterial);
		return "welcome";
		
	}
	
	@RequestMapping("/view")
	public String openViewRawMaterialPage(Model model)
	{
		List<RawMaterial> rawMaterial = rawMaterialDao.getAllRawMaterial();
		model.addAttribute("rawMaterialList",rawMaterial);
		return "viewRawMaterial";
	}
	
	@RequestMapping(path="/deleteRaw",method=RequestMethod.GET)
	public String opendeleteRawMaterial(HttpServletRequest request)
	{
		int i = Integer.parseInt(request.getParameter("id"));
		rawMaterialDao.deleteAccount(i);
		return "redirect://view";
	}
	
	@RequestMapping("/update")
	public String openUpdateRawMaterial()
	{
		return "updateRawMaterial";
	}
	
	@RequestMapping(path="/updateRaw" ,method=RequestMethod.POST)
	public String UpdateRawMaterial(HttpServletRequest request,Model model)
	{
		int rId=Integer.parseInt(request.getParameter("rId"));
		float rQuantity= Float.parseFloat(request.getParameter("rQuantity"));
		RawMaterial rawMaterial = rawMaterialDao.getOneRawMaterial(rId);
		if(rawMaterial!=null)
		{
			rawMaterial.setrQuantity(rQuantity);
			rawMaterialDao.updateRawMaterial(rawMaterial);
			return "redirect://view";
		}
		else
		{
			return "error";
		}
	}
	
	@RequestMapping("/process")
	public String openAddProcessedMaterialPage()
	{
		return "addProcessedMaterial";
	}
	
	@RequestMapping(path="/addProcessedMaterial",method=RequestMethod.POST)
	public String addNewAcc(@ModelAttribute ProcessedMaterial processedMaterial, HttpServletRequest request)
	{
		System.out.println(rawMaterial);
		int i = processedMaterialDao.addProcessedMaterial(processedMaterial);
		return "welcome";
		
	}
	
	
	@RequestMapping("/viewprocess")
	public String openViewProcessedMaterialPage(Model model)
	{
		List<ProcessedMaterial> processedMaterial = processedMaterialDao.getAllProcessedMaterial();
		model.addAttribute("processedMaterialList",processedMaterial);
		return "viewProcessedMaterial";
	}
	
	@RequestMapping(path="/deleteProcessed",method=RequestMethod.GET)
	public String opendeleteProcessedMaterial(HttpServletRequest request)
	{
		int i = Integer.parseInt(request.getParameter("id"));
		processedMaterialDao.deleteAccount(i);
		return "redirect://viewprocess";
	}
	
	@RequestMapping("/updateprocess")
	public String openUpdateProcessMaterial()
	{
		return "updateProcessedMaterial";
	}
	
	@RequestMapping(path="/updateProcessed" ,method=RequestMethod.POST)
	public String UpdateProcessedMaterial(HttpServletRequest request,Model model)
	{
		int pId=Integer.parseInt(request.getParameter("pId"));
		float pQuantity= Float.parseFloat(request.getParameter("pQuantity"));
		ProcessedMaterial processedMaterial = processedMaterialDao.getOneProcessedMaterial(pId);
		if(processedMaterial!=null)
		{
			processedMaterial.setpQuantity(pQuantity);
			processedMaterialDao.updateProcessedMaterial(processedMaterial);
			return "redirect://viewprocess";
		}
		else
		{
			return "error";
		}
	}
	
	@RequestMapping("/issueRaw")
	public String openIssueRawMaterial()
	{
		return "addIssueRaw";
	}
	
	@RequestMapping(path="/addIssueRawMaterial",method=RequestMethod.POST)
	public String IssueRawPage(@ModelAttribute IssueRaw issueRaw,HttpServletRequest request )
	{
		int i=(int)managerDao.insertIssue(issueRaw);
		if(i>0)
		{
			float quantity =Float.parseFloat(request.getParameter("rQuantity"));
			int id =Integer.parseInt(request.getParameter("rId"));
			RawMaterial raw=managerDao.viewOneRaw(id);
			float iQuantity=raw.getrQuantity();
			if(quantity!=0 && quantity>0 && quantity<=iQuantity)
			{
				iQuantity=iQuantity-quantity;
				raw.setrQuantity(iQuantity);
				managerDao.updateRaw(raw);
				return "welcome";
			}
			else
			{
				return "error";
			}
			
		}
		return "welcome";
	}
	
	
	

}




