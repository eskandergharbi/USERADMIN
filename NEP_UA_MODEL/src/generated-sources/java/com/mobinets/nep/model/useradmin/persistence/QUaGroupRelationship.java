package com.mobinets.nep.model.useradmin.persistence;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;
import com.querydsl.core.types.dsl.PathInits;


/**
 * QUaGroupRelationship is a Querydsl query type for UaGroupRelationship
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QUaGroupRelationship extends EntityPathBase<UaGroupRelationship> {

    private static final long serialVersionUID = -2134651626L;

    private static final PathInits INITS = PathInits.DIRECT2;

    public static final QUaGroupRelationship uaGroupRelationship = new QUaGroupRelationship("uaGroupRelationship");

    public final DateTimePath<java.util.Date> changedate = createDateTime("changedate", java.util.Date.class);

    public final StringPath id = createString("id");

    public final DateTimePath<java.util.Date> insertdate = createDateTime("insertdate", java.util.Date.class);

    public final QUaGroup uaFromGroup;

    public final QUaRelationshipType uaRelationshipType;

    public final QUaGroup uaToGroup;

    public QUaGroupRelationship(String variable) {
        this(UaGroupRelationship.class, forVariable(variable), INITS);
    }

    public QUaGroupRelationship(Path<? extends UaGroupRelationship> path) {
        this(path.getType(), path.getMetadata(), PathInits.getFor(path.getMetadata(), INITS));
    }

    public QUaGroupRelationship(PathMetadata metadata) {
        this(metadata, PathInits.getFor(metadata, INITS));
    }

    public QUaGroupRelationship(PathMetadata metadata, PathInits inits) {
        this(UaGroupRelationship.class, metadata, inits);
    }

    public QUaGroupRelationship(Class<? extends UaGroupRelationship> type, PathMetadata metadata, PathInits inits) {
        super(type, metadata, inits);
        this.uaFromGroup = inits.isInitialized("uaFromGroup") ? new QUaGroup(forProperty("uaFromGroup")) : null;
        this.uaRelationshipType = inits.isInitialized("uaRelationshipType") ? new QUaRelationshipType(forProperty("uaRelationshipType")) : null;
        this.uaToGroup = inits.isInitialized("uaToGroup") ? new QUaGroup(forProperty("uaToGroup")) : null;
    }

}

