package com.mobinets.nep.model.useradmin.persistence;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;
import com.querydsl.core.types.dsl.PathInits;


/**
 * QUaActionPitemMship is a Querydsl query type for UaActionPitemMship
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QUaActionPitemMship extends EntityPathBase<UaActionPitemMship> {

    private static final long serialVersionUID = -1535849827L;

    private static final PathInits INITS = PathInits.DIRECT2;

    public static final QUaActionPitemMship uaActionPitemMship = new QUaActionPitemMship("uaActionPitemMship");

    public final StringPath id = createString("id");

    public final QUaAction uaAction;

    public final QUaPermissionitemtype uaPermissionitemtype;

    public QUaActionPitemMship(String variable) {
        this(UaActionPitemMship.class, forVariable(variable), INITS);
    }

    public QUaActionPitemMship(Path<? extends UaActionPitemMship> path) {
        this(path.getType(), path.getMetadata(), PathInits.getFor(path.getMetadata(), INITS));
    }

    public QUaActionPitemMship(PathMetadata metadata) {
        this(metadata, PathInits.getFor(metadata, INITS));
    }

    public QUaActionPitemMship(PathMetadata metadata, PathInits inits) {
        this(UaActionPitemMship.class, metadata, inits);
    }

    public QUaActionPitemMship(Class<? extends UaActionPitemMship> type, PathMetadata metadata, PathInits inits) {
        super(type, metadata, inits);
        this.uaAction = inits.isInitialized("uaAction") ? new QUaAction(forProperty("uaAction"), inits.get("uaAction")) : null;
        this.uaPermissionitemtype = inits.isInitialized("uaPermissionitemtype") ? new QUaPermissionitemtype(forProperty("uaPermissionitemtype")) : null;
    }

}

