package com.mulesoft.connectors.canvas.api.metadata;

public enum GetUsersUserIdMissingSubmissionsOperationFilterQueryParamEnum {
  SUBMITTABLE("submittable"),

  CURRENT_GRADING_PERIOD("current_grading_period");

  private String value;

  GetUsersUserIdMissingSubmissionsOperationFilterQueryParamEnum(String value) {
    this.value = value;
  }

  public String getValue() {
    return value;
  }
}
