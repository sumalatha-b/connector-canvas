package com.mulesoft.connectors.canvas.internal.connection.provider;

import com.mulesoft.connectors.canvas.internal.connection.provider.refinement.AuthorizationConnectionProviderRefinement;
import org.mule.runtime.extension.api.annotation.Alias;
import org.mule.runtime.extension.api.annotation.param.display.DisplayName;

/**
 * This is the last layer of the connection provider generation gap pattern. It is what finally gets
 * exposed as the connection provider, including all customizations made in the refinement layer.
 */
@Alias("authorization")
@DisplayName("Authorization Connection Provider")
public class AuthorizationConnectionProvider extends AuthorizationConnectionProviderRefinement {}
