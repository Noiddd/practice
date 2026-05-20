package com.practice;

import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.inject.Inject;

@Path("/person")
public class PersonResource {
    @Inject
    PersonService personService;

    // Record for the JSON response shape
    public record PersonResponse(String name, int age, String message) {}

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public PersonResponse getPerson(
        @QueryParam("name") String name,
        @QueryParam("age") int age
    ) {
        String message = personService.buildMessage(age);
        return new PersonResponse(name, age, message);
    }

    // Shape of the incoming JSON body
    public record CreatePersonRequest(String name, int age) {}

    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public PersonResponse createPerson(CreatePersonRequest body) {
        String message = "Created: " + body.name();   // .name() not .name — records use method syntax
        return new PersonResponse(body.name(), body.age(), message);
    }
}
