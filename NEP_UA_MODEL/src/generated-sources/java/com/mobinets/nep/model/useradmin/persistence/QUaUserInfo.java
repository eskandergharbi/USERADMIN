package com.mobinets.nep.model.useradmin.persistence;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;
import com.querydsl.core.types.dsl.PathInits;


/**
 * QUaUserInfo is a Querydsl query type for UaUserInfo
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QUaUserInfo extends EntityPathBase<UaUserInfo> {

    private static final long serialVersionUID = 915157370L;

    public static final QUaUserInfo uaUserInfo = new QUaUserInfo("uaUserInfo");

    public final StringPath adresse = createString("adresse");

    public final StringPath email = createString("email");

    public final StringPath filepath = createString("filepath");

    public final StringPath firstName = createString("firstName");

    public final StringPath id = createString("id");

    public final StringPath lastName = createString("lastName");

    public final StringPath tel = createString("tel");

    public final ListPath<UaUser, QUaUser> uaUsers = this.<UaUser, QUaUser>createList("uaUsers", UaUser.class, QUaUser.class, PathInits.DIRECT2);

    public QUaUserInfo(String variable) {
        super(UaUserInfo.class, forVariable(variable));
    }

    public QUaUserInfo(Path<? extends UaUserInfo> path) {
        super(path.getType(), path.getMetadata());
    }

    public QUaUserInfo(PathMetadata metadata) {
        super(UaUserInfo.class, metadata);
    }

}

