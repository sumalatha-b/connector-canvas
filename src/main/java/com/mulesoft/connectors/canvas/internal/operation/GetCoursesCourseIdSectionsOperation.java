package com.mulesoft.connectors.canvas.internal.operation;

import static com.mulesoft.connectivity.rest.commons.internal.RestConstants.CONNECTOR_OVERRIDES;
import static com.mulesoft.connectivity.rest.commons.internal.RestConstants.REQUEST_PARAMETERS_GROUP_NAME;

import com.mulesoft.connectivity.rest.commons.api.configuration.RestConfiguration;
import com.mulesoft.connectivity.rest.commons.api.connection.RestConnection;
import com.mulesoft.connectivity.rest.commons.api.error.RequestErrorTypeProvider;
import com.mulesoft.connectivity.rest.commons.api.operation.ConfigurationOverrides;
import com.mulesoft.connectivity.rest.commons.api.operation.RequestParameters;
import com.mulesoft.connectors.canvas.internal.metadata.GetCoursesCourseIdSectionsOutputMetadataResolver;
import com.mulesoft.connectors.canvas.internal.metadata.HttpResponseAttributesMetadataResolver;
import com.mulesoft.connectors.canvas.internal.operation.refinement.GetCoursesCourseIdSectionsOperationRefinement;
import java.io.InputStream;
import org.mule.runtime.api.el.ExpressionLanguage;
import org.mule.runtime.extension.api.annotation.error.Throws;
import org.mule.runtime.extension.api.annotation.metadata.OutputResolver;
import org.mule.runtime.extension.api.annotation.param.Config;
import org.mule.runtime.extension.api.annotation.param.Connection;
import org.mule.runtime.extension.api.annotation.param.MediaType;
import org.mule.runtime.extension.api.annotation.param.Optional;
import org.mule.runtime.extension.api.annotation.param.ParameterGroup;
import org.mule.runtime.extension.api.annotation.param.display.DisplayName;
import org.mule.runtime.extension.api.annotation.param.display.Summary;
import org.mule.runtime.extension.api.runtime.process.CompletionCallback;

/** Lower part of the Operation. It has the operation declaration with its annotations. */
public class GetCoursesCourseIdSectionsOperation
    extends GetCoursesCourseIdSectionsOperationRefinement {
  public GetCoursesCourseIdSectionsOperation() {
    super();
  }

  public GetCoursesCourseIdSectionsOperation(ExpressionLanguage arg0) {
    super(arg0);
  }

  /**
   * Returns a paginated list of sections for a course
   *
   * <p>This operation makes an HTTP GET request to the /courses/{course_id}/sections endpoint
   *
   * @param config the configuration to use
   * @param connection the connection to use
   * @param courseIdUriParam Course id
   * @param includeQueryParam Associations to include (students, avatar_url, enrollments,
   *     total_students, passback_status, permissions)
   * @param searchTermQueryParam Searches course sections for the term. Minimum 2 characters.
   * @param parameters the {@link RequestParameters}
   * @param overrides the {@link ConfigurationOverrides}
   * @param callback the operation's {@link CompletionCallback}
   */
  @Throws(RequestErrorTypeProvider.class)
  @DisplayName("Section - List course sections")
  @Summary("Returns a paginated list of sections for a course")
  @MediaType("application/json")
  @OutputResolver(
      output = GetCoursesCourseIdSectionsOutputMetadataResolver.class,
      attributes = HttpResponseAttributesMetadataResolver.class)
  public void getCoursesCourseIdSections(
      @Config RestConfiguration config,
      @Connection RestConnection connection,
      @DisplayName("Course id") String courseIdUriParam,
      @Optional
          @DisplayName("include")
          @Summary(
              "Associations to include (students, avatar_url, enrollments, total_students, passback_status, permissions)")
          String includeQueryParam,
      @Optional
          @DisplayName("Search term")
          @Summary("Searches course sections for the term. Minimum 2 characters.")
          String searchTermQueryParam,
      @ParameterGroup(name = REQUEST_PARAMETERS_GROUP_NAME) RequestParameters parameters,
      @ParameterGroup(name = CONNECTOR_OVERRIDES) ConfigurationOverrides overrides,
      CompletionCallback<InputStream, Object> callback) {
    super.getCoursesCourseIdSections(
        config,
        connection,
        courseIdUriParam,
        includeQueryParam,
        searchTermQueryParam,
        parameters,
        overrides,
        callback);
  }
}
