create table if not exists big_id_privacy_request(
request_id bigint not null,
request_type varchar(255) null,
request_subject_id varchar(255) null,
request_subject_name varchar(255) null,
request_channel varchar(255) null,
received_date varchar(255) null,
due_date varchar(255) null,
assigned_to varchar(255) null,
verification_status varchar(255) null,
fulfillment_status varchar(255) null,
related_policy_name varchar(255) null,
constraint big_id_privacy_request_pk primary key(request_id));