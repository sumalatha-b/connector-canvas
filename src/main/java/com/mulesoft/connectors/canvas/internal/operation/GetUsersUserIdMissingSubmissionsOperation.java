package com.mulesoft.connectors.canvas.internal.operation;

import static com.mulesoft.connectivity.rest.commons.internal.RestConstants.CONNECTOR_OVERRIDES;
import static com.mulesoft.connectivity.rest.commons.internal.RestConstants.REQUEST_PARAMETERS_GROUP_NAME;

import com.mulesoft.connectivity.rest.commons.api.configuration.RestConfiguration;
import com.mulesoft.connectivity.rest.commons.api.connection.RestConnection;
import com.mulesoft.connectivity.rest.commons.api.error.RequestErrorTypeProvider;
import com.mulesoft.connectivity.rest.commons.api.operation.ConfigurationOverrides;
import com.mulesoft.connectivity.rest.commons.api.operation.RequestParameters;
import com.mulesoft.connectors.canvas.api.metadata.GetUsersUserIdMissingSubmissionsOperationFilterQueryParamEnum;
import com.mulesoft.connectors.canvas.api.metadata.GetUsersUserIdMissingSubmissionsOperationIncludeQueryParamEnum;
import com.mulesoft.connectors.canvas.internal.metadata.GetUsersUserIdMissingSubmissionsOutputMetadataResolver;
import com.mulesoft.connectors.canvas.internal.metadata.HttpResponseAttributesMetadataResolver;
import com.mulesoft.connectors.canvas.internal.operation.refinement.GetUsersUserIdMissingSubmissionsOperationRefinement;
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
public class GetUsersUserIdMissingSubmissionsOperation
    extends GetUsersUserIdMissingSubmissionsOperationRefinement {
  public GetUsersUserIdMissingSubmissionsOperation() {
    super();
  }

  public GetUsersUserIdMissingSubmissionsOperation(ExpressionLanguage arg0) {
    super(arg0);
  }

  /**
   * list Missing Submission
   *
   * <p>This operation makes an HTTP GET request to the /users/{user_id}/missing_submissions
   * endpoint
   *
   * @param config the configuration to use
   * @param connection the connection to use
   * @param userIdUriParam User id
   * @param userIdQueryParam User id
   * @param observedUserIdQueryParam Observed user id
   * @param includeQueryParam include[]
   * @param filterQueryParam filter[]
   * @param courseIdsQueryParam Course ids[]
   * @param parameters the {@link RequestParameters}
   * @param overrides the {@link ConfigurationOverrides}
   * @param callback the operation's {@link CompletionCallback}
   */
  @Throws(RequestErrorTypeProvider.class)
  @DisplayName("User - List Missing Submissions")
  @Summary("list Missing Submission")
  @MediaType("application/json")
  @OutputResolver(
      output = GetUsersUserIdMissingSubmissionsOutputMetadataResolver.class,
      attributes = HttpResponseAttributesMetadataResolver.class)
  public void getUsersUserIdMissingSubmissions(
      @Config RestConfiguration config,
      @Connection RestConnection connection,
      @DisplayName("User id") String userIdUriParam,
      @Optional @DisplayName("User id") String userIdQueryParam,
      @Optional @DisplayName("Observed user id") String observedUserIdQueryParam,
      @Optional @DisplayName("include[]")
          GetUsersUserIdMissingSubmissionsOperationIncludeQueryParamEnum includeQueryParam,
      @Optional @DisplayName("filter[]")
          GetUsersUserIdMissingSubmissionsOperationFilterQueryParamEnum filterQueryParam,
      @Optional @DisplayName("Course ids[]") String courseIdsQueryParam,
      @ParameterGroup(name = REQUEST_PARAMETERS_GROUP_NAME) RequestParameters parameters,
      @ParameterGroup(name = CONNECTOR_OVERRIDES) ConfigurationOverrides overrides,
      CompletionCallback<InputStream, Object> callback) {
    super.getUsersUserIdMissingSubmissions(
        config,
        connection,
        userIdUriParam,
        userIdQueryParam,
        observedUserIdQueryParam,
        includeQueryParam,
        filterQueryParam,
        courseIdsQueryParam,
        parameters,
        overrides,
        callback);
  }
}
