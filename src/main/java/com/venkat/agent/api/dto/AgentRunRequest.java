package com.venkat.agent.api.dto;

import jakarta.validation.constraints.NotBlank;

public class AgentRunRequest {

  @NotBlank
  private String input;

  public String getInput() { return input; }
  public void setInput(String input) { this.input = input; }
}