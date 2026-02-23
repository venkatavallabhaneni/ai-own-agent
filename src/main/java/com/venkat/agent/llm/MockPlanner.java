package com.venkat.agent.llm;


import org.springframework.stereotype.Component;

import com.venkat.agent.core.PlanStep;
import com.venkat.agent.core.ToolCall;

import java.util.HashMap;
import java.util.Map;

@Component
public class MockPlanner implements com.venkat.agent.core.Planner {

  @Override
  public com.venkat.agent.core.PlanStep plan(com.venkat.agent.core.AgentState state) {
    String input = state.getUserInput().toLowerCase();
    
    // If user asks about health / status, call getServiceHealth first
    if (input.contains("health") || input.contains("healthy") || input.contains("status")) {
      Map<String, Object> args = new HashMap<>();
      args.put("service", inferService(input));
      return com.venkat.agent.core.PlanStep.tool(new com.venkat.agent.core.ToolCall("getServiceHealth", args));
    }

    // Otherwise, answer directly                                                                                                                                                                                       
    return com.venkat.agent.core.PlanStep.done("I can help—ask me about a service health/status or incidents (e.g., 'Is payments healthy?').");
  }

  @Override
  public com.venkat.agent.core.PlanStep evaluate(com.venkat.agent.core.                                                                                                                                                                                         AgentState state) {
    Map<String, Object> last = state.getLastToolResult();
    if (last == null) {
      return com.venkat.agent.core.PlanStep.done("No tool result available.");
    }

    boolean ok = Boolean.TRUE.equals(last.get("ok"));
    if (!ok) {
      return com.venkat.agent.core.PlanStep.done("Tool failed: " + last.get("error"));
    }

    @SuppressWarnings("unchecked")
    Map<String, Object> data = (Map<String, Object>) last.get("data");

    // If last tool was getServiceHealth and unhealthy, fetch incidents
    if (data != null && "unhealthy".equals(String.valueOf(data.get("status")))) {
      Map<String, Object> args = new HashMap<>();
      args.put("service", String.valueOf(data.getOrDefault("service", "payments")));
      args.put("limit", 3);
      return com.venkat.agent.core.PlanStep.tool(new ToolCall("getRecentIncidents", args));
    }

    // If it was healthy (or incidents already fetched), finalize
    if (data != null && data.containsKey("incidents")) {
      return PlanStep.done("Service seems unhealthy. Recent incidents: " + data.get("incidents")
          + ". Next step: check DB connectivity, increase timeout, and review error rates.");
    }

    return com.venkat.agent.core.PlanStep.done("Service is healthy based on latest check: " + data);
  }

  private String inferService(String input) {
    if (input.contains("payments")) return "payments";
    if (input.contains("orders")) return "orders";                                                          
    return "payments"; // default for demo
  }
}