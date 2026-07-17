package com.mobinets.nep.model.useradmin.persistence;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;
import com.querydsl.core.types.dsl.PathInits;


/**
 * QUaAction is a Querydsl query type for UaAction
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QUaAction extends EntityPathBase<UaAction> {

    private static final long serialVersionUID = 352578775L;

    private static final PathInits INITS = PathInits.DIRECT2;

    public static final QUaAction uaAction = new QUaAction("uaAction");

    public final StringPath actionName = createString("actionName");

    public final DateTimePath<java.util.Date> changedate = createDateTime("changedate", java.util.Date.class);

    public final NumberPath<Integer> enable = createNumber("enable", Integer.class);

    public final StringPath id = createString("id");

    public final DateTimePath<java.util.Date> insertdate = createDateTime("insertdate", java.util.Date.class);

    public final QUaActionGroup uaActionGroup;

    public final ListPath<UaActionModuleMembership, QUaActionModuleMembership> uaActionModuleMemberships = this.<UaActionModuleMembership, QUaActionModuleMembership>createList("uaActionModuleMemberships", UaActionModuleMembership.class, QUaActionModuleMembership.class, PathInits.DIRECT2);

    public final ListPath<UaActionPitemMship, QUaActionPitemMship> uaActionPitemMships = this.<UaActionPitemMship, QUaActionPitemMship>createList("uaActionPitemMships", UaActionPitemMship.class, QUaActionPitemMship.class, PathInits.DIRECT2);

    public final QUaFeature uaFeature;

    public final ListPath<UaPermissionRule, QUaPermissionRule> uaPermissionRules = this.<UaPermissionRule, QUaPermissionRule>createList("uaPermissionRules", UaPermissionRule.class, QUaPermissionRule.class, PathInits.DIRECT2);

    public final ListPath<UaUserEvent, QUaUserEvent> uaUserEvents = this.<UaUserEvent, QUaUserEvent>createList("uaUserEvents", UaUserEvent.class, QUaUserEvent.class, PathInits.DIRECT2);

    public QUaAction(String variable) {
        this(UaAction.class, forVariable(variable), INITS);
    }

    public QUaAction(Path<? extends UaAction> path) {
        this(path.getType(), path.getMetadata(), PathInits.getFor(path.getMetadata(), INITS));
    }

    public QUaAction(PathMetadata metadata) {
        this(metadata, PathInits.getFor(metadata, INITS));
    }

    public QUaAction(PathMetadata metadata, PathInits inits) {
        this(UaAction.class, metadata, inits);
    }

    public QUaAction(Class<? extends UaAction> type, PathMetadata metadata, PathInits inits) {
        super(type, metadata, inits);
        this.uaActionGroup = inits.isInitialized("uaActionGroup") ? new QUaActionGroup(forProperty("uaActionGroup")) : null;
        this.uaFeature = inits.isInitialized("uaFeature") ? new QUaFeature(forProperty("uaFeature"), inits.get("uaFeature")) : null;
    }

}

