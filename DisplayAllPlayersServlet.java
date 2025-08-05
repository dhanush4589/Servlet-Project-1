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

@WebServlet("/display-all-players")
public class DisplayAllPlayersServlet extends HttpServlet {
	
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		List<Player> players = PlayerDao.findAllPlayers();
		
		req.setAttribute("playerList", players);
		req.getRequestDispatcher("displayplayers.jsp")
		.forward(req, resp);
		
	}

}