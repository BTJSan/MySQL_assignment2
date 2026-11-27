create database vetclinic;
use vetclinic;

create table owner (
    owner_id int auto_increment primary key,
    owner_first_name varchar(255),
    owner_last_name varchar(255),
    owner_phone varchar(11)
);

create table pet (
    pet_id int auto_increment primary key,
    pet_name varchar(255),
    species varchar(255),
    owner_id int,
    foreign key (owner_id) references owner (owner_id)
);

create table visit (
    visit_id int auto_increment primary key,
    visit_date date,
    pet_id int,
    foreign key (pet_id) references pet (pet_id),
    diagnosis varchar(255),
    fee int
);