package com.mulesoft.connectors.canvas.internal.operation;

import static com.mulesoft.connectivity.rest.commons.internal.RestConstants.CONNECTOR_OVERRIDES;
import static com.mulesoft.connectivity.rest.commons.internal.RestConstants.REQUEST_PARAMETERS_GROUP_NAME;

import com.mulesoft.connectivity.rest.commons.api.configuration.RestConfiguration;
import com.mulesoft.connectivity.rest.commons.api.connection.RestConnection;
import com.mulesoft.connectivity.rest.commons.api.error.RequestErrorTypeProvider;
import com.mulesoft.connectivity.rest.commons.api.operation.ConfigurationOverrides;
import com.mulesoft.connectivity.rest.commons.api.operation.RequestParameters;
import com.mulesoft.connectors.canvas.internal.metadata.HttpResponseAttributesMetadataResolver;
import com.mulesoft.connectors.canvas.internal.metadata.PostSectionsIdCrosslistNewCourseIdInputMetadataResolver;
import com.mulesoft.connectors.canvas.internal.metadata.PostSectionsIdCrosslistNewCourseIdOutputMetadataResolver;
import com.mulesoft.connectors.canvas.internal.operation.refinement.PostSectionsIdCrosslistNewCourseIdOperationRefinement;
import java.io.InputStream;
import org.mule.runtime.api.el.ExpressionLanguage;
import org.mule.runtime.api.metadata.TypedValue;
import org.mule.runtime.extension.api.annotation.error.Throws;
import org.mule.runtime.extension.api.annotation.metadata.OutputResolver;
import org.mule.runtime.extension.api.annotation.metadata.TypeResolver;
import org.mule.runtime.extension.api.annotation.param.Config;
import org.mule.runtime.extension.api.annotation.param.Connection;
import org.mule.runtime.extension.api.annotation.param.Content;
import org.mule.runtime.extension.api.annotation.param.MediaType;
import org.mule.runtime.extension.api.annotation.param.ParameterGroup;
import org.mule.runtime.extension.api.annotation.param.display.DisplayName;
import org.mule.runtime.extension.api.annotation.param.display.Summary;
import org.mule.runtime.extension.api.runtime.process.CompletionCallback;

/** Lower part of the Operation. It has the operation declaration with its annotations. */
public class PostSectionsIdCrosslistNewCourseIdOperation
    extends PostSectionsIdCrosslistNewCourseIdOperationRefinement {
  public PostSectionsIdCrosslistNewCourseIdOperation() {
    super();
  }

  public PostSectionsIdCrosslistNewCourseIdOperation(ExpressionLanguage arg0) {
    super(arg0);
  }

  /**
   * Move the section to another course. The new course must belong to the same root account.
   *
   * <p>This operation makes an HTTP POST request to the /sections/{id}/crosslist/{new_course_id}
   * endpoint
   *
   * @param config the configuration to use
   * @param connection the connection to use
   * @param idUriParam id
   * @param newCourseIdUriParam New course id
   * @param postSectionsIdCrosslistNewCourseIdBody the content to use
   * @param parameters the {@link RequestParameters}
   * @param overrides the {@link ConfigurationOverrides}
   * @param callback the operation's {@link CompletionCallback}
   */
  @Throws(RequestErrorTypeProvider.class)
  @DisplayName("Section - Cross-list a section")
  @Summary(
      "Move the section to another course. The new course must belong to the same root account.")
  @MediaType("application/json")
  @OutputResolver(
      output = PostSectionsIdCrosslistNewCourseIdOutputMetadataResolver.class,
      attributes = HttpResponseAttributesMetadataResolver.class)
  public void postSectionsIdCrosslistNewCourseId(
      @Config RestConfiguration config,
      @Connection RestConnection connection,
      @DisplayName("id") String idUriParam,
      @DisplayName("New course id") String newCourseIdUriParam,
      @Content(primary = true)
          @DisplayName("Body")
          @TypeResolver(PostSectionsIdCrosslistNewCourseIdInputMetadataResolver.class)
          TypedValue<InputStream> postSectionsIdCrosslistNewCourseIdBody,
      @ParameterGroup(name = REQUEST_PARAMETERS_GROUP_NAME) RequestParameters parameters,
      @ParameterGroup(name = CONNECTOR_OVERRIDES) ConfigurationOverrides overrides,
      CompletionCallback<InputStream, Object> callback) {
    super.postSectionsIdCrosslistNewCourseId(
        config,
        connection,
        idUriParam,
        newCourseIdUriParam,
        postSectionsIdCrosslistNewCourseIdBody,
        parameters,
        overrides,
        callback);
  }
}
