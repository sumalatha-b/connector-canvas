package com.mulesoft.connectors.canvas.internal.operation.refinement;

import com.mulesoft.connectors.canvas.internal.operation.base.DeleteSectionsIdOperationBase;
import org.mule.runtime.api.el.ExpressionLanguage;

/** Middle part of the Operation. Can be used by the user to add custom code into the operation. */
public class DeleteSectionsIdOperationRefinement extends DeleteSectionsIdOperationBase {
  public DeleteSectionsIdOperationRefinement() {
    super();
  }

  public DeleteSectionsIdOperationRefinement(ExpressionLanguage arg0) {
    super(arg0);
  }
}
