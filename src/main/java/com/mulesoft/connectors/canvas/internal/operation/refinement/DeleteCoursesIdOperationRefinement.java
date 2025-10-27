package com.mulesoft.connectors.canvas.internal.operation.refinement;

import com.mulesoft.connectors.canvas.internal.operation.base.DeleteCoursesIdOperationBase;
import org.mule.runtime.api.el.ExpressionLanguage;

/** Middle part of the Operation. Can be used by the user to add custom code into the operation. */
public class DeleteCoursesIdOperationRefinement extends DeleteCoursesIdOperationBase {
  public DeleteCoursesIdOperationRefinement() {
    super();
  }

  public DeleteCoursesIdOperationRefinement(ExpressionLanguage arg0) {
    super(arg0);
  }
}
