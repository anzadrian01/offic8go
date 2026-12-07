FROM ghcr.io/berriai/litellm:v1.112.0

WORKDIR /app

COPY config.yaml /app/config.yaml

CMD ["--config", "/app/config.yaml", "--num_workers", "1"]
