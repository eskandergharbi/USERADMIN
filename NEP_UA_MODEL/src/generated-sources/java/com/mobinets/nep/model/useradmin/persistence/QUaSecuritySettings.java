package com.mobinets.nep.model.useradmin.persistence;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QUaSecuritySettings is a Querydsl query type for UaSecuritySettings
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QUaSecuritySettings extends EntityPathBase<UaSecuritySettings> {

    private static final long serialVersionUID = -635719452L;

    public static final QUaSecuritySettings uaSecuritySettings = new QUaSecuritySettings("uaSecuritySettings");

    public final StringPath groupSearchBase = createString("groupSearchBase");

    public final NumberPath<Integer> id = createNumber("id", Integer.class);

    public final NumberPath<Integer> ldapEnabled = createNumber("ldapEnabled", Integer.class);

    public final StringPath ldapServer = createString("ldapServer");

    public final StringPath managerDN = createString("managerDN");

    public final StringPath managerPassword = createString("managerPassword");

    public final StringPath userSearchBase = createString("userSearchBase");

    public final StringPath userSearchFilter = createString("userSearchFilter");

    public QUaSecuritySettings(String variable) {
        super(UaSecuritySettings.class, forVariable(variable));
    }

    public QUaSecuritySettings(Path<? extends UaSecuritySettings> path) {
        super(path.getType(), path.getMetadata());
    }

    public QUaSecuritySettings(PathMetadata metadata) {
        super(UaSecuritySettings.class, metadata);
    }

}

