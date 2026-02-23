package com.venkat.agent.api.dto;

import java.util.List;

public class AgentRunResponse {

  private String answer;
  private int iterations;
  private List<String> logs;

  public AgentRunResponse(String answer, int iterations, List<String> logs) {
    this.answer = answer;
    this.iterations = iterations;
    this.logs = logs;
  }

  public String getAnswer() { return answer; }
  public int getIterations() { return iterations; }
  public List<String> getLogs() { return logs; }
}