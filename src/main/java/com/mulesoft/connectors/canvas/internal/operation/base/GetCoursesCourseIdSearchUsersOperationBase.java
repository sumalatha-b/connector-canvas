package com.mulesoft.connectors.canvas.internal.operation.base;

import com.mulesoft.connectivity.rest.commons.api.binding.HttpRequestBinding;
import com.mulesoft.connectivity.rest.commons.api.binding.HttpResponseBinding;
import com.mulesoft.connectivity.rest.commons.api.configuration.RestConfiguration;
import com.mulesoft.connectivity.rest.commons.api.connection.RestConnection;
import com.mulesoft.connectivity.rest.commons.api.error.RestError;
import com.mulesoft.connectivity.rest.commons.api.operation.BaseRestOperation;
import com.mulesoft.connectivity.rest.commons.api.operation.ConfigurationOverrides;
import com.mulesoft.connectivity.rest.commons.api.operation.RequestParameters;
import com.mulesoft.connectivity.rest.commons.internal.util.RestRequestBuilder;
import com.mulesoft.connectivity.rest.commons.internal.util.StreamUtils;
import com.mulesoft.connectors.canvas.api.metadata.GetCoursesCourseIdSearchUsersOperationEnrollmentStateQueryParamEnum;
import com.mulesoft.connectors.canvas.api.metadata.GetCoursesCourseIdSearchUsersOperationEnrollmentTypeQueryParamEnum;
import com.mulesoft.connectors.canvas.api.metadata.GetCoursesCourseIdSearchUsersOperationIncludeQueryParamEnum;
import com.mulesoft.connectors.canvas.api.metadata.GetCoursesCourseIdSearchUsersOperationSortQueryParamEnum;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;
import org.mule.runtime.api.el.ExpressionLanguage;
import org.mule.runtime.extension.api.exception.ModuleException;
import org.mule.runtime.extension.api.runtime.process.CompletionCallback;
import org.mule.runtime.http.api.HttpConstants;

/** Higher part of the Operation. It has the implementation of the operation. */
public abstract class GetCoursesCourseIdSearchUsersOperationBase extends BaseRestOperation {
  protected static final String OPERATION_PATH = "/courses/{course_id}/search_users";

  protected static final RestRequestBuilder.ParameterArrayFormat QUERY_PARAM_FORMAT =
      RestRequestBuilder.ParameterArrayFormat.MULTIMAP;

  public GetCoursesCourseIdSearchUsersOperationBase() {
    super();
  }

  public GetCoursesCourseIdSearchUsersOperationBase(ExpressionLanguage arg0) {
    super(arg0);
  }

  protected void getCoursesCourseIdSearchUsers(
      RestConfiguration config,
      RestConnection connection,
      String courseIdUriParam,
      String searchTermQueryParam,
      GetCoursesCourseIdSearchUsersOperationSortQueryParamEnum sortQueryParam,
      GetCoursesCourseIdSearchUsersOperationEnrollmentTypeQueryParamEnum enrollmentTypeQueryParam,
      String enrollmentRoleQueryParam,
      String enrollmentRoleIdQueryParam,
      GetCoursesCourseIdSearchUsersOperationIncludeQueryParamEnum includeQueryParam,
      String userIdsQueryParam,
      GetCoursesCourseIdSearchUsersOperationEnrollmentStateQueryParamEnum enrollmentStateQueryParam,
      RequestParameters parameters,
      ConfigurationOverrides overrides,
      CompletionCallback<InputStream, Object> callback) {
    try {
      Map<String, Object> customParameterBindings = new HashMap<>();
      getCoursesCourseIdSearchUsersMain(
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
          customParameterBindings,
          parameters,
          overrides,
          callback);
    } catch (ModuleException e) {
      callback.error(e);
    } catch (Throwable e) {
      callback.error(new ModuleException("Unknown error", RestError.CONNECTIVITY, e));
    }
  }

  protected void getCoursesCourseIdSearchUsersMain(
      RestConfiguration config,
      RestConnection connection,
      String courseIdUriParam,
      String searchTermQueryParam,
      GetCoursesCourseIdSearchUsersOperationSortQueryParamEnum sortQueryParam,
      GetCoursesCourseIdSearchUsersOperationEnrollmentTypeQueryParamEnum enrollmentTypeQueryParam,
      String enrollmentRoleQueryParam,
      String enrollmentRoleIdQueryParam,
      GetCoursesCourseIdSearchUsersOperationIncludeQueryParamEnum includeQueryParam,
      String userIdsQueryParam,
      GetCoursesCourseIdSearchUsersOperationEnrollmentStateQueryParamEnum enrollmentStateQueryParam,
      Map<String, Object> customParameterBindings,
      RequestParameters parameters,
      ConfigurationOverrides overrides,
      CompletionCallback<InputStream, Object> callback) {
    Map<String, Object> parameterBindings = new HashMap<>();
    parameterBindings = StreamUtils.resolveCursorProvider(parameterBindings);
    customParameterBindings = StreamUtils.resolveCursorProvider(customParameterBindings);
    RestRequestBuilder builder =
        getRequestBuilderWithBindings(
                connection.getBaseUri(),
                OPERATION_PATH,
                HttpConstants.Method.GET,
                parameters,
                overrides,
                connection,
                config,
                parameterBindings,
                customParameterBindings)
            .setQueryParamFormat(QUERY_PARAM_FORMAT)
            .addHeader("accept", "application/json")
            .addUriParam("course_id", courseIdUriParam)
            .addQueryParam("search_term", searchTermQueryParam)
            .addQueryParam("sort", sortQueryParam != null ? sortQueryParam.getValue() : null)
            .addQueryParam(
                "enrollment_type[]",
                enrollmentTypeQueryParam != null ? enrollmentTypeQueryParam.getValue() : null)
            .addQueryParam("enrollment_role", enrollmentRoleQueryParam)
            .addQueryParam("enrollment_role_id", enrollmentRoleIdQueryParam)
            .addQueryParam(
                "include[]", includeQueryParam != null ? includeQueryParam.getValue() : null)
            .addQueryParam("user_ids[]", userIdsQueryParam)
            .addQueryParam(
                "enrollment_state[]",
                enrollmentStateQueryParam != null ? enrollmentStateQueryParam.getValue() : null);
    doRequest(
        config,
        connection,
        builder,
        overrides.getResponseTimeoutAsMillis(),
        parameterBindings,
        customParameterBindings,
        callbackObjectAttributesAdapter(callback));
  }

  @Override
  protected String getRequestBodyMediaType() {
    return "application/json";
  }

  @Override
  protected String getResponseBodyMediaType() {
    return "application/json";
  }

  @Override
  protected HttpRequestBinding getRequestBindings() {
    HttpRequestBinding bindings = new HttpRequestBinding();
    return bindings;
  }

  @Override
  protected HttpResponseBinding getResponseBindings() {
    HttpResponseBinding bindings = new HttpResponseBinding();
    return bindings;
  }
}
