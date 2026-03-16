package com.deloitte.its.client;

import java.util.Arrays;
import java.util.List;

import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import com.deloitte.its.dto.IssueResponseDTO;

@Component
public class ProjectServiceRestClient {
  private final RestTemplate rt;
  public ProjectServiceRestClient(RestTemplate rt){ this.rt = rt; }
  public Object getIssuesByProjectId(Integer projectId){
    return rt.getForObject("http://PROJECT-SERVICE/api/projects/" + projectId + "/issues", Object.class);
  }

  public Object getProjectsByOwnerId(Integer ownerId){
    return rt.getForObject("http://PROJECT-SERVICE/api/projects/owner/" + ownerId, Object.class);
  }
}