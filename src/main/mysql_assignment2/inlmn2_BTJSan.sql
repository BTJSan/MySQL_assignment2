-- 1. Se svar i README
-- 2. Skapa databasen och tabeller. Uppdaterad för 4. pet.name not null etc.
create database vetclinic;
use vetclinic;

create table owner (
    owner_id int auto_increment primary key,
    owner_first_name varchar(255),
    owner_last_name varchar(255),
    owner_phone varchar(15) unique
);

create table pet (
    pet_id int auto_increment primary key,
    pet_name varchar(255) not null,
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
    fee int check ( fee >= 0 )
);

-- 3. Lägg till ägare, djur och besök samt select count(*) för respektive tabell.
insert into owner (owner_first_name, owner_last_name, owner_phone)
values ('Anna', 'Berg', '070-111 11 11'),
       ('Erik', 'Holm', '070-222 22 22'),
       ('Sara', 'Lind', '070-333 33 33'),
       ('Björn', 'Sandberg', '070-444 44 44');

insert into pet (pet_name, species, owner_id)
values ('Rex', 'Hund', 1),
       ('Misse', 'Katt', 1),
       ('Bella', 'Hund', 2),
       ('Pelle', 'Kanin', 3),
       ('Smilla', 'Katt', 4);

insert into visit (visit_date, pet_id, diagnosis, fee)
values ('2026-01-10', 1, 'Vaccination', 450),
       ('2026-03-02', 1, 'Kloklippning', 150),
       ('2026-02-14', 2, 'Öroninflammation', 600),
       ('2026-01-20', 3, 'Hälta', 800),
       ('2026-04-05', 3, 'Kontroll', 300),
       ('2026-02-28', 4, 'Tandkontroll', 350),
       ('2025-03-25', 5, 'Blodprov', 750);

select count(*)
from owner;

select count(*)
from pet;

select count(*)
from visit;

-- 5. Bryta mot två regler, foreign key och check. Se svar i README.
insert into pet (pet_name, species, owner_id)
value ('Doris', 'Marsvin', 0);

insert into visit (visit_date, pet_id, diagnosis, fee)
value ('2026-10-20', 2, 'Tandkontroll', -500);

-- 6. Starta en transaktion, lägg till ny ägare, flytta ett husdjur och avsluta med commit.
start transaction;

insert into owner (owner_first_name, owner_last_name, owner_phone)
value ('Malin', 'Skoog', '070-555 55 55');

update pet
set owner_id = 5
where pet_id = 2;

commit;

-- 9. Lägg till species-tabell samt uppdatera pet-tabellen med foreign key för species_id.
create table species (
    species_id int auto_increment primary key,
    species_name varchar(255)
);

insert into species (species_name)
select distinct species
from pet;

alter table pet
add column species_id int,
add foreign key (species_id) references species(species_id);

update pet
join species on pet.species = species.species_name
set pet.species_id = species.species_id
where pet.pet_id > 0;

alter table pet
drop column species;