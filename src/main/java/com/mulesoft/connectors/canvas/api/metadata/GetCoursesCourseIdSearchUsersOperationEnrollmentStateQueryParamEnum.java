package com.mulesoft.connectors.canvas.api.metadata;

public enum GetCoursesCourseIdSearchUsersOperationEnrollmentStateQueryParamEnum {
  ACTIVE("active"),

  INVITED("invited"),

  REJECTED("rejected"),

  COMPLETED("completed"),

  INACTIVE("inactive");

  private String value;

  GetCoursesCourseIdSearchUsersOperationEnrollmentStateQueryParamEnum(String value) {
    this.value = value;
  }

  public String getValue() {
    return value;
  }
}
