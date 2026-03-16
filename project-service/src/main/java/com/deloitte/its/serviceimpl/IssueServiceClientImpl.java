//package com.deloitte.its.serviceimpl;
//
//import java.util.Arrays;
//import java.util.List;
//
//import org.springframework.beans.factory.annotation.Value;
//import org.springframework.stereotype.Service;
//import org.springframework.web.client.RestTemplate;
//import org.springframework.web.util.UriUtils;
//
//import com.deloitte.its.dto.IssueResponseDTO;
//import com.deloitte.its.service.IssueServiceClient;
//
//import java.nio.charset.StandardCharsets;
//
//@Service
//public class IssueServiceClientImpl implements IssueServiceClient {
//
//    private final RestTemplate restTemplate;
//
//    // Eureka service-id (or host) for issues service
//    private final String issueServiceBaseUrl;
//
//    public IssueServiceClientImpl(
//            RestTemplate restTemplate,
//            @Value("${issues.service.base-url:http://ISSUE-SERVICE}") String issueServiceBaseUrl
//    ) {
//        this.restTemplate = restTemplate;
//        this.issueServiceBaseUrl = issueServiceBaseUrl;
//    }
//
//    @Override
//    public List<IssueResponseDTO> getIssuesByProjectId(Integer projectId) {
//        String url = issueServiceBaseUrl + "/api/issues/project/" + projectId;
//        IssueResponseDTO[] arr = restTemplate.getForObject(url, IssueResponseDTO[].class);
//        return arr == null ? List.of() : Arrays.asList(arr);
//    }
//
//    @Override
//    public List<IssueResponseDTO> getIssuesByProjectName(String projectName) {
//        String encoded = UriUtils.encodePathSegment(projectName, StandardCharsets.UTF_8);
//        String url = issueServiceBaseUrl + "/api/issues/projectName/" + encoded;
//        IssueResponseDTO[] arr = restTemplate.getForObject(url, IssueResponseDTO[].class);
//        return arr == null ? List.of() : Arrays.asList(arr);
//    }
//}
//
