package com.example.demo.dao;

import java.util.List;

import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.example.demo.models.*;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;


@Repository
public class MOperacionesImplements implements IMOperacionDAO {

	@PersistenceContext
	private EntityManager em;
	
	@SuppressWarnings("unchecked")
	@Transactional(readOnly=true)
	@Override
	public List<MOperaciones>findAll(){
		return em.createQuery("from MOperaciones").getResultList();
		
	}

	@Override
	@Transactional
	public void save(MOperaciones mOperaciones) {
		em.persist(mOperaciones);
		
	}

	@Override
	@Transactional
	public void saveEdit(MOperaciones moperaciones) {
		if(moperaciones.getmIdOperacion()>0) {
			em.merge(moperaciones);
		}else {
			em.persist(moperaciones);
		}
		
	}

	@Override
	public MOperaciones findOne(long id) {
		// TODO Auto-generated method stub
		return em.find(MOperaciones.class, id);
	}

	@Override
	@Transactional
	public void delete(long id) {
		// TODO Auto-generated method stub
		em.remove(findOne(id));
		
	}
	
}
