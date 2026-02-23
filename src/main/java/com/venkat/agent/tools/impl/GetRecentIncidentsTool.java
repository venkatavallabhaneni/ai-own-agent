package com.venkat.agent.tools.impl;

import org.springframework.stereotype.Component;

import com.venkat.agent.tools.Tool;

import java.util.List;
import java.util.Map;

@Component
public class GetRecentIncidentsTool implements Tool {

  @Override
  public String name() {
    return "getRecentIncidents";
  }

  @Override
  public String description() {
    return "Returns recent incidents for a service (limited).";
  }

  @Override
  public Map<String, Object> run(Map<String, Object> args) {
    String service = String.valueOf(args.getOrDefault("service", "unknown"));
    int limit = Integer.parseInt(String.valueOf(args.getOrDefault("limit", 3)));

    List<Map<String, Object>> incidents = List.of(
        Map.of("id", "INC-101", "summary", "DB outage", "time", "10:30"),
        Map.of("id", "INC-102", "summary", "Memory spike", "time", "11:15"),
        Map.of("id", "INC-103", "summary", "Timeout errors", "time", "11:45")
    );

    return Map.of(
        "service", service,
        "limit", limit,
        "incidents", incidents.subList(0, Math.min(limit, incidents.size()))
    );
  }

}