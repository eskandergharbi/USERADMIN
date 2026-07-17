package com.mobinets.nep.model.useradmin.persistence;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;
import com.querydsl.core.types.dsl.PathInits;


/**
 * QUaFeatureDependency is a Querydsl query type for UaFeatureDependency
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QUaFeatureDependency extends EntityPathBase<UaFeatureDependency> {

    private static final long serialVersionUID = 1053442464L;

    private static final PathInits INITS = PathInits.DIRECT2;

    public static final QUaFeatureDependency uaFeatureDependency = new QUaFeatureDependency("uaFeatureDependency");

    public final StringPath id = createString("id");

    public final QUaFeature uaFeatureDest;

    public final QUaFeature uaFeatureSrc;

    public QUaFeatureDependency(String variable) {
        this(UaFeatureDependency.class, forVariable(variable), INITS);
    }

    public QUaFeatureDependency(Path<? extends UaFeatureDependency> path) {
        this(path.getType(), path.getMetadata(), PathInits.getFor(path.getMetadata(), INITS));
    }

    public QUaFeatureDependency(PathMetadata metadata) {
        this(metadata, PathInits.getFor(metadata, INITS));
    }

    public QUaFeatureDependency(PathMetadata metadata, PathInits inits) {
        this(UaFeatureDependency.class, metadata, inits);
    }

    public QUaFeatureDependency(Class<? extends UaFeatureDependency> type, PathMetadata metadata, PathInits inits) {
        super(type, metadata, inits);
        this.uaFeatureDest = inits.isInitialized("uaFeatureDest") ? new QUaFeature(forProperty("uaFeatureDest"), inits.get("uaFeatureDest")) : null;
        this.uaFeatureSrc = inits.isInitialized("uaFeatureSrc") ? new QUaFeature(forProperty("uaFeatureSrc"), inits.get("uaFeatureSrc")) : null;
    }

}

