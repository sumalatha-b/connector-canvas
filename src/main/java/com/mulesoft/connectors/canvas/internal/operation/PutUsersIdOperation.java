package com.mulesoft.connectors.canvas.internal.operation;

import static com.mulesoft.connectivity.rest.commons.internal.RestConstants.CONNECTOR_OVERRIDES;
import static com.mulesoft.connectivity.rest.commons.internal.RestConstants.REQUEST_PARAMETERS_GROUP_NAME;

import com.mulesoft.connectivity.rest.commons.api.configuration.RestConfiguration;
import com.mulesoft.connectivity.rest.commons.api.connection.RestConnection;
import com.mulesoft.connectivity.rest.commons.api.error.RequestErrorTypeProvider;
import com.mulesoft.connectivity.rest.commons.api.operation.ConfigurationOverrides;
import com.mulesoft.connectivity.rest.commons.api.operation.RequestParameters;
import com.mulesoft.connectors.canvas.internal.metadata.HttpResponseAttributesMetadataResolver;
import com.mulesoft.connectors.canvas.internal.metadata.PutUsersIdInputMetadataResolver;
import com.mulesoft.connectors.canvas.internal.metadata.PutUsersIdOutputMetadataResolver;
import com.mulesoft.connectors.canvas.internal.operation.refinement.PutUsersIdOperationRefinement;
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
public class PutUsersIdOperation extends PutUsersIdOperationRefinement {
  public PutUsersIdOperation() {
    super();
  }

  public PutUsersIdOperation(ExpressionLanguage arg0) {
    super(arg0);
  }

  /**
   * Modify an existing user.
   *
   * <p>This operation makes an HTTP PUT request to the /users/{id} endpoint
   *
   * @param config the configuration to use
   * @param connection the connection to use
   * @param idUriParam id
   * @param putUsersIdBody the content to use
   * @param parameters the {@link RequestParameters}
   * @param overrides the {@link ConfigurationOverrides}
   * @param callback the operation's {@link CompletionCallback}
   */
  @Throws(RequestErrorTypeProvider.class)
  @DisplayName("User - Edit a user")
  @Summary("Modify an existing user.")
  @MediaType("application/json")
  @OutputResolver(
      output = PutUsersIdOutputMetadataResolver.class,
      attributes = HttpResponseAttributesMetadataResolver.class)
  public void putUsersId(
      @Config RestConfiguration config,
      @Connection RestConnection connection,
      @DisplayName("id") String idUriParam,
      @Content(primary = true)
          @DisplayName("Body")
          @TypeResolver(PutUsersIdInputMetadataResolver.class)
          TypedValue<InputStream> putUsersIdBody,
      @ParameterGroup(name = REQUEST_PARAMETERS_GROUP_NAME) RequestParameters parameters,
      @ParameterGroup(name = CONNECTOR_OVERRIDES) ConfigurationOverrides overrides,
      CompletionCallback<InputStream, Object> callback) {
    super.putUsersId(
        config, connection, idUriParam, putUsersIdBody, parameters, overrides, callback);
  }
}
