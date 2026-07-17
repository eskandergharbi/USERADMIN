package com.mobinets.nep.model.useradmin.persistence;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;
import com.querydsl.core.types.dsl.PathInits;


/**
 * QUaModule is a Querydsl query type for UaModule
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QUaModule extends EntityPathBase<UaModule> {

    private static final long serialVersionUID = 706745613L;

    public static final QUaModule uaModule = new QUaModule("uaModule");

    public final StringPath id = createString("id");

    public final StringPath moduleName = createString("moduleName");

    public final ListPath<UaAccessRole, QUaAccessRole> uaAccessRoles = this.<UaAccessRole, QUaAccessRole>createList("uaAccessRoles", UaAccessRole.class, QUaAccessRole.class, PathInits.DIRECT2);

    public final ListPath<UaActionModuleMembership, QUaActionModuleMembership> uaActionModuleMemberships = this.<UaActionModuleMembership, QUaActionModuleMembership>createList("uaActionModuleMemberships", UaActionModuleMembership.class, QUaActionModuleMembership.class, PathInits.DIRECT2);

    public QUaModule(String variable) {
        super(UaModule.class, forVariable(variable));
    }

    public QUaModule(Path<? extends UaModule> path) {
        super(path.getType(), path.getMetadata());
    }

    public QUaModule(PathMetadata metadata) {
        super(UaModule.class, metadata);
    }

}

