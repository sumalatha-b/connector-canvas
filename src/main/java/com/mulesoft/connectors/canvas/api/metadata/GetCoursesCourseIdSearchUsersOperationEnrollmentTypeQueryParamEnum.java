package com.mulesoft.connectors.canvas.api.metadata;

public enum GetCoursesCourseIdSearchUsersOperationEnrollmentTypeQueryParamEnum {
  TEACHER("teacher"),

  STUDENT("student"),

  STUDENT_VIEW("student_view"),

  TA("ta"),

  OBSERVER("observer"),

  DESIGNER("designer");

  private String value;

  GetCoursesCourseIdSearchUsersOperationEnrollmentTypeQueryParamEnum(String value) {
    this.value = value;
  }

  public String getValue() {
    return value;
  }
}
