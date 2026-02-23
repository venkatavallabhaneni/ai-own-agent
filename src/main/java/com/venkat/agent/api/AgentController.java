package com.venkat.agent.api;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.venkat.agent.api.dto.AgentRunRequest;
import com.venkat.agent.api.dto.AgentRunResponse;
import com.venkat.agent.core.SimpleAgent;

@RestController
@RequestMapping("/agent")
public class AgentController {

  private final SimpleAgent agent;

  public AgentController(SimpleAgent agent) {
    this.agent = agent;
  }

  @PostMapping("/run")
  public ResponseEntity<AgentRunResponse> run(@Valid @RequestBody AgentRunRequest request) {
    var result = agent.run(request.getInput());
    AgentRunResponse response = new AgentRunResponse(
        result.answer(),
        result.iterations(),
        result.logs()
    );
    return ResponseEntity.ok(response);
  }
}