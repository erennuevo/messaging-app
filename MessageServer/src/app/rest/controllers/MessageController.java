package app.rest.controllers;

import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;

import app.components.Message;
import app.entities.Quote;

@Path("/messageServer")
public class MessageController {
	
	Logger logger = LoggerFactory.getLogger(MessageController.class);
	
	@Autowired
	private Message msgComponent;

	@POST
    @Path("/getQuote")
	@Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Quote getQuote(QuoteDto parameterObject) 
	{
		Quote q = msgComponent.selectQuote(parameterObject.getCategory(), parameterObject.getMessage());
		return q;
    }
}