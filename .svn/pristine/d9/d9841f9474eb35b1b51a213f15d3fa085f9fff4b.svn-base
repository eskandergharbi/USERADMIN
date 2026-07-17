package com.mobinets.nep.model.useradmin.persistence;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;
import com.querydsl.core.types.dsl.PathInits;


/**
 * QUaGroup is a Querydsl query type for UaGroup
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QUaGroup extends EntityPathBase<UaGroup> {

    private static final long serialVersionUID = 1818472382L;

    public static final QUaGroup uaGroup = new QUaGroup("uaGroup");

    public final DateTimePath<java.util.Date> changedate = createDateTime("changedate", java.util.Date.class);

    public final NumberPath<Integer> enable = createNumber("enable", Integer.class);

    public final StringPath groupName = createString("groupName");

    public final StringPath id = createString("id");

    public final DateTimePath<java.util.Date> insertdate = createDateTime("insertdate", java.util.Date.class);

    public final ListPath<UaAccessRole, QUaAccessRole> uaAccessRoles = this.<UaAccessRole, QUaAccessRole>createList("uaAccessRoles", UaAccessRole.class, QUaAccessRole.class, PathInits.DIRECT2);

    public final ListPath<UaPermissionRule, QUaPermissionRule> uaPermissionRules = this.<UaPermissionRule, QUaPermissionRule>createList("uaPermissionRules", UaPermissionRule.class, QUaPermissionRule.class, PathInits.DIRECT2);

    public final ListPath<UaUserMembership, QUaUserMembership> uaUserMemberships = this.<UaUserMembership, QUaUserMembership>createList("uaUserMemberships", UaUserMembership.class, QUaUserMembership.class, PathInits.DIRECT2);

    public QUaGroup(String variable) {
        super(UaGroup.class, forVariable(variable));
    }

    public QUaGroup(Path<? extends UaGroup> path) {
        super(path.getType(), path.getMetadata());
    }

    public QUaGroup(PathMetadata metadata) {
        super(UaGroup.class, metadata);
    }

}

