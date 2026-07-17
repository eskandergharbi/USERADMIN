package com.mobinets.nep.model.useradmin.persistence;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QUaPermissionItem is a Querydsl query type for UaPermissionItem
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QUaPermissionItem extends EntityPathBase<UaPermissionItem> {

    private static final long serialVersionUID = -1496091869L;

    public static final QUaPermissionItem uaPermissionItem = new QUaPermissionItem("uaPermissionItem");

    public final StringPath id = createString("id");

    public final StringPath name = createString("name");

    public final EnumPath<com.mobinets.toolbox.ua.PermissionItemType> type = createEnum("type", com.mobinets.toolbox.ua.PermissionItemType.class);

    public QUaPermissionItem(String variable) {
        super(UaPermissionItem.class, forVariable(variable));
    }

    public QUaPermissionItem(Path<? extends UaPermissionItem> path) {
        super(path.getType(), path.getMetadata());
    }

    public QUaPermissionItem(PathMetadata metadata) {
        super(UaPermissionItem.class, metadata);
    }

}

