package com.mulesoft.connectors.canvas.internal.operation;

import static com.mulesoft.connectivity.rest.commons.internal.RestConstants.CONNECTOR_OVERRIDES;
import static com.mulesoft.connectivity.rest.commons.internal.RestConstants.REQUEST_PARAMETERS_GROUP_NAME;

import com.mulesoft.connectivity.rest.commons.api.configuration.RestConfiguration;
import com.mulesoft.connectivity.rest.commons.api.connection.RestConnection;
import com.mulesoft.connectivity.rest.commons.api.error.RequestErrorTypeProvider;
import com.mulesoft.connectivity.rest.commons.api.operation.ConfigurationOverrides;
import com.mulesoft.connectivity.rest.commons.api.operation.RequestParameters;
import com.mulesoft.connectors.canvas.internal.metadata.HttpResponseAttributesMetadataResolver;
import com.mulesoft.connectors.canvas.internal.metadata.PostAccountsAccountIdUsersInputMetadataResolver;
import com.mulesoft.connectors.canvas.internal.metadata.PostAccountsAccountIdUsersOutputMetadataResolver;
import com.mulesoft.connectors.canvas.internal.operation.refinement.PostAccountsAccountIdUsersOperationRefinement;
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
public class PostAccountsAccountIdUsersOperation
    extends PostAccountsAccountIdUsersOperationRefinement {
  public PostAccountsAccountIdUsersOperation() {
    super();
  }

  public PostAccountsAccountIdUsersOperation(ExpressionLanguage arg0) {
    super(arg0);
  }

  /**
   * Create and return a new user and pseudonym for an account.
   *
   * <p>This operation makes an HTTP POST request to the /accounts/{account_id}/users endpoint
   *
   * @param config the configuration to use
   * @param connection the connection to use
   * @param accountIdUriParam Account id
   * @param postAccountsAccountIdUsersBody the content to use
   * @param parameters the {@link RequestParameters}
   * @param overrides the {@link ConfigurationOverrides}
   * @param callback the operation's {@link CompletionCallback}
   */
  @Throws(RequestErrorTypeProvider.class)
  @DisplayName("User - Create a user")
  @Summary("Create and return a new user and pseudonym for an account.")
  @MediaType("application/json")
  @OutputResolver(
      output = PostAccountsAccountIdUsersOutputMetadataResolver.class,
      attributes = HttpResponseAttributesMetadataResolver.class)
  public void postAccountsAccountIdUsers(
      @Config RestConfiguration config,
      @Connection RestConnection connection,
      @DisplayName("Account id") String accountIdUriParam,
      @Content(primary = true)
          @DisplayName("Body")
          @TypeResolver(PostAccountsAccountIdUsersInputMetadataResolver.class)
          TypedValue<InputStream> postAccountsAccountIdUsersBody,
      @ParameterGroup(name = REQUEST_PARAMETERS_GROUP_NAME) RequestParameters parameters,
      @ParameterGroup(name = CONNECTOR_OVERRIDES) ConfigurationOverrides overrides,
      CompletionCallback<InputStream, Object> callback) {
    super.postAccountsAccountIdUsers(
        config,
        connection,
        accountIdUriParam,
        postAccountsAccountIdUsersBody,
        parameters,
        overrides,
        callback);
  }
}
