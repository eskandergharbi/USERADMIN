package com.mobinets.nep.model.useradmin.persistence;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;
import com.querydsl.core.types.dsl.PathInits;


/**
 * QUaAccessRole is a Querydsl query type for UaAccessRole
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QUaAccessRole extends EntityPathBase<UaAccessRole> {

    private static final long serialVersionUID = 850890267L;

    private static final PathInits INITS = PathInits.DIRECT2;

    public static final QUaAccessRole uaAccessRole = new QUaAccessRole("uaAccessRole");

    public final StringPath id = createString("id");

    public final QUaGroup uaGroup;

    public final QUaModule uaModule;

    public final QUaModuleAccess uaModuleAccess;

    public final QUaUser uaUser;

    public QUaAccessRole(String variable) {
        this(UaAccessRole.class, forVariable(variable), INITS);
    }

    public QUaAccessRole(Path<? extends UaAccessRole> path) {
        this(path.getType(), path.getMetadata(), PathInits.getFor(path.getMetadata(), INITS));
    }

    public QUaAccessRole(PathMetadata metadata) {
        this(metadata, PathInits.getFor(metadata, INITS));
    }

    public QUaAccessRole(PathMetadata metadata, PathInits inits) {
        this(UaAccessRole.class, metadata, inits);
    }

    public QUaAccessRole(Class<? extends UaAccessRole> type, PathMetadata metadata, PathInits inits) {
        super(type, metadata, inits);
        this.uaGroup = inits.isInitialized("uaGroup") ? new QUaGroup(forProperty("uaGroup")) : null;
        this.uaModule = inits.isInitialized("uaModule") ? new QUaModule(forProperty("uaModule")) : null;
        this.uaModuleAccess = inits.isInitialized("uaModuleAccess") ? new QUaModuleAccess(forProperty("uaModuleAccess")) : null;
        this.uaUser = inits.isInitialized("uaUser") ? new QUaUser(forProperty("uaUser"), inits.get("uaUser")) : null;
    }

}

