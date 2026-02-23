package com.venkat.agent.core;

import org.springframework.stereotype.Service;

import com.venkat.agent.tools.ToolExecutor;

import java.util.List;

@Service
public class SimpleAgent {

  public record AgentResult(String answer, int iterations, List<String> logs) {}

  private final Planner planner;
  private final ToolExecutor toolExecutor;

  public SimpleAgent(Planner planner, ToolExecutor toolExecutor) {
    this.planner = planner;
    this.toolExecutor = toolExecutor;
  }

  public AgentResult run(String userInput) {
    AgentState state = new AgentState(userInput, 5);

    // 1) initial plan
    PlanStep step = planner.plan(state);

    while (state.canContinue()) {
      if (step.getType() == PlanStep.Type.FINAL_ANSWER) {
        state.getLogs().add("FINAL: returning answer");
        return new AgentResult(step.getFinalAnswer(), state.getIteration(), state.getLogs());
      }

      // 2) execute tool
      ToolCall call = step.getToolCall();
      state.getLogs().add("TOOL_CALL: " + call.toolName() + " args=" + call.args());

      var toolResult = toolExecutor.execute(call);
      state.setLastToolResult(toolResult);

      state.getLogs().add("TOOL_RESULT: " + toolResult);

      // 3) evaluate next step
      step = planner.evaluate(state);

      state.incIteration();
    }

    return new AgentResult("Max iterations reached.", state.getIteration(), state.getLogs());
  }
}