package com.mulesoft.connectors.canvas.internal.config;

import com.mulesoft.connectors.canvas.internal.config.refinement.CanvasConfigurationRefinement;
import com.mulesoft.connectors.canvas.internal.connection.provider.AuthorizationConnectionProvider;
import com.mulesoft.connectors.canvas.internal.operation.DeleteCoursesIdOperation;
import com.mulesoft.connectors.canvas.internal.operation.DeleteSectionsIdCrosslistOperation;
import com.mulesoft.connectors.canvas.internal.operation.DeleteSectionsIdOperation;
import com.mulesoft.connectors.canvas.internal.operation.GetAccountsAccountIdUsersOperation;
import com.mulesoft.connectors.canvas.internal.operation.GetCoursesCourseIdBulkUserProgressOperation;
import com.mulesoft.connectors.canvas.internal.operation.GetCoursesCourseIdSearchUsersOperation;
import com.mulesoft.connectors.canvas.internal.operation.GetCoursesCourseIdSectionsIdOperation;
import com.mulesoft.connectors.canvas.internal.operation.GetCoursesCourseIdSectionsOperation;
import com.mulesoft.connectors.canvas.internal.operation.GetCoursesCourseIdUsersIdOperation;
import com.mulesoft.connectors.canvas.internal.operation.GetCoursesCourseIdUsersUserIdProgressOperation;
import com.mulesoft.connectors.canvas.internal.operation.GetCoursesIdOperation;
import com.mulesoft.connectors.canvas.internal.operation.GetUsersIdOperation;
import com.mulesoft.connectors.canvas.internal.operation.GetUsersSelfUpcomingEventsOperation;
import com.mulesoft.connectors.canvas.internal.operation.GetUsersUserIdCoursesOperation;
import com.mulesoft.connectors.canvas.internal.operation.GetUsersUserIdMissingSubmissionsOperation;
import com.mulesoft.connectors.canvas.internal.operation.PostAccountsAccountIdCoursesOperation;
import com.mulesoft.connectors.canvas.internal.operation.PostAccountsAccountIdUsersOperation;
import com.mulesoft.connectors.canvas.internal.operation.PostCoursesCourseIdSectionsOperation;
import com.mulesoft.connectors.canvas.internal.operation.PostSectionsIdCrosslistNewCourseIdOperation;
import com.mulesoft.connectors.canvas.internal.operation.PutCoursesIdOperation;
import com.mulesoft.connectors.canvas.internal.operation.PutSectionsIdOperation;
import com.mulesoft.connectors.canvas.internal.operation.PutUsersIdOperation;
import org.mule.runtime.extension.api.annotation.Configuration;
import org.mule.runtime.extension.api.annotation.Operations;
import org.mule.runtime.extension.api.annotation.connectivity.ConnectionProviders;
import org.mule.sdk.api.annotation.JavaVersionSupport;
import org.mule.sdk.api.meta.JavaVersion;

@Configuration
@Operations({
  GetUsersIdOperation.class,
  PutUsersIdOperation.class,
  GetCoursesIdOperation.class,
  DeleteCoursesIdOperation.class,
  PutCoursesIdOperation.class,
  PostAccountsAccountIdCoursesOperation.class,
  GetAccountsAccountIdUsersOperation.class,
  PostAccountsAccountIdUsersOperation.class,
  GetUsersSelfUpcomingEventsOperation.class,
  GetUsersUserIdMissingSubmissionsOperation.class,
  GetCoursesCourseIdSearchUsersOperation.class,
  GetCoursesCourseIdUsersIdOperation.class,
  GetUsersUserIdCoursesOperation.class,
  GetCoursesCourseIdUsersUserIdProgressOperation.class,
  GetCoursesCourseIdBulkUserProgressOperation.class,
  GetCoursesCourseIdSectionsOperation.class,
  PostCoursesCourseIdSectionsOperation.class,
  GetCoursesCourseIdSectionsIdOperation.class,
  DeleteSectionsIdCrosslistOperation.class,
  DeleteSectionsIdOperation.class,
  PutSectionsIdOperation.class,
  PostSectionsIdCrosslistNewCourseIdOperation.class
})
@ConnectionProviders({AuthorizationConnectionProvider.class})
@JavaVersionSupport({JavaVersion.JAVA_8, JavaVersion.JAVA_11, JavaVersion.JAVA_17})
public class CanvasConfiguration extends CanvasConfigurationRefinement {}
