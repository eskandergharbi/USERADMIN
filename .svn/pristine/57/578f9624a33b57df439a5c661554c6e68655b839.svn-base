package com.mobinets.nep.model.useradmin.persistence;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;
import com.querydsl.core.types.dsl.PathInits;


/**
 * QUaPackage is a Querydsl query type for UaPackage
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QUaPackage extends EntityPathBase<UaPackage> {

    private static final long serialVersionUID = -1600218683L;

    public static final QUaPackage uaPackage = new QUaPackage("uaPackage");

    public final DateTimePath<java.util.Date> changedate = createDateTime("changedate", java.util.Date.class);

    public final NumberPath<Integer> enable = createNumber("enable", Integer.class);

    public final StringPath id = createString("id");

    public final DateTimePath<java.util.Date> insertdate = createDateTime("insertdate", java.util.Date.class);

    public final NumberPath<Integer> orderIndex = createNumber("orderIndex", Integer.class);

    public final StringPath packageName = createString("packageName");

    public final ListPath<UaFeature, QUaFeature> uaFeatures = this.<UaFeature, QUaFeature>createList("uaFeatures", UaFeature.class, QUaFeature.class, PathInits.DIRECT2);

    public QUaPackage(String variable) {
        super(UaPackage.class, forVariable(variable));
    }

    public QUaPackage(Path<? extends UaPackage> path) {
        super(path.getType(), path.getMetadata());
    }

    public QUaPackage(PathMetadata metadata) {
        super(UaPackage.class, metadata);
    }

}

