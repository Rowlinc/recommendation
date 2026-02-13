/**
  学院表,存储学院基本信息,并作为关联信息提供给规则表
 */
create table if not exists `rec_college`
(
    id          bigint primary key,
    name        varchar(20) not null,

    create_time datetime default CURRENT_TIMESTAMP,
    update_time datetime default CURRENT_TIMESTAMP on update CURRENT_TIMESTAMP
);

/**
  大类表
 */
create table if not exists `rec_broad`
(
    id          bigint primary key,
    name        varchar(15) not null,
    college_id  bigint      not null,

    create_time datetime default CURRENT_TIMESTAMP,
    update_time datetime default CURRENT_TIMESTAMP on update CURRENT_TIMESTAMP,

    index (college_id)
);

/**
  规则表,存储规则项
 */
create table if not exists `rec_count_rule`
(
    id          bigint primary key,
    -- 规则项名称,比如加权成绩
    name        varchar(15)   not null,
    -- 规则项占比
    proportion  decimal(3, 2) not null check ( proportion <= 1 ),
    -- 规则项描述
    description varchar(80) ,
    -- 此规则项所属大类
    broad_id    bigint        not null,

    create_time datetime default CURRENT_TIMESTAMP,
    update_time datetime default CURRENT_TIMESTAMP on update CURRENT_TIMESTAMP,

    index (broad_id)
);

/**
  专业表,存储所在大类id
 */
create table if not exists `rec_major`
(
    id          bigint primary key,
    name        varchar(20) not null,
    broad_id    bigint      not null,

    create_time datetime default CURRENT_TIMESTAMP,
    update_time datetime default CURRENT_TIMESTAMP on update CURRENT_TIMESTAMP,

    index (broad_id)
);

/**
  用户表,存储用户信息,包括导员学生管理员,role存储角色
 */
create table if not exists `rec_user`
(
    id                 bigint primary key,
    account            varchar(30) unique,
    -- java中设置初始密码与账号一致,BCrypt加密
    password           varchar(65) not null,
    name               varchar(15) not null,
    -- 加权分数
    course             decimal(5,2),
    -- 后端检查
    role               varchar(15)  not null,
    phone              varchar(15) ,
    stu_major_id       bigint,
    tea_adm_college_id bigint,

    create_time        datetime default CURRENT_TIMESTAMP,
    update_time        datetime default CURRENT_TIMESTAMP on update CURRENT_TIMESTAMP,

    index (role),
    index (stu_major_id),
    index (tea_adm_college_id)
);

/**
  用户与大类关联,学生存储专业自动转大类
 */
create table if not exists `rec_user_to_broad`
(
    id          bigint primary key,
    user_id     bigint not null,
    broad_id    bigint not null,

    create_time datetime default CURRENT_TIMESTAMP,
    update_time datetime default CURRENT_TIMESTAMP on update CURRENT_TIMESTAMP,

    index (user_id,broad_id),
    index (broad_id)
);

/**
  指标点表
 */
create table if not exists `rec_node`
(
    id          bigint primary key,
    name        varchar(30) not null,
    -- 最高分数
    max_course  tinyint,
    -- 最大项数
    max_count   tinyint,
    broad_id  bigint,

    create_time datetime default CURRENT_TIMESTAMP,
    update_time datetime default CURRENT_TIMESTAMP on update CURRENT_TIMESTAMP,

    -- 查询完整路径进行拼接的时候要用
    index (name)
);

/**
  指标点关系表,存储节点,父节点和所属大类
 */
create table if not exists `rec_rela`
(
    id          bigint primary key,
    node_id     bigint not null ,
    ancestor_id bigint,
    broad_id    bigint not null ,
    level       tinyint ,

    create_time datetime default CURRENT_TIMESTAMP,
    update_time datetime default CURRENT_TIMESTAMP on update CURRENT_TIMESTAMP,

    -- 用于查询一级指标
    index (broad_id,ancestor_id),
    index (node_id,level),
    index (broad_id, node_id)
);

/**
  学生申请表
 */
create table if not exists `rec_apply`
(
    id            bigint primary key,
    -- 学生id
    user_id       bigint                              not null,
    -- 节点链完整名称
    name          varchar(100) ,
    node_id       bigint  not null ,
    root_node_id  bigint,
    -- 所得分数,后端规定分数相关限制
    course        tinyint,
    -- 审核中/已审核/已驳回
    status         varchar(15),
    -- 如果要驳回需要提交驳回理由
    reject_reason varchar(300),

    create_time   datetime                            not null default current_timestamp,
    update_time   datetime                            not null default current_timestamp on update current_timestamp,

    index (user_id, node_id),
    index (root_node_id)
);


/**
  材料表
 */
create table if not exists `rec_doc`
(
    id          bigint primary key,
    name        varchar(50)  not null,
    apply_id    bigint       not null,
    path        varchar(300) not null,

    create_time datetime     not null default current_timestamp,
    update_time datetime     not null default current_timestamp on update current_timestamp,

    index (apply_id)
);

/**
  审核记录表
 */
create table if not exists `rec_history`
(
    id          bigint primary key,
    -- 审核人员
    user_id     bigint   not null,
    -- 本次审核的分数,分数为0表示驳回
    course      tinyint not null ,
    apply_id    bigint not null ,
    -- 审核意见
    suggestion varchar(300) ,

    create_time datetime not null default current_timestamp,
    update_time datetime not null default current_timestamp on update current_timestamp,

    index (apply_id,update_time)
);

/**
 最终成绩
 */
create table if not exists `rec_course`
(
    id           bigint primary key,
    user_id      bigint  not null,
    broad_id     bigint  not null,
    final_course decimal(5, 2) check ( final_course > 0 and final_course <= 100),
    -- 未认定/已认定
    status       varchar(15),

    create_time  datetime default CURRENT_TIMESTAMP,
    update_time  datetime default CURRENT_TIMESTAMP on update CURRENT_TIMESTAMP,

    index (broad_id),
    index (user_id)
);