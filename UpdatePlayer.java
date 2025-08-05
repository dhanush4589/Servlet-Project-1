package com.dcl.pms.controller;

import java.io.IOException;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import com.dcl.pms.dao.PlayerDao;
import com.dcl.pms.model.Player;

@WebServlet("/update-player")
public class UpdatePlayer extends HttpServlet{
	
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		int id=Integer.parseInt(req.getParameter("id"));
		String title = req.getParameter("title");
		int age = Integer.parseInt(req.getParameter("age"));
		Long salary = Long.parseLong(req.getParameter("salary"));
		String team = req.getParameter("team");
		String nationality = req.getParameter("nationality");
		
		Player p = new Player();
		p.setId(id);
		p.setTitle(title);
		p.setAge(age);
		p.setSalary(salary);
		p.setTeam(team);
		p.setNationality(nationality);
		
		PlayerDao.update(p);
		
		resp.sendRedirect("display-all-players");
		
		
	}
		 
	

}