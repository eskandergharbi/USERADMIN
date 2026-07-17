package com.mobinets.nep.model.useradmin.persistence;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;
import com.querydsl.core.types.dsl.PathInits;


/**
 * QUaUserAdditionalInfo is a Querydsl query type for UaUserAdditionalInfo
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QUaUserAdditionalInfo extends EntityPathBase<UaUserAdditionalInfo> {

    private static final long serialVersionUID = 947364673L;

    private static final PathInits INITS = PathInits.DIRECT2;

    public static final QUaUserAdditionalInfo uaUserAdditionalInfo = new QUaUserAdditionalInfo("uaUserAdditionalInfo");

    public final QUaUserAdditionalInfoField field;

    public final StringPath id = createString("id");

    public final StringPath userId = createString("userId");

    public final StringPath value = createString("value");

    public QUaUserAdditionalInfo(String variable) {
        this(UaUserAdditionalInfo.class, forVariable(variable), INITS);
    }

    public QUaUserAdditionalInfo(Path<? extends UaUserAdditionalInfo> path) {
        this(path.getType(), path.getMetadata(), PathInits.getFor(path.getMetadata(), INITS));
    }

    public QUaUserAdditionalInfo(PathMetadata metadata) {
        this(metadata, PathInits.getFor(metadata, INITS));
    }

    public QUaUserAdditionalInfo(PathMetadata metadata, PathInits inits) {
        this(UaUserAdditionalInfo.class, metadata, inits);
    }

    public QUaUserAdditionalInfo(Class<? extends UaUserAdditionalInfo> type, PathMetadata metadata, PathInits inits) {
        super(type, metadata, inits);
        this.field = inits.isInitialized("field") ? new QUaUserAdditionalInfoField(forProperty("field")) : null;
    }

}

