package com.venkat.agent.tools.impl;

import org.springframework.stereotype.Component;

import com.venkat.agent.tools.Tool;

import java.util.Map;

@Component
public class GetServiceHealthTool implements Tool {

  @Override
  public String name() {
    return "getServiceHealth";
  }

  @Override
  public String description() {
    return "Returns health status, latency, and last error of a service.";
  }

  @Override
  public Map<String, Object> run(Map<String, Object> args) {
    String service = String.valueOf(args.getOrDefault("service", "unknown"));

    // Demo data: swap with real health check logic
    if ("payments".equalsIgnoreCase(service)) {
      return Map.of(
          "service", service,
          "status", "unhealthy",
          "latency_ms", 120,
          "last_error", "Database connection timeout"
      );
    }

    return Map.of(
        "service", service,
        "status", "healthy",
        "latency_ms", 20,
        "last_error", null
    );
  }

}