package com.mulesoft.connectors.canvas.api.metadata;

public enum GetCoursesCourseIdSearchUsersOperationIncludeQueryParamEnum {
  ENROLLMENTS("enrollments"),

  LOCKED("locked"),

  AVATAR_URL("avatar_url"),

  TEST_STUDENT("test_student"),

  BIO("bio"),

  CUSTOM_LINKS("custom_links"),

  CURRENT_GRADING_PERIOD_SCORES("current_grading_period_scores"),

  UUID("uuid");

  private String value;

  GetCoursesCourseIdSearchUsersOperationIncludeQueryParamEnum(String value) {
    this.value = value;
  }

  public String getValue() {
    return value;
  }
}
