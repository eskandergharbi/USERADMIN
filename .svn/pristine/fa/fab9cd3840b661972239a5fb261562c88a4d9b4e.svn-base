package com.mobinets.nep.model.useradmin.persistence;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;
import com.querydsl.core.types.dsl.PathInits;


/**
 * QUaUserEvent is a Querydsl query type for UaUserEvent
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QUaUserEvent extends EntityPathBase<UaUserEvent> {

    private static final long serialVersionUID = -1698349234L;

    private static final PathInits INITS = PathInits.DIRECT2;

    public static final QUaUserEvent uaUserEvent = new QUaUserEvent("uaUserEvent");

    public final StringPath actionCategory = createString("actionCategory");

    public final StringPath details = createString("details");

    public final DateTimePath<java.util.Date> eventdate = createDateTime("eventdate", java.util.Date.class);

    public final StringPath id = createString("id");

    public final StringPath moduleId = createString("moduleId");

    public final StringPath objectName = createString("objectName");

    public final StringPath objectType = createString("objectType");

    public final StringPath projetName = createString("projetName");

    public final StringPath regionName = createString("regionName");

    public final QUaAction uaAction;

    public final StringPath userName = createString("userName");

    public final StringPath versionName = createString("versionName");

    public final StringPath zoneName = createString("zoneName");

    public QUaUserEvent(String variable) {
        this(UaUserEvent.class, forVariable(variable), INITS);
    }

    public QUaUserEvent(Path<? extends UaUserEvent> path) {
        this(path.getType(), path.getMetadata(), PathInits.getFor(path.getMetadata(), INITS));
    }

    public QUaUserEvent(PathMetadata metadata) {
        this(metadata, PathInits.getFor(metadata, INITS));
    }

    public QUaUserEvent(PathMetadata metadata, PathInits inits) {
        this(UaUserEvent.class, metadata, inits);
    }

    public QUaUserEvent(Class<? extends UaUserEvent> type, PathMetadata metadata, PathInits inits) {
        super(type, metadata, inits);
        this.uaAction = inits.isInitialized("uaAction") ? new QUaAction(forProperty("uaAction"), inits.get("uaAction")) : null;
    }

}

