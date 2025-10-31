package com.example.demo;

import org.example.user.GetStudentRequest;
import org.example.user.GetStudentResponse;
import org.springframework.ws.server.endpoint.annotation.Endpoint;
import org.springframework.ws.server.endpoint.annotation.PayloadRoot;
import org.springframework.ws.server.endpoint.annotation.RequestPayload;
import org.springframework.ws.server.endpoint.annotation.ResponsePayload;

@Endpoint
public class CseEndPoint {
    private static final String NAMESPACE_URI = "http://www.example.org/user";
    private final CseService service;

    public CseEndPoint(CseService service) {
        this.service = service;
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "getStudentRequest")
    @ResponsePayload
    public GetStudentResponse getStudent(@RequestPayload GetStudentRequest request) {
        GetStudentResponse response = new GetStudentResponse();
        Student student = service.getStudentById(request.getId());

        if (student != null) {
            response.setName(student.getName());
            response.setBranch(student.getBranch());
            response.setMarks(student.getMarks());
        } else {
            response.setName("Not Found");
            response.setBranch("N/A");
            response.setMarks(0);
        }

        return response;
    }
}
