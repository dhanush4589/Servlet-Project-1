package com.dcl.pms.dao;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;
import javax.persistence.Query;

import com.dcl.pms.model.Player;

public class PlayerDao {

	static EntityManagerFactory emf = Persistence.createEntityManagerFactory("mysql-config");

	public static void addplayer(Player player) {

		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();

		et.begin();

		em.persist(player);

		et.commit();
		em.close();

	}

	public static List<Player> findAllPlayers() {

		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();

		et.begin();

		Query query = em.createQuery("From Player ");

		List<Player> players = query.getResultList();

		et.commit();
		em.close();

		return players;
	}

	public static Player findPlayerById(int id) {
		// TODO Auto-generated method stub

		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();

		et.begin();

		Player player = em.find(Player.class, id);

		et.commit();
		em.close();

		return player;
	}

	public static void update(Player p) {
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();

		et.begin();

		em.merge(p);

		et.commit();
		em.close();
		
	}

	public static Player delete(int id) {
		// TODO Auto-generated method stub
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();

		et.begin();

		Player player = em.find(Player.class, id);
		
		em.remove(player);

		et.commit();
		em.close();

		return player;
		
		
	}
}