package com.mobinets.nep.model.useradmin.persistence;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;
import com.querydsl.core.types.dsl.PathInits;


/**
 * QUaFeature is a Querydsl query type for UaFeature
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QUaFeature extends EntityPathBase<UaFeature> {

    private static final long serialVersionUID = -1772363659L;

    private static final PathInits INITS = PathInits.DIRECT2;

    public static final QUaFeature uaFeature = new QUaFeature("uaFeature");

    public final DateTimePath<java.util.Date> changedate = createDateTime("changedate", java.util.Date.class);

    public final NumberPath<Integer> enable = createNumber("enable", Integer.class);

    public final StringPath featureName = createString("featureName");

    public final StringPath id = createString("id");

    public final DateTimePath<java.util.Date> insertdate = createDateTime("insertdate", java.util.Date.class);

    public final NumberPath<Integer> orderIndex = createNumber("orderIndex", Integer.class);

    public final ListPath<UaAction, QUaAction> uaActions = this.<UaAction, QUaAction>createList("uaActions", UaAction.class, QUaAction.class, PathInits.DIRECT2);

    public final QUaPackage uaPackage;

    public final QUaTopic uaTopic;

    public QUaFeature(String variable) {
        this(UaFeature.class, forVariable(variable), INITS);
    }

    public QUaFeature(Path<? extends UaFeature> path) {
        this(path.getType(), path.getMetadata(), PathInits.getFor(path.getMetadata(), INITS));
    }

    public QUaFeature(PathMetadata metadata) {
        this(metadata, PathInits.getFor(metadata, INITS));
    }

    public QUaFeature(PathMetadata metadata, PathInits inits) {
        this(UaFeature.class, metadata, inits);
    }

    public QUaFeature(Class<? extends UaFeature> type, PathMetadata metadata, PathInits inits) {
        super(type, metadata, inits);
        this.uaPackage = inits.isInitialized("uaPackage") ? new QUaPackage(forProperty("uaPackage")) : null;
        this.uaTopic = inits.isInitialized("uaTopic") ? new QUaTopic(forProperty("uaTopic")) : null;
    }

}

