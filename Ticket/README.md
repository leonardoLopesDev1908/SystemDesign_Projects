# Ticket Booking System: RabbitMQ and Redis Distributed Locks

## Overview

This project focuses on practical studies in distributed systems, specifically exploring **message queues with RabbitMQ** and **distributed locks with Redis** to prevent race conditions during concurrent ticket purchases.

## Core Objectives

* **Concurrency Control with Redis Locks:** Ensure that each ticket can only be purchased by a single buyer.
* **Asynchronous Messaging with RabbitMQ:** Decouple post-purchase notifications from the main checkout flow by dispatching confirmation emails asynchronously.
