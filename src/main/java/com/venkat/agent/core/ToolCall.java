package com.venkat.agent.core;

import java.util.Map;

public record ToolCall(String toolName, Map<String, Object> args) {}