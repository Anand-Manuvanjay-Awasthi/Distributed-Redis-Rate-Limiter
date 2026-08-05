# Distributed Redis Rate Limiter

A backend engineering project built from first principles to understand how production-grade distributed rate limiters work.

Instead of directly implementing the Redis + Lua solution, this project evolves step by step—from an in-memory implementation to handling concurrency and finally an atomic Redis-based implementation using Lua Scripts.

## Tech Stack

- Java 21
- Spring Boot
- Redis
- Lua Scripts
- Docker
- JUnit
- ExecutorService (Concurrency Testing)

---

## Implementations

### Fixed Window Rate Limiter
A simple in-memory implementation using `HashMap` to understand the core Fixed Window algorithm.

Features:
- Fixed Window Algorithm
- UserWindow state management
- Single JVM implementation

---

### Redis Rate Limiter
Moves the state from memory to Redis while keeping the same algorithm.

Features:
- Redis-backed counters
- Fixed Window implementation
- Key expiration using TTL

---

### Redis + Lua Rate Limiter
The production-style implementation.

The complete rate limiting algorithm executes inside Redis as a single Lua script, eliminating race conditions caused by multiple Redis commands.

Features:
- Atomic execution
- Redis Lua Scripts
- Fixed Window Rate Limiting
- Suitable for distributed deployments

---

## Branches

### `main`

Production-ready Redis Rate Limiter using **Redis + Lua Scripts**.

---

### `lua-script-rate-limiter`

Development branch containing the implementation and experimentation while building the Lua Script based rate limiter.

---

### `fixed_window_rate_limiter`

Initial in-memory implementation using Java `HashMap`.

Focus:
- Fixed Window algorithm
- Object design
- Understanding the core logic before introducing Redis

---

### `concurrency`

Contains the concurrency experiments performed on the in-memory implementation.

Focus:
- ExecutorService benchmark
- Race condition reproduction
- Understanding why synchronization alone is insufficient for distributed systems

---

## Key Learnings

- Fixed Window Rate Limiting
- Race Conditions
- Thread Safety
- Atomic Operations
- Redis Internals
- Redis TTL
- Lua Scripts
- Distributed State Management

---

## Future Improvements

- Sliding Window Rate Limiter
- Token Bucket Algorithm
- Leaky Bucket Algorithm
- Multi-node deployment behind Nginx
- Prometheus & Grafana Monitoring
- Performance Benchmarking


### Distributed Deployment

The current implementation uses Redis as the shared state store and Lua Scripts for atomic execution.

A future iteration will deploy multiple Spring Boot instances behind Nginx to demonstrate rate limiting across distributed application nodes.
