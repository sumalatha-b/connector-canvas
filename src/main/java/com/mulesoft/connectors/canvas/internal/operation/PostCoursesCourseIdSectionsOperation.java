package com.mulesoft.connectors.canvas.internal.operation;

import static com.mulesoft.connectivity.rest.commons.internal.RestConstants.CONNECTOR_OVERRIDES;
import static com.mulesoft.connectivity.rest.commons.internal.RestConstants.REQUEST_PARAMETERS_GROUP_NAME;

import com.mulesoft.connectivity.rest.commons.api.configuration.RestConfiguration;
import com.mulesoft.connectivity.rest.commons.api.connection.RestConnection;
import com.mulesoft.connectivity.rest.commons.api.error.RequestErrorTypeProvider;
import com.mulesoft.connectivity.rest.commons.api.operation.ConfigurationOverrides;
import com.mulesoft.connectivity.rest.commons.api.operation.RequestParameters;
import com.mulesoft.connectors.canvas.internal.metadata.HttpResponseAttributesMetadataResolver;
import com.mulesoft.connectors.canvas.internal.metadata.PostCoursesCourseIdSectionsInputMetadataResolver;
import com.mulesoft.connectors.canvas.internal.metadata.PostCoursesCourseIdSectionsOutputMetadataResolver;
import com.mulesoft.connectors.canvas.internal.operation.refinement.PostCoursesCourseIdSectionsOperationRefinement;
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
public class PostCoursesCourseIdSectionsOperation
    extends PostCoursesCourseIdSectionsOperationRefinement {
  public PostCoursesCourseIdSectionsOperation() {
    super();
  }

  public PostCoursesCourseIdSectionsOperation(ExpressionLanguage arg0) {
    super(arg0);
  }

  /**
   * Creates a new section for this course.
   *
   * <p>This operation makes an HTTP POST request to the /courses/{course_id}/sections endpoint
   *
   * @param config the configuration to use
   * @param connection the connection to use
   * @param courseIdUriParam Course id
   * @param postCoursesCourseIdSectionsBody the content to use
   * @param parameters the {@link RequestParameters}
   * @param overrides the {@link ConfigurationOverrides}
   * @param callback the operation's {@link CompletionCallback}
   */
  @Throws(RequestErrorTypeProvider.class)
  @DisplayName("Section - Create course section")
  @Summary("Creates a new section for this course.")
  @MediaType("application/json")
  @OutputResolver(
      output = PostCoursesCourseIdSectionsOutputMetadataResolver.class,
      attributes = HttpResponseAttributesMetadataResolver.class)
  public void postCoursesCourseIdSections(
      @Config RestConfiguration config,
      @Connection RestConnection connection,
      @DisplayName("Course id") String courseIdUriParam,
      @Content(primary = true)
          @DisplayName("Body")
          @TypeResolver(PostCoursesCourseIdSectionsInputMetadataResolver.class)
          TypedValue<InputStream> postCoursesCourseIdSectionsBody,
      @ParameterGroup(name = REQUEST_PARAMETERS_GROUP_NAME) RequestParameters parameters,
      @ParameterGroup(name = CONNECTOR_OVERRIDES) ConfigurationOverrides overrides,
      CompletionCallback<InputStream, Object> callback) {
    super.postCoursesCourseIdSections(
        config,
        connection,
        courseIdUriParam,
        postCoursesCourseIdSectionsBody,
        parameters,
        overrides,
        callback);
  }
}
