package com.venkat.agent.core;

public interface Planner {
  PlanStep plan(AgentState state);
  PlanStep evaluate(AgentState state);
}