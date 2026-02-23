package com.venkat.agent.tools;

import org.springframework.stereotype.Component;

import com.venkat.agent.core.ToolCall;

import java.time.Duration;
import java.time.Instant;
import java.util.Map;

@Component
public class ToolExecutor {

  private final ToolRegistry registry;

  public ToolExecutor(ToolRegistry registry) {
    this.registry = registry;
  }

  public Map<String, Object> execute(ToolCall call) {
    Tool tool = registry.get(call.toolName());
    if (tool == null) {
      return Map.of(
          "ok", false,
          "error", Map.of("code", "UNKNOWN_TOOL", "message", "Tool not registered: " + call.toolName())
      );
    }

    Instant start = Instant.now();
    try {
      Map<String, Object> data = tool.run(call.args());
      long ms = Duration.between(start, Instant.now()).toMillis();
      return Map.of("ok", true, "data", data, "meta", Map.of("tool_ms", ms, "tool", tool.name()));
    } catch (Exception e) {
      long ms = Duration.between(start, Instant.now()).toMillis();
      return Map.of(
          "ok", false,
          "error", Map.of("code", "TOOL_ERROR", "message", e.getMessage()),
          "meta", Map.of("tool_ms", ms, "tool", tool.name())
      );
    }
  }
}