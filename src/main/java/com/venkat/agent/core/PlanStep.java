package com.venkat.agent.core;

public class PlanStep {

  public enum Type { TOOL_CALL, FINAL_ANSWER }

  private final Type type;
  private final ToolCall toolCall;
  private final String finalAnswer;

  private PlanStep(Type type, ToolCall toolCall, String finalAnswer) {
    this.type = type;
    this.toolCall = toolCall;
    this.finalAnswer = finalAnswer;
  }

  public static PlanStep tool(ToolCall call) {
    return new PlanStep(Type.TOOL_CALL, call, null);
  }

  public static PlanStep done(String answer) {
    return new PlanStep(Type.FINAL_ANSWER, null, answer);
  }

  public Type getType() { return type; }
  public ToolCall getToolCall() { return toolCall; }
  public String getFinalAnswer() { return finalAnswer; }
}