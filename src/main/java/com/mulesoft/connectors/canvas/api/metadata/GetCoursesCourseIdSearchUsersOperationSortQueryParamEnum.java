package com.mulesoft.connectors.canvas.api.metadata;

public enum GetCoursesCourseIdSearchUsersOperationSortQueryParamEnum {
  USERNAME("username"),

  LAST_LOGIN("last_login"),

  EMAIL("email"),

  SIS_ID("sis_id");

  private String value;

  GetCoursesCourseIdSearchUsersOperationSortQueryParamEnum(String value) {
    this.value = value;
  }

  public String getValue() {
    return value;
  }
}
