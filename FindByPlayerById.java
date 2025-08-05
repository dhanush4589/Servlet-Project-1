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

@WebServlet("/find-by-id")
public class FindByPlayerById extends HttpServlet{
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		int id = Integer.parseInt(req.getParameter("playerId"));
		
		Player player = PlayerDao.findPlayerById(id); 
		
		req.setAttribute("player", player);
		req.getRequestDispatcher("updateplayers.jsp")
		.forward(req, resp);
	}

}