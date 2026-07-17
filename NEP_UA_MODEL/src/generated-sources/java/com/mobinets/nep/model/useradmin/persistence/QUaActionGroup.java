package com.mobinets.nep.model.useradmin.persistence;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;
import com.querydsl.core.types.dsl.PathInits;


/**
 * QUaActionGroup is a Querydsl query type for UaActionGroup
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QUaActionGroup extends EntityPathBase<UaActionGroup> {

    private static final long serialVersionUID = -1081112600L;

    public static final QUaActionGroup uaActionGroup = new QUaActionGroup("uaActionGroup");

    public final DateTimePath<java.util.Date> changedate = createDateTime("changedate", java.util.Date.class);

    public final NumberPath<Integer> enable = createNumber("enable", Integer.class);

    public final StringPath groupActionName = createString("groupActionName");

    public final StringPath id = createString("id");

    public final DateTimePath<java.util.Date> insertdate = createDateTime("insertdate", java.util.Date.class);

    public final ListPath<UaAction, QUaAction> uaActions = this.<UaAction, QUaAction>createList("uaActions", UaAction.class, QUaAction.class, PathInits.DIRECT2);

    public final ListPath<UaPermissionRule, QUaPermissionRule> uaPermissionRules = this.<UaPermissionRule, QUaPermissionRule>createList("uaPermissionRules", UaPermissionRule.class, QUaPermissionRule.class, PathInits.DIRECT2);

    public QUaActionGroup(String variable) {
        super(UaActionGroup.class, forVariable(variable));
    }

    public QUaActionGroup(Path<? extends UaActionGroup> path) {
        super(path.getType(), path.getMetadata());
    }

    public QUaActionGroup(PathMetadata metadata) {
        super(UaActionGroup.class, metadata);
    }

}

