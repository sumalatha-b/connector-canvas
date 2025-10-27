package com.mulesoft.connectors.canvas.internal.metadata;

import com.mulesoft.connectivity.rest.commons.api.datasense.metadata.output.JsonOutputMetadataResolver;
import com.mulesoft.connectors.canvas.internal.extension.Canvas;

public class DeleteSectionsIdCrosslistOutputMetadataResolver extends JsonOutputMetadataResolver {
  @Override
  public String getSchemaPath() {
    return "/rest_sdk_generated_schemas/delete-sections-id-crosslist-output-schema.json";
  }

  @Override
  public String getResolverName() {
    return "delete-sections-id-crosslist-output-type-resolver";
  }

  @Override
  public String getCategoryName() {
    return Canvas.API_METADATA_CATEGORY;
  }
}
