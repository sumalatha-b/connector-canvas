package com.mulesoft.connectors.canvas.internal.operation;

import static com.mulesoft.connectivity.rest.commons.internal.RestConstants.CONNECTOR_OVERRIDES;
import static com.mulesoft.connectivity.rest.commons.internal.RestConstants.REQUEST_PARAMETERS_GROUP_NAME;

import com.mulesoft.connectivity.rest.commons.api.configuration.RestConfiguration;
import com.mulesoft.connectivity.rest.commons.api.connection.RestConnection;
import com.mulesoft.connectivity.rest.commons.api.error.RequestErrorTypeProvider;
import com.mulesoft.connectivity.rest.commons.api.operation.ConfigurationOverrides;
import com.mulesoft.connectivity.rest.commons.api.operation.RequestParameters;
import com.mulesoft.connectors.canvas.api.metadata.GetCoursesCourseIdSearchUsersOperationEnrollmentStateQueryParamEnum;
import com.mulesoft.connectors.canvas.api.metadata.GetCoursesCourseIdSearchUsersOperationEnrollmentTypeQueryParamEnum;
import com.mulesoft.connectors.canvas.api.metadata.GetCoursesCourseIdSearchUsersOperationIncludeQueryParamEnum;
import com.mulesoft.connectors.canvas.api.metadata.GetCoursesCourseIdSearchUsersOperationSortQueryParamEnum;
import com.mulesoft.connectors.canvas.internal.metadata.GetCoursesCourseIdSearchUsersOutputMetadataResolver;
import com.mulesoft.connectors.canvas.internal.metadata.HttpResponseAttributesMetadataResolver;
import com.mulesoft.connectors.canvas.internal.operation.refinement.GetCoursesCourseIdSearchUsersOperationRefinement;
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
public class GetCoursesCourseIdSearchUsersOperation
    extends GetCoursesCourseIdSearchUsersOperationRefinement {
  public GetCoursesCourseIdSearchUsersOperation() {
    super();
  }

  public GetCoursesCourseIdSearchUsersOperation(ExpressionLanguage arg0) {
    super(arg0);
  }

  /**
   * list Users in Course
   *
   * <p>This operation makes an HTTP GET request to the /courses/{course_id}/search_users endpoint
   *
   * @param config the configuration to use
   * @param connection the connection to use
   * @param courseIdUriParam Course id
   * @param searchTermQueryParam Search term
   * @param sortQueryParam sort
   * @param enrollmentTypeQueryParam Enrollment type[]
   * @param enrollmentRoleQueryParam Enrollment role
   * @param enrollmentRoleIdQueryParam Enrollment role id
   * @param includeQueryParam include[]
   * @param userIdsQueryParam User ids[]
   * @param enrollmentStateQueryParam Enrollment state[]
   * @param parameters the {@link RequestParameters}
   * @param overrides the {@link ConfigurationOverrides}
   * @param callback the operation's {@link CompletionCallback}
   */
  @Throws(RequestErrorTypeProvider.class)
  @DisplayName("Course - List users in course")
  @Summary("list Users in Course")
  @MediaType("application/json")
  @OutputResolver(
      output = GetCoursesCourseIdSearchUsersOutputMetadataResolver.class,
      attributes = HttpResponseAttributesMetadataResolver.class)
  public void getCoursesCourseIdSearchUsers(
      @Config RestConfiguration config,
      @Connection RestConnection connection,
      @DisplayName("Course id") String courseIdUriParam,
      @Optional @DisplayName("Search term") String searchTermQueryParam,
      @Optional @DisplayName("sort")
          GetCoursesCourseIdSearchUsersOperationSortQueryParamEnum sortQueryParam,
      @Optional @DisplayName("Enrollment type[]")
          GetCoursesCourseIdSearchUsersOperationEnrollmentTypeQueryParamEnum
              enrollmentTypeQueryParam,
      @Optional @DisplayName("Enrollment role") String enrollmentRoleQueryParam,
      @Optional @DisplayName("Enrollment role id") String enrollmentRoleIdQueryParam,
      @Optional @DisplayName("include[]")
          GetCoursesCourseIdSearchUsersOperationIncludeQueryParamEnum includeQueryParam,
      @Optional @DisplayName("User ids[]") String userIdsQueryParam,
      @Optional @DisplayName("Enrollment state[]")
          GetCoursesCourseIdSearchUsersOperationEnrollmentStateQueryParamEnum
              enrollmentStateQueryParam,
      @ParameterGroup(name = REQUEST_PARAMETERS_GROUP_NAME) RequestParameters parameters,
      @ParameterGroup(name = CONNECTOR_OVERRIDES) ConfigurationOverrides overrides,
      CompletionCallback<InputStream, Object> callback) {
    super.getCoursesCourseIdSearchUsers(
        config,
        connection,
        courseIdUriParam,
        searchTermQueryParam,
        sortQueryParam,
        enrollmentTypeQueryParam,
        enrollmentRoleQueryParam,
        enrollmentRoleIdQueryParam,
        includeQueryParam,
        userIdsQueryParam,
        enrollmentStateQueryParam,
        parameters,
        overrides,
        callback);
  }
}
