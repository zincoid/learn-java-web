create database if not exists learn_java_web;

use learn_java_web;

create table user
(
    id          int auto_increment
        primary key,
    username    varchar(255) null,
    password    varchar(255) null,
    create_time datetime     null,
    update_time datetime     null
);
