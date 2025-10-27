package com.mulesoft.connectors.canvas.internal.operation.refinement;

import com.mulesoft.connectors.canvas.internal.operation.base.GetCoursesCourseIdUsersIdOperationBase;
import org.mule.runtime.api.el.ExpressionLanguage;

/** Middle part of the Operation. Can be used by the user to add custom code into the operation. */
public class GetCoursesCourseIdUsersIdOperationRefinement
    extends GetCoursesCourseIdUsersIdOperationBase {
  public GetCoursesCourseIdUsersIdOperationRefinement() {
    super();
  }

  public GetCoursesCourseIdUsersIdOperationRefinement(ExpressionLanguage arg0) {
    super(arg0);
  }
}
