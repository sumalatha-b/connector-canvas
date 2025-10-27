package com.mulesoft.connectors.canvas.internal.metadata;

import com.mulesoft.connectors.canvas.internal.extension.Canvas;

/**
 * Metadata output attributes resolver for {@link
 * com.mulesoft.connectivity.rest.commons.api.operation.HttpResponseAttributes}.
 */
public class HttpResponseAttributesMetadataResolver
    extends com.mulesoft.connectivity.rest.commons.api.datasense.metadata.output
        .HttpResponseAttributesMetadataResolver {
  @Override
  public String getCategoryName() {
    return Canvas.API_METADATA_CATEGORY;
  }
}
