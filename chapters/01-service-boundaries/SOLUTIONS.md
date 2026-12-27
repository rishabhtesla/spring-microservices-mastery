# Solution Notes

Order commands create/read orders; inventory commands reserve/release stock; OrderCreated is an integration event. Product catalog may own descriptive product data, while inventory owns stock. Never share JPA entities, repositories, credentials or internal status tables as a convenience library.
