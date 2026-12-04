# Social Media Backend: Clean Architecture, Polyglot Persistence, and Replication

## Overview

This project explores a backend architecture combining **Clean Architecture**, **polyglot persistence** (relational and graph databases), **database replication**, **data sharding/partitioning**, and **asynchronous messaging** for social interactions and notifications.

## Architectural & Technical Highlights

* **Clean Architecture:** Separates domain entities, use cases, gateways/ports, and framework-specific persistence or messaging adapters.
* **Polyglot Persistence:**
    * **Relational Database:** Stores core entity data for users and posts, applying **replication** strategies to scale storage and query distribution.
    * **Graph Database:** Models social relationships and graph traversals.

* **Replication:** Uses database replication across both the relational and graph layers to improve fault tolerance and availability.
* **Asynchronous Messaging:** Publishes and consumes events for social notifications, such as **friend requests** and **new posts published by friends**, decoupling event emission from notification delivery.
