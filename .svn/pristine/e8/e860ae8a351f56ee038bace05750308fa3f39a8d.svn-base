package com.mobinets.nep.model.useradmin.persistence;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;
import com.querydsl.core.types.dsl.PathInits;


/**
 * QUaActionModuleMembership is a Querydsl query type for UaActionModuleMembership
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QUaActionModuleMembership extends EntityPathBase<UaActionModuleMembership> {

    private static final long serialVersionUID = 905483865L;

    private static final PathInits INITS = PathInits.DIRECT2;

    public static final QUaActionModuleMembership uaActionModuleMembership = new QUaActionModuleMembership("uaActionModuleMembership");

    public final StringPath id = createString("id");

    public final QUaAction uaAction;

    public final QUaModule uaModule;

    public QUaActionModuleMembership(String variable) {
        this(UaActionModuleMembership.class, forVariable(variable), INITS);
    }

    public QUaActionModuleMembership(Path<? extends UaActionModuleMembership> path) {
        this(path.getType(), path.getMetadata(), PathInits.getFor(path.getMetadata(), INITS));
    }

    public QUaActionModuleMembership(PathMetadata metadata) {
        this(metadata, PathInits.getFor(metadata, INITS));
    }

    public QUaActionModuleMembership(PathMetadata metadata, PathInits inits) {
        this(UaActionModuleMembership.class, metadata, inits);
    }

    public QUaActionModuleMembership(Class<? extends UaActionModuleMembership> type, PathMetadata metadata, PathInits inits) {
        super(type, metadata, inits);
        this.uaAction = inits.isInitialized("uaAction") ? new QUaAction(forProperty("uaAction"), inits.get("uaAction")) : null;
        this.uaModule = inits.isInitialized("uaModule") ? new QUaModule(forProperty("uaModule")) : null;
    }

}

