package com.venkat.agent.tools;

import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

@Component
public class ToolRegistry {

  private final Map<String, Tool> toolsByName;

  public ToolRegistry(List<Tool> tools) {
    this.toolsByName = tools.stream()
        .collect(Collectors.toUnmodifiableMap(Tool::name, Function.identity()));
  }

  public Tool get(String name) {
    return toolsByName.get(name);
  }

  public Map<String, Tool> all() {
    return toolsByName;
  }
}