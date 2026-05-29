package com.sai.demoAPI;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlRootElement;

@XmlAccessorType(XmlAccessType.FIELD) 

@XmlRootElement
public class vbitstudent {
    private int id;
    private String name;
    private int points;
    
    public vbitstudent() {} 

    public int getId() {
    	return id;
    	}
    public void setId(int id) {
    	this.id = id;
    	}

    public String getName() {
    	return name;
    	}
    public void setName(String name) {
    	this.name = name;
    	}

    public int getPoints() {
    	return points; 
    	}
    public void setPoints(int points) {
    	this.points = points; 
    	}
	@Override
	public String toString() {
		return "vbitstudent [id=" + id + ", name=" + name + ", points=" + points + "]";
	}
}
