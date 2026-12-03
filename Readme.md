```cmd
docker compose up -d
```
Producer: Order Service sends a message.

Exchange: Receives the message and decides where to route it.

Binding: Defines the connection and routing rule between exchange and queue.

Queue: Stores the message until a consumer receives it.

Consumer: Notification Service receives and processes the message.

# practical examples
<table>
  <tr>
    <th>Exchange</th>
    <th>Routing behavior</th>
    <th>Practical example</th>
  </tr>
  <tr>
    <td>Direct</td>
    <td>Exact routing key</td>
    <td>Send inventory event to Inventory</td>
  </tr>
  <tr>
    <td>Topic</td>
    <td>Pattern matching</td>
    <td>Send all order events or specific events</td>
  </tr>
  <tr>
    <td>Fanout</td>
    <td>Broadcast to every bound queue</td>
    <td>Notify all services</td>
  </tr>
  <tr>
    <td>Headers</td>
    <td>Match message headers</td>
    <td>Route by event type or department</td>
  </tr>
</table>

# bindings
<table>
  <tr>
    <th>Exchange</th>
    <th>Queue</th>
    <th>Binding</th>
  </tr>
  <tr>
    <td>Direct</td>
    <td>Inventory</td>
    <td>inventory.order</td>
  </tr>
  <tr>
    <td>Direct</td>
    <td>Notification</td>
    <td>notification.order</td>
  </tr>
  <tr>
    <td>Topic</td>
    <td>Inventory</td>
    <td>order.*</td>
  </tr>
  <tr>
    <td>Topic</td>
    <td>Notification</td>
    <td>order.#</td>
  </tr>
  <tr>
    <td>Fanout</td>
    <td>Inventory</td>
    <td>No routing key</td>
  </tr>
  <tr>
    <td>Fanout</td>
    <td>Notification</td>
    <td>No routing key</td>
  </tr>
  <tr>
    <td>Headers</td>
    <td>Inventory</td>
    <td>department=inventory</td>
  </tr>
  <tr>
    <td>Headers</td>
    <td>Notification</td>
    <td>department=notification</td>
  </tr>
</table>

#### For Topic Exchange:
- `*` matches exactly one word.
- `#` matches zero or more words.
- For example, if the routing key is `order.created`, it will match `order.*` but not `order.#`. If the routing key is `order.created.new`, it will match `order.#` but not `order.*`.

### The difference:
- Direct: We pass a routing key.
- Topic: We pass a routing key with a pattern-based binding.
- Fanout: Routing key is ignored.
- Headers: We pass a message header.

#### Phase 1 – Message reliability

1. Message Acknowledgment (ACK)
   Manual ACK, AUTO ACK, NACK and REJECT.
2. Message Retry
   Retry failed messages, retry intervals, maximum attempts.
3. Dead Letter Exchange (DLX) and Dead Letter Queue (DLQ)
   Where permanently failed messages go.
4. Prefetch Count
   Control how many unacknowledged messages a consumer receives.
5. Durability and Persistence
   Durable queues, persistent messages and delivery guarantees.

#### Phase 2 – Advanced message handling
6. Publisher Confirms
7. Publisher Returns (unroutable messages)
8. Message TTL and Queue Expiration
9. Idempotent Consumers and Duplicate Messages
10. Competing Consumers and Concurrency

#### Phase 3 – Production-level concepts
11. Quorum Queues and High Availability
12. Message Ordering
13. Transactional Outbox Pattern
14. RabbitMQ Monitoring and Management UI
15. Graceful Shutdown and Consumer Recovery