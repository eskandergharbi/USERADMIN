package com.mobinets.nep.model.useradmin.persistence;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;
import com.querydsl.core.types.dsl.PathInits;


/**
 * QUaUser is a Querydsl query type for UaUser
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QUaUser extends EntityPathBase<UaUser> {

    private static final long serialVersionUID = -1880584532L;

    private static final PathInits INITS = PathInits.DIRECT2;

    public static final QUaUser uaUser = new QUaUser("uaUser");

    public final DateTimePath<java.util.Date> changedate = createDateTime("changedate", java.util.Date.class);

    public final NumberPath<Integer> enable = createNumber("enable", Integer.class);

    public final StringPath id = createString("id");

    public final DateTimePath<java.util.Date> insertdate = createDateTime("insertdate", java.util.Date.class);

    public final StringPath password = createString("password");

    public final ListPath<UaAccessRole, QUaAccessRole> uaAccessRoles = this.<UaAccessRole, QUaAccessRole>createList("uaAccessRoles", UaAccessRole.class, QUaAccessRole.class, PathInits.DIRECT2);

    public final ListPath<UaPermissionRule, QUaPermissionRule> uaPermissionRules = this.<UaPermissionRule, QUaPermissionRule>createList("uaPermissionRules", UaPermissionRule.class, QUaPermissionRule.class, PathInits.DIRECT2);

    public final QUaUserInfo uaUserInfo;

    public final ListPath<UaUserMembership, QUaUserMembership> uaUserMemberships = this.<UaUserMembership, QUaUserMembership>createList("uaUserMemberships", UaUserMembership.class, QUaUserMembership.class, PathInits.DIRECT2);

    public final StringPath userName = createString("userName");

    public final EnumPath<com.mobinets.toolbox.ua.UserTypeEnum> userType = createEnum("userType", com.mobinets.toolbox.ua.UserTypeEnum.class);

    public QUaUser(String variable) {
        this(UaUser.class, forVariable(variable), INITS);
    }

    public QUaUser(Path<? extends UaUser> path) {
        this(path.getType(), path.getMetadata(), PathInits.getFor(path.getMetadata(), INITS));
    }

    public QUaUser(PathMetadata metadata) {
        this(metadata, PathInits.getFor(metadata, INITS));
    }

    public QUaUser(PathMetadata metadata, PathInits inits) {
        this(UaUser.class, metadata, inits);
    }

    public QUaUser(Class<? extends UaUser> type, PathMetadata metadata, PathInits inits) {
        super(type, metadata, inits);
        this.uaUserInfo = inits.isInitialized("uaUserInfo") ? new QUaUserInfo(forProperty("uaUserInfo")) : null;
    }

}

