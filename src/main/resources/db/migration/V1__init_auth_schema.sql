create table if not exists users (
    id uuid primary key,
    email varchar(255) not null unique,
    password_hash varchar(255) not null,
    first_name varchar(255) not null,
    last_name varchar(255) not null,
    email_verified boolean not null,
    account_status varchar(50) not null,
    role varchar(50) not null,
    created_at timestamptz not null,
    updated_at timestamptz not null
);

create index if not exists idx_users_email on users (email);
create index if not exists idx_users_role on users (role);

create table if not exists verification_tokens (
    token varchar(255) primary key,
    user_id uuid not null,
    expires_at timestamptz not null,
    consumed boolean not null
);

create index if not exists idx_verification_tokens_user_id on verification_tokens (user_id);

create table if not exists password_reset_tokens (
    token varchar(255) primary key,
    user_id uuid not null,
    expires_at timestamptz not null,
    consumed boolean not null
);

create index if not exists idx_password_reset_tokens_user_id on password_reset_tokens (user_id);

create table if not exists refresh_tokens (
    token varchar(255) primary key,
    user_id uuid not null,
    expires_at timestamptz not null,
    consumed boolean not null
);

create index if not exists idx_refresh_tokens_user_id on refresh_tokens (user_id);
