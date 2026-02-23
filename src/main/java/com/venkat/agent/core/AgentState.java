package com.venkat.agent.core;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class AgentState {

  private final String userInput;
  private int iteration = 0;
  private final int maxIterations;
  private final List<String> logs = new ArrayList<>();

  // last tool result (simple for Day 6)
  private Map<String, Object> lastToolResult;

  public AgentState(String userInput, int maxIterations) {
    this.userInput = userInput;
    this.maxIterations = maxIterations;
  }

  public String getUserInput() { return userInput; }
  public int getIteration() { return iteration; }
  public int getMaxIterations() { return maxIterations; }
  public List<String> getLogs() { return logs; }

  public void incIteration() { iteration++; }
  public boolean canContinue() { return iteration < maxIterations; }

  public Map<String, Object> getLastToolResult() { return lastToolResult; }
  public void setLastToolResult(Map<String, Object> lastToolResult) { this.lastToolResult = lastToolResult; }
}