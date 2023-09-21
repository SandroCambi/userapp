create table utente (
   u_id    number(20)    not null,
   nome      varchar2(50)  not null,
   cognome   varchar2(50)  not null,
   email     varchar2(30),
   indirizzo varchar2(100)
);
--
alter table utente
add constraint utente_pk primary key (u_id);
--
create sequence utente_sq
start with 1
increment by 1;