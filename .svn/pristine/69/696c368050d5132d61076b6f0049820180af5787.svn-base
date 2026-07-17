package com.mobinets.nep.model.useradmin.persistence;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;
import com.querydsl.core.types.dsl.PathInits;


/**
 * QUaPermissionRule is a Querydsl query type for UaPermissionRule
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QUaPermissionRule extends EntityPathBase<UaPermissionRule> {

    private static final long serialVersionUID = -1495822580L;

    private static final PathInits INITS = PathInits.DIRECT2;

    public static final QUaPermissionRule uaPermissionRule = new QUaPermissionRule("uaPermissionRule");

    public final NumberPath<Integer> deny = createNumber("deny", Integer.class);

    public final StringPath description = createString("description");

    public final StringPath id = createString("id");

    public final StringPath moduleId = createString("moduleId");

    public final StringPath permissionItemId = createString("permissionItemId");

    public final StringPath permissionItemName = createString("permissionItemName");

    public final StringPath permissionItemType = createString("permissionItemType");

    public final QUaAction uaAction;

    public final QUaActionGroup uaActionGroup;

    public final QUaGroup uaGroup;

    public final QUaUser uaUser;

    public QUaPermissionRule(String variable) {
        this(UaPermissionRule.class, forVariable(variable), INITS);
    }

    public QUaPermissionRule(Path<? extends UaPermissionRule> path) {
        this(path.getType(), path.getMetadata(), PathInits.getFor(path.getMetadata(), INITS));
    }

    public QUaPermissionRule(PathMetadata metadata) {
        this(metadata, PathInits.getFor(metadata, INITS));
    }

    public QUaPermissionRule(PathMetadata metadata, PathInits inits) {
        this(UaPermissionRule.class, metadata, inits);
    }

    public QUaPermissionRule(Class<? extends UaPermissionRule> type, PathMetadata metadata, PathInits inits) {
        super(type, metadata, inits);
        this.uaAction = inits.isInitialized("uaAction") ? new QUaAction(forProperty("uaAction"), inits.get("uaAction")) : null;
        this.uaActionGroup = inits.isInitialized("uaActionGroup") ? new QUaActionGroup(forProperty("uaActionGroup")) : null;
        this.uaGroup = inits.isInitialized("uaGroup") ? new QUaGroup(forProperty("uaGroup")) : null;
        this.uaUser = inits.isInitialized("uaUser") ? new QUaUser(forProperty("uaUser"), inits.get("uaUser")) : null;
    }

}

