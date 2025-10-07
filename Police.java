package com.entity;

import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;

@Entity
public class Police {
	
	@Id
	private int p_id;
	
	private String policeName;
	
	@ManyToMany(mappedBy = "Police")
	private List<Gangster> Gangster;

	public Police(int p_id, String policeName, List<Gangster> Gangsters) {
		super();
		this.p_id = p_id;
		this.policeName = policeName;
		this.Gangster = Gangster;
	}

	public Police() {
		super();
		// TODO Auto-generated constructor stub
	}

	public int getP_id() {
		return p_id;
	}

	public void setP_id(int p_id) {
		this.p_id = p_id;
	}

	public String getPoliceName() {
		return policeName;
	}

	public void setPoliceName(String policeName) {
		this.policeName = policeName;
	}

	public List<Gangster> getGangsters() {
		return Gangster;
	}

	public void setGangsters(List<Gangster> gangsters) {
		this.Gangster = gangsters;
	}

	@Override
	public String toString() {
		return "Police [p_id=" + p_id + ", policeName=" + policeName + ", gangsters=" + Gangster + "]";
	}
	
	
	

}