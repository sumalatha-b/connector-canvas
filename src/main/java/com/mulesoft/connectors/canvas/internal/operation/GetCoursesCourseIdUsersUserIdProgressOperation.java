package com.mulesoft.connectors.canvas.internal.operation;

import static com.mulesoft.connectivity.rest.commons.internal.RestConstants.CONNECTOR_OVERRIDES;
import static com.mulesoft.connectivity.rest.commons.internal.RestConstants.REQUEST_PARAMETERS_GROUP_NAME;

import com.mulesoft.connectivity.rest.commons.api.configuration.RestConfiguration;
import com.mulesoft.connectivity.rest.commons.api.connection.RestConnection;
import com.mulesoft.connectivity.rest.commons.api.error.RequestErrorTypeProvider;
import com.mulesoft.connectivity.rest.commons.api.operation.ConfigurationOverrides;
import com.mulesoft.connectivity.rest.commons.api.operation.RequestParameters;
import com.mulesoft.connectors.canvas.internal.metadata.GetCoursesCourseIdUsersUserIdProgressOutputMetadataResolver;
import com.mulesoft.connectors.canvas.internal.metadata.HttpResponseAttributesMetadataResolver;
import com.mulesoft.connectors.canvas.internal.operation.refinement.GetCoursesCourseIdUsersUserIdProgressOperationRefinement;
import java.io.InputStream;
import org.mule.runtime.api.el.ExpressionLanguage;
import org.mule.runtime.extension.api.annotation.error.Throws;
import org.mule.runtime.extension.api.annotation.metadata.OutputResolver;
import org.mule.runtime.extension.api.annotation.param.Config;
import org.mule.runtime.extension.api.annotation.param.Connection;
import org.mule.runtime.extension.api.annotation.param.MediaType;
import org.mule.runtime.extension.api.annotation.param.ParameterGroup;
import org.mule.runtime.extension.api.annotation.param.display.DisplayName;
import org.mule.runtime.extension.api.annotation.param.display.Summary;
import org.mule.runtime.extension.api.runtime.process.CompletionCallback;

/** Lower part of the Operation. It has the operation declaration with its annotations. */
public class GetCoursesCourseIdUsersUserIdProgressOperation
    extends GetCoursesCourseIdUsersUserIdProgressOperationRefinement {
  public GetCoursesCourseIdUsersUserIdProgressOperation() {
    super();
  }

  public GetCoursesCourseIdUsersUserIdProgressOperation(ExpressionLanguage arg0) {
    super(arg0);
  }

  /**
   * Get user progress
   *
   * <p>This operation makes an HTTP GET request to the
   * /courses/{course_id}/users/{user_id}/progress endpoint
   *
   * @param config the configuration to use
   * @param connection the connection to use
   * @param courseIdUriParam Course id
   * @param userIdUriParam User id
   * @param parameters the {@link RequestParameters}
   * @param overrides the {@link ConfigurationOverrides}
   * @param callback the operation's {@link CompletionCallback}
   */
  @Throws(RequestErrorTypeProvider.class)
  @DisplayName("Course - Get user progress")
  @Summary("Get user progress")
  @MediaType("application/json")
  @OutputResolver(
      output = GetCoursesCourseIdUsersUserIdProgressOutputMetadataResolver.class,
      attributes = HttpResponseAttributesMetadataResolver.class)
  public void getCoursesCourseIdUsersUserIdProgress(
      @Config RestConfiguration config,
      @Connection RestConnection connection,
      @DisplayName("Course id") String courseIdUriParam,
      @DisplayName("User id") String userIdUriParam,
      @ParameterGroup(name = REQUEST_PARAMETERS_GROUP_NAME) RequestParameters parameters,
      @ParameterGroup(name = CONNECTOR_OVERRIDES) ConfigurationOverrides overrides,
      CompletionCallback<InputStream, Object> callback) {
    super.getCoursesCourseIdUsersUserIdProgress(
        config, connection, courseIdUriParam, userIdUriParam, parameters, overrides, callback);
  }
}
