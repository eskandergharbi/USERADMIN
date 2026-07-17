package com.mobinets.nep.model.useradmin.persistence;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;
import com.querydsl.core.types.dsl.PathInits;


/**
 * QUaUserMembership is a Querydsl query type for UaUserMembership
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QUaUserMembership extends EntityPathBase<UaUserMembership> {

    private static final long serialVersionUID = -643396702L;

    private static final PathInits INITS = PathInits.DIRECT2;

    public static final QUaUserMembership uaUserMembership = new QUaUserMembership("uaUserMembership");

    public final StringPath id = createString("id");

    public final QUaGroup uaGroup;

    public final QUaUser uaUser;

    public QUaUserMembership(String variable) {
        this(UaUserMembership.class, forVariable(variable), INITS);
    }

    public QUaUserMembership(Path<? extends UaUserMembership> path) {
        this(path.getType(), path.getMetadata(), PathInits.getFor(path.getMetadata(), INITS));
    }

    public QUaUserMembership(PathMetadata metadata) {
        this(metadata, PathInits.getFor(metadata, INITS));
    }

    public QUaUserMembership(PathMetadata metadata, PathInits inits) {
        this(UaUserMembership.class, metadata, inits);
    }

    public QUaUserMembership(Class<? extends UaUserMembership> type, PathMetadata metadata, PathInits inits) {
        super(type, metadata, inits);
        this.uaGroup = inits.isInitialized("uaGroup") ? new QUaGroup(forProperty("uaGroup")) : null;
        this.uaUser = inits.isInitialized("uaUser") ? new QUaUser(forProperty("uaUser"), inits.get("uaUser")) : null;
    }

}

