package com.mulesoft.connectors.canvas.api.metadata;

public enum GetUsersUserIdMissingSubmissionsOperationIncludeQueryParamEnum {
  PLANNER_OVERRIDES("planner_overrides"),

  COURSE("course");

  private String value;

  GetUsersUserIdMissingSubmissionsOperationIncludeQueryParamEnum(String value) {
    this.value = value;
  }

  public String getValue() {
    return value;
  }
}
