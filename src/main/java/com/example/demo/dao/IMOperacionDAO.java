package com.example.demo.dao;

import java.util.List;

import com.example.demo.models.MOperaciones;






public interface IMOperacionDAO {
		public List<MOperaciones>findAll();
		public void save(MOperaciones moperaciones);
		public void saveEdit(MOperaciones moperaciones);
		public MOperaciones findOne(long id);
		public void delete(long id);
		
}
