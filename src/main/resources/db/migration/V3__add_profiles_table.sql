create table profiles
(
    id             BIGINT primary key,
    bio            TEXT,
    phone_number   varchar(15),
    date_of_birth  DATE,
    loyalty_points INT unsigned default 0,
    foreign key (id) references users (id)
);


