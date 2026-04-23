package com.semika.smartcampusapi;

import com.semika.smartcampusapi.exceptions.GlobalExceptionMapper;
import com.semika.smartcampusapi.exceptions.LinkedResourceNotFoundExceptionMapper;
import com.semika.smartcampusapi.exceptions.RoomNotEmptyExceptionMapper;
import com.semika.smartcampusapi.exceptions.SensorUnavailableExceptionMapper;
import com.semika.smartcampusapi.resources.DiscoveryResource;
import com.semika.smartcampusapi.resources.RoomResource;
import com.semika.smartcampusapi.resources.SensorResource;
import org.glassfish.jersey.jackson.JacksonFeature;
import org.glassfish.jersey.server.ResourceConfig;

import javax.ws.rs.ApplicationPath;

@ApplicationPath("/api/v1")
public class SmartCampusApplication extends ResourceConfig {

    public SmartCampusApplication() {
        register(DiscoveryResource.class);
        register(RoomResource.class);
        register(SensorResource.class);
        register(JacksonFeature.class);
        register(SensorUnavailableExceptionMapper.class);
        register(RoomNotEmptyExceptionMapper.class);
        register(LinkedResourceNotFoundExceptionMapper.class);
        register(GlobalExceptionMapper.class);
    }
}
