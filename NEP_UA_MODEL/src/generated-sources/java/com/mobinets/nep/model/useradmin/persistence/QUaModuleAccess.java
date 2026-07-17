package com.mobinets.nep.model.useradmin.persistence;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;
import com.querydsl.core.types.dsl.PathInits;


/**
 * QUaModuleAccess is a Querydsl query type for UaModuleAccess
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QUaModuleAccess extends EntityPathBase<UaModuleAccess> {

    private static final long serialVersionUID = 423229649L;

    public static final QUaModuleAccess uaModuleAccess = new QUaModuleAccess("uaModuleAccess");

    public final StringPath id = createString("id");

    public final StringPath name = createString("name");

    public final ListPath<UaAccessRole, QUaAccessRole> uaAccessRoles = this.<UaAccessRole, QUaAccessRole>createList("uaAccessRoles", UaAccessRole.class, QUaAccessRole.class, PathInits.DIRECT2);

    public QUaModuleAccess(String variable) {
        super(UaModuleAccess.class, forVariable(variable));
    }

    public QUaModuleAccess(Path<? extends UaModuleAccess> path) {
        super(path.getType(), path.getMetadata());
    }

    public QUaModuleAccess(PathMetadata metadata) {
        super(UaModuleAccess.class, metadata);
    }

}

