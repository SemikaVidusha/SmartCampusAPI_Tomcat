package com.semika.smartcampusapi.resources;

import com.semika.smartcampusapi.models.Room;
import com.semika.smartcampusapi.services.RoomService;
import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import java.util.List;

@Path("/rooms")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class RoomResource {

    private RoomService roomService = new RoomService();

    @GET
    public List<Room> getRooms() {
        return roomService.getAllRooms();
    }

    @POST
    public Response addRoom(Room room) {
        Room created = roomService.addRoom(room);
        return Response.status(Response.Status.CREATED).entity(created).build();
    }

    @GET
    @Path("/{id}")
    public Response getRoom(@PathParam("id") String id) {
        Room room = roomService.getRoom(id);
        if (room == null) {
            return Response.status(Response.Status.NOT_FOUND)
                    .entity("{\"message\":\"Room not found\"}")
                    .build();
        }
        return Response.ok(room).build();
    }

    @DELETE
    @Path("/{id}")
    public Response deleteRoom(@PathParam("id") String id) {
        roomService.deleteRoom(id);
        return Response.ok("{\"message\":\"Room deleted successfully\"}").build();
    }
}
