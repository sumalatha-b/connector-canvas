package com.mulesoft.connectors.canvas.internal.operation.refinement;

import com.mulesoft.connectors.canvas.internal.operation.base.GetCoursesCourseIdBulkUserProgressOperationBase;
import org.mule.runtime.api.el.ExpressionLanguage;

/** Middle part of the Operation. Can be used by the user to add custom code into the operation. */
public class GetCoursesCourseIdBulkUserProgressOperationRefinement
    extends GetCoursesCourseIdBulkUserProgressOperationBase {
  public GetCoursesCourseIdBulkUserProgressOperationRefinement() {
    super();
  }

  public GetCoursesCourseIdBulkUserProgressOperationRefinement(ExpressionLanguage arg0) {
    super(arg0);
  }
}
