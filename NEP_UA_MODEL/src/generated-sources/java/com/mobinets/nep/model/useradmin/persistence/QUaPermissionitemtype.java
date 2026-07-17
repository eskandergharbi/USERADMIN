package com.mobinets.nep.model.useradmin.persistence;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;
import com.querydsl.core.types.dsl.PathInits;


/**
 * QUaPermissionitemtype is a Querydsl query type for UaPermissionitemtype
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QUaPermissionitemtype extends EntityPathBase<UaPermissionitemtype> {

    private static final long serialVersionUID = 1479234749L;

    public static final QUaPermissionitemtype uaPermissionitemtype = new QUaPermissionitemtype("uaPermissionitemtype");

    public final StringPath id = createString("id");

    public final StringPath name = createString("name");

    public final ListPath<UaActionPitemMship, QUaActionPitemMship> uaActionPitemMships = this.<UaActionPitemMship, QUaActionPitemMship>createList("uaActionPitemMships", UaActionPitemMship.class, QUaActionPitemMship.class, PathInits.DIRECT2);

    public QUaPermissionitemtype(String variable) {
        super(UaPermissionitemtype.class, forVariable(variable));
    }

    public QUaPermissionitemtype(Path<? extends UaPermissionitemtype> path) {
        super(path.getType(), path.getMetadata());
    }

    public QUaPermissionitemtype(PathMetadata metadata) {
        super(UaPermissionitemtype.class, metadata);
    }

}

