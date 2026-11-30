```cmd
docker compose up -d
```
Producer: Order Service sends a message.

Exchange: Receives the message and decides where to route it.

Binding: Defines the connection and routing rule between exchange and queue.

Queue: Stores the message until a consumer receives it.

Consumer: Notification Service receives and processes the message.