package com.mulesoft.connectors.canvas.internal.operation.refinement;

import com.mulesoft.connectors.canvas.internal.operation.base.PostCoursesCourseIdSectionsOperationBase;
import org.mule.runtime.api.el.ExpressionLanguage;

/** Middle part of the Operation. Can be used by the user to add custom code into the operation. */
public class PostCoursesCourseIdSectionsOperationRefinement
    extends PostCoursesCourseIdSectionsOperationBase {
  public PostCoursesCourseIdSectionsOperationRefinement() {
    super();
  }

  public PostCoursesCourseIdSectionsOperationRefinement(ExpressionLanguage arg0) {
    super(arg0);
  }
}
