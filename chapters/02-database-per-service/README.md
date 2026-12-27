# Chapter 02: Database per Service

Order service uses `orders` H2 database; inventory uses `inventory`. In production these become separate schemas/instances and credentials.

A service cannot join another service's private table. It asks through an API, consumes an event, or builds its own projection. This adds eventual consistency but preserves independent ownership and deployment.

Local ACID applies inside one service database. There is no shared transaction spanning both databases in this design.

## Break/fix

Point both services at one schema and let order query inventory tables. List the coupling, permission and migration problems created.
