package com.mulesoft.connectors.canvas.internal.metadata;

import com.mulesoft.connectivity.rest.commons.api.datasense.metadata.input.JsonInputMetadataResolver;
import com.mulesoft.connectors.canvas.internal.extension.Canvas;

public class PostSectionsIdCrosslistNewCourseIdInputMetadataResolver
    extends JsonInputMetadataResolver {
  @Override
  public String getSchemaPath() {
    return "/rest_sdk_generated_schemas/post-sections-id-crosslist-new-course-id-input-schema.json";
  }

  @Override
  public String getResolverName() {
    return "post-sections-id-crosslist-new-course-id-input-type-resolver";
  }

  @Override
  public String getCategoryName() {
    return Canvas.API_METADATA_CATEGORY;
  }
}
