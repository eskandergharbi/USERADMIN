package com.mobinets.nep.model.useradmin.persistence;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;
import com.querydsl.core.types.dsl.PathInits;


/**
 * QUaPackageDependency is a Querydsl query type for UaPackageDependency
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QUaPackageDependency extends EntityPathBase<UaPackageDependency> {

    private static final long serialVersionUID = -1422813456L;

    private static final PathInits INITS = PathInits.DIRECT2;

    public static final QUaPackageDependency uaPackageDependency = new QUaPackageDependency("uaPackageDependency");

    public final StringPath id = createString("id");

    public final QUaPackage uaPackageDest;

    public final QUaPackage uaPackageSrc;

    public QUaPackageDependency(String variable) {
        this(UaPackageDependency.class, forVariable(variable), INITS);
    }

    public QUaPackageDependency(Path<? extends UaPackageDependency> path) {
        this(path.getType(), path.getMetadata(), PathInits.getFor(path.getMetadata(), INITS));
    }

    public QUaPackageDependency(PathMetadata metadata) {
        this(metadata, PathInits.getFor(metadata, INITS));
    }

    public QUaPackageDependency(PathMetadata metadata, PathInits inits) {
        this(UaPackageDependency.class, metadata, inits);
    }

    public QUaPackageDependency(Class<? extends UaPackageDependency> type, PathMetadata metadata, PathInits inits) {
        super(type, metadata, inits);
        this.uaPackageDest = inits.isInitialized("uaPackageDest") ? new QUaPackage(forProperty("uaPackageDest")) : null;
        this.uaPackageSrc = inits.isInitialized("uaPackageSrc") ? new QUaPackage(forProperty("uaPackageSrc")) : null;
    }

}

