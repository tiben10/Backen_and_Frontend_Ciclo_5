package com.example.demo.controllers;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.example.demo.models.Cargo;
import com.example.demo.models.Ejecuciones;
import com.example.demo.models.Usuario;
@Controller
public class IndexController {
 //@GetMapping({"/index","/","/home"})
	@GetMapping({"/index"})
 public String index(Model model)
 {
	 model.addAttribute("Titulo","Hola Spring Framework");
	 return "index";
 }
@RequestMapping("/cargo")
public String cargo(Model model) {
	
	List<Cargo>cargos=new ArrayList<>();
	
	Cargo cargo=new Cargo(1,"Gerente General","E001",10000);
	Cargo cargo1=new Cargo(2,"Gerente de Operaciones","E002",9000);
	Cargo cargo2=new Cargo(3,"Gerente de Administracion","E003",8000);
	Cargo cargo3=new Cargo(4,"Jefe de Contabilidad","E004",5000);
	Cargo cargo4=new Cargo(5,"Jefe de Tesoreria","E005",5000);
	cargos.add(cargo);
	cargos.add(cargo1);
	cargos.add(cargo2);
	cargos.add(cargo3);
	cargos.add(cargo4);
	model.addAttribute("cargos",cargos);
	return "cargo";
}

@RequestMapping("/usuario")
public String usuario(Model model) {
	List<Usuario>usuarios=new ArrayList<>();
	
	
	Usuario usuario=new Usuario(1,"Carlos Alberto","Torres Lopez","42563646","S","M","Av. Mariano Melgar");
	Usuario usuario1=new Usuario(2,"Luisa Ana","Ramirez lupe","42563646","F","M","Av. Miraflores");
	Usuario usuario2=new Usuario(3,"Julio Cesar","Andres Ipanaque","42563646","S","M","Av. Santa Isolina");
	Usuario usuario3=new Usuario(4,"Antonio Luis","More Torres","42563646","S","M","Av. Las Casualinas");
	Usuario usuario4=new Usuario(5,"Alonso Luis","Tafur Perez","42563646","S","M","Av. Las Camelias");
	usuarios.add(usuario);
	usuarios.add(usuario1);
	usuarios.add(usuario2);
	usuarios.add(usuario3);
	usuarios.add(usuario4);
	model.addAttribute("usuarios",usuarios);
	return "usuario";
	
}
@RequestMapping("/ejecuciones")
public String ejecuciones(Model model) {
	Ejecuciones ejecuciones=new Ejecuciones();
	ejecuciones.setIdEjecuciones(1);
	ejecuciones.setCodigo("E001");
	ejecuciones.setDescripcion("Fabricacion de Tijerales");
	ejecuciones.setCantidad(1);
	ejecuciones.setCosto(50000);
	ejecuciones.setImporte(50000);
	ejecuciones.setIgv(9000);
	ejecuciones.setTotal(59000);
	return "ejecuciones";
}
}
