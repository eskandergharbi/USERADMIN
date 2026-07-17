package com.mobinets.nep.model.useradmin.persistence;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QUaLightAction is a Querydsl query type for UaLightAction
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QUaLightAction extends EntityPathBase<UaLightAction> {

    private static final long serialVersionUID = -1392409365L;

    public static final QUaLightAction uaLightAction = new QUaLightAction("uaLightAction");

    public final BooleanPath enabled = createBoolean("enabled");

    public final StringPath group = createString("group");

    public final StringPath id = createString("id");

    public QUaLightAction(String variable) {
        super(UaLightAction.class, forVariable(variable));
    }

    public QUaLightAction(Path<? extends UaLightAction> path) {
        super(path.getType(), path.getMetadata());
    }

    public QUaLightAction(PathMetadata metadata) {
        super(UaLightAction.class, metadata);
    }

}

