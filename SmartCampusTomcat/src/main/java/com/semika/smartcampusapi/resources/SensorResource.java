package com.semika.smartcampusapi.resources;

import com.semika.smartcampusapi.models.Sensor;
import com.semika.smartcampusapi.services.SensorService;
import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import java.util.List;

@Path("/sensors")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class SensorResource {

    private SensorService sensorService = new SensorService();

    @POST
    public Response addSensor(Sensor sensor) {
        Sensor created = sensorService.addSensor(sensor);
        return Response.status(Response.Status.CREATED).entity(created).build();
    }

    @GET
    public List<Sensor> getSensors(@QueryParam("type") String type) {
        if (type != null && !type.isEmpty()) {
            return sensorService.getSensorsByType(type);
        }
        return sensorService.getAllSensors();
    }

    @Path("/{id}/readings")
    public SensorReadingResource getReadingResource(@PathParam("id") String id) {
        return new SensorReadingResource(id);
    }
}
