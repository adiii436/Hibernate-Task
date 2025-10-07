
package com.entity;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;

@Entity
public class Gangster {

	@Id
	private int id;

	private String name;

	@ManyToMany(cascade = CascadeType.ALL)
	@JoinTable(name = "gangster_police", joinColumns = @JoinColumn(name = "gang_id"), inverseJoinColumns = @JoinColumn(name = "p_id"))
	private List<Police> Police;

	public Gangster() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Gangster(int id, String name, List<Police> Police) {
		super();
		this.id = id;
		this.name = name;
		this.Police = Police;
	}

	public int getid() {
		return id;
	}

	public void setGang_id(int gang_id) {
		this.id = gang_id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public List<Police> getPolice() {
		return Police;
	}

	public void setPolice(List<Police> police) {
		this.Police = police;
	}

	@Override
	public String toString() {
		return "Gangster [id=" + id + ", name=" + name + ", police=" + Police + "]";
	}

	
	

	

}
