package com.example.soap_service.endpoint;

import com.example.user_service.GetUserRequest;
import com.example.user_service.GetUserResponse;
import com.example.user_service.User;
import org.springframework.ws.server.endpoint.annotation.Endpoint;
import org.springframework.ws.server.endpoint.annotation.PayloadRoot;
import org.springframework.ws.server.endpoint.annotation.RequestPayload;
import org.springframework.ws.server.endpoint.annotation.ResponsePayload;

import javax.xml.datatype.DatatypeConfigurationException;
import javax.xml.datatype.DatatypeFactory;
import javax.xml.datatype.XMLGregorianCalendar;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.GregorianCalendar;

@Endpoint
public class UserEndpoint {

    private static final String NAMESPACE_URI = "http://example.com/user-service";

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "getUserRequest")
    @ResponsePayload
    public GetUserResponse getUser(@RequestPayload GetUserRequest request) {
        GetUserResponse response = new GetUserResponse();
        User user = new User();

        // Set the 4 parameters as requested
        user.setId(request.getUserId());
        user.setName("John Doe");
        user.setEmail("john.doe@example.com");

        // Set DateTime parameter
        try {
            LocalDateTime now = LocalDateTime.now();
            GregorianCalendar gregorianCalendar = GregorianCalendar.from(now.atZone(ZoneId.systemDefault()));
            XMLGregorianCalendar xmlGregorianCalendar = DatatypeFactory.newInstance().newXMLGregorianCalendar(gregorianCalendar);
            user.setCreatedAt(xmlGregorianCalendar);
        } catch (DatatypeConfigurationException e) {
            throw new RuntimeException("Error creating XML date", e);
        }

        response.setUser(user);
        return response;
    }
}