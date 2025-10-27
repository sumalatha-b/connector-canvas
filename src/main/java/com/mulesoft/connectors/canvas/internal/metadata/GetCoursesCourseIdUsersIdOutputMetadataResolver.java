package com.mulesoft.connectors.canvas.internal.metadata;

import com.mulesoft.connectivity.rest.commons.api.datasense.metadata.output.JsonOutputMetadataResolver;
import com.mulesoft.connectors.canvas.internal.extension.Canvas;

public class GetCoursesCourseIdUsersIdOutputMetadataResolver extends JsonOutputMetadataResolver {
  @Override
  public String getSchemaPath() {
    return "/rest_sdk_generated_schemas/get-courses-course-id-users-id-output-schema.json";
  }

  @Override
  public String getResolverName() {
    return "get-courses-course-id-users-id-output-type-resolver";
  }

  @Override
  public String getCategoryName() {
    return Canvas.API_METADATA_CATEGORY;
  }
}
