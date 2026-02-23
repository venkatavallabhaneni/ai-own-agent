package com.venkat.agent.tools;

import java.util.Map;

public interface Tool {
  String name();
  String description();
  Map<String, Object> run(Map<String, Object> args) throws Exception;
}