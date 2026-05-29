package com.sai.demoAPI;

import java.sql.SQLException;
import java.util.List;
import javax.ws.rs.Consumes;
import javax.ws.rs.DELETE;
import javax.ws.rs.GET;
import javax.ws.rs.POST;
import javax.ws.rs.PUT;
import javax.ws.rs.Path;
import javax.ws.rs.PathParam;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;

@Path("vbitstudent")
public class vbitstudentresource {

    studentrepository repo;

    public vbitstudentresource() {
        try {
            repo = new studentrepository(); 
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // GET all students
    // URL: GET /vbitstudent
    @GET
    @Produces({MediaType.APPLICATION_JSON, MediaType.APPLICATION_XML})
    public List<vbitstudent> getAllStudents() {
        return repo.getStudents();
    }

    // GET student by ID
    // URL: GET /vbitstudent/1
    @GET
    @Path("{id}")
    @Produces({MediaType.APPLICATION_JSON, MediaType.APPLICATION_XML})
    public vbitstudent getStudent(@PathParam("id") int id) {
        return repo.getStudent(id);
    }

    // POST add student
    // URL: POST /vbitstudent/addstudent
    @POST
    @Path("addstudent")
    @Consumes({MediaType.APPLICATION_JSON, MediaType.APPLICATION_XML}) 
    @Produces({MediaType.APPLICATION_JSON, MediaType.APPLICATION_XML}) 
    public vbitstudent createstu(vbitstudent t1) {
        repo.create(t1);
        return t1;
    }
    
    // PUT UPDATE student
    // URL: POST /vbitstudent/updatestudent
    @PUT
    @Path("updatestudent")
    @Consumes({MediaType.APPLICATION_JSON, MediaType.APPLICATION_XML}) 
    public vbitstudent update(vbitstudent t1) {
    	if(repo.getStudent(t1.getId()).getId()==0) {
    		repo.create(t1);
    	}else {
        repo.update(t1);
    	}
        return t1;
    }
    
    
    // DELETE delete student
    // URL: POST /vbitstudent/deletestudent/{id}
    @DELETE
    @Path("deletestudent/{id}")
    @Produces({MediaType.APPLICATION_JSON, MediaType.APPLICATION_XML})
    public vbitstudent delete(@PathParam("id")int id) {
    	vbitstudent t=repo.getStudent(id);
    	if(t.getId()!=0) {
    		repo.delete(t);    		
    	}
    	return t;
    	
    }
    
    
}