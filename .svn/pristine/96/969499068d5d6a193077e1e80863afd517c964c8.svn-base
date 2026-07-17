INSERT INTO UA_ACTION_PITEM_MSHIP VALUES('VIEWVERSIONINVERSIONS','VIEW_VERSION','VERSIONS');
INSERT INTO UA_ACTION_PITEM_MSHIP VALUES('MODIFYVERSIONINVERSIONS','MODIFY_VERSION','VERSIONS');

Update ua_action set group_id = 'MODIFY_NETWORK_COMPONENTS' where id = 'MODIFY_REGION';
Update ua_action set group_id = 'SHOW_NETWORK_COMPONENTS' where id = 'VIEW_REGION';
Update ua_action set group_id = 'MODIFY_NETWORK_COMPONENTS' where id = 'MODIFY_ZONE';
Update ua_action set group_id = 'SHOW_NETWORK_COMPONENTS' where id = 'VIEW_ZONE';

update  ua_migration  set migrationresult = 'DONE' where fromversion = '1' and toversion = '2';

