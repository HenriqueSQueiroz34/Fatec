create database Projetos
go
use Projetos
go
create table users(
	id int identity(1,1),
	name varchar(45) not null,
	username varchar(45) unique not null,
	password varchar(45) default '123mudar',
	email varchar(45) not null,
	primary key(id)
)
go
create table projects(
	id int identity(10001,1),
	name varchar(45) not null,
	description varchar(45),
	data date not null,
	primary key(id),
	constraint chk_data check(data > '01-09-2014')
)
go
create table users_has_projects(
	user_id int not null,
	project_id int not null,
	primary key(user_id, project_id),
	foreign key(user_id) references users(id),
	foreign key(project_id) references projects(id)
)
go
alter table users
drop column username
go
alter table users
add column username varchar(10) not null
go
alter table users 
drop column password
go
alter table users 
add column password varchar(8) default '123mudar'
go
insert into users values
('Maria','Rh_Maria',null,'maria@empresa.com'),
('Paulo','Ti_Paulo','123@456','paulo@empresa.com'),
('Ana','Rh_Ana',null,'ana@empresa.com'),
('Clara','Ti_clara',null,'clara@empresa.com'),
('Aparecido','Rh_Apareci','55@!cido','aparecido@empresa.com')
go
insert into projects values
('Re-folha','Refatoração das Folhas','05-09-2014'),
('Manutenção PC`s','Manutenção PC`s','06-09-2014'),
('Auditoria',null,'07-09-2014')
go
insert into users_has_projects values
(1,10001),
(5,10001),
(3,10003),
(4,10002),
(2,10002)
go
update projects
set data = '12-09-2014'
where name = 'Manutenção'
go
update users
set username = 'Rh_cido'
where name = 'Aparecido'
go
update users
set password = '888@*'
where username = 'Rh_maria'
	and password = '123mudar'
go
delete from users_has_projects
where user_id = 2
	and project_id = 10002
go
select u.id,u.name,u.email,u.username,
	case when u.password = '123mudar'
		then u.password
		else '********'
	end as password
from users u
go
select p.name,p.description,p.data,dateadd(day,15,p.data) as data_final
from projects p 
inner join users_has_projects uhp on p.id = uhp.project_id
inner join users u on uhp.user_id = u.id
where u.email = 'aparecido@empresa.com'
	and p.id = 10001
go
select u.name,u.email from users u
inner join users_has_projects uhp on u.id = uhp.user_id
inner join projects p on uhp.project_id = p.id
where p.name = 'Auditoria'
go
select p.name,p.description,p.data,cast('16-09-2014' as date) as data_final,
	cast(datediff(day,p.data,cast(N'16-09-2014' as date)) * 79.85 as decimal(7,2)) as valor_projeto
from projects p
where p.name like '%Manutenção%'