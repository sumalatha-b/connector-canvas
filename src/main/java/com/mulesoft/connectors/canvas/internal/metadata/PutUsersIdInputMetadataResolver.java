package com.mulesoft.connectors.canvas.internal.metadata;

import com.mulesoft.connectivity.rest.commons.api.datasense.metadata.input.JsonInputMetadataResolver;
import com.mulesoft.connectors.canvas.internal.extension.Canvas;

public class PutUsersIdInputMetadataResolver extends JsonInputMetadataResolver {
  @Override
  public String getSchemaPath() {
    return "/rest_sdk_generated_schemas/put-users-id-input-schema.json";
  }

  @Override
  public String getResolverName() {
    return "put-users-id-input-type-resolver";
  }

  @Override
  public String getCategoryName() {
    return Canvas.API_METADATA_CATEGORY;
  }
}
