package com.mulesoft.connectors.canvas.internal.operation.refinement;

import com.mulesoft.connectors.canvas.internal.operation.base.GetAccountsAccountIdUsersOperationBase;
import org.mule.runtime.api.el.ExpressionLanguage;

/** Middle part of the Operation. Can be used by the user to add custom code into the operation. */
public class GetAccountsAccountIdUsersOperationRefinement
    extends GetAccountsAccountIdUsersOperationBase {
  public GetAccountsAccountIdUsersOperationRefinement() {
    super();
  }

  public GetAccountsAccountIdUsersOperationRefinement(ExpressionLanguage arg0) {
    super(arg0);
  }
}
