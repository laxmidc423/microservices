package com.example.training.hr;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.json.Json;
import jakarta.json.JsonObject;

@Path("/greet")
@ApplicationScoped
public class GreetingResource {

    /**
     * GET /greet
     * Returns {"message":"Hello World!"}
     */
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public JsonObject greetDefault() {
        return createMessageJson("World");
    }

    /**
     * GET /greet/{name}
     * Returns {"message":"Hello {name}!"}
     */
    @GET
    @Path("/{name}")
    @Produces(MediaType.APPLICATION_JSON)
    public JsonObject greetWithName(@PathParam("name") String name) {
        return createMessageJson(name);
    }

    /**
     * Helper to build the JSON response.
     */
    private JsonObject createMessageJson(String who) {
        String message = String.format("Hello %s!", who);
        return Json.createObjectBuilder()
                   .add("message", message)
                   .build();
    }
}

