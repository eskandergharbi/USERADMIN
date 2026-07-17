CREATE MATERIALIZED VIEW PERMISSION_ITEMS_MV 
REFRESH 
NEXT SYSDATE + 1/24 AS 
select 1 as id, 2 AS name, 'type' as type from dual;
