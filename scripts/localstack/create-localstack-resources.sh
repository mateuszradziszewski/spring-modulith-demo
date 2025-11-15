#!/bin/bash

echo "Initializing localstack: " "${AWS_ENDPOINT}" " @ " "${AWS_DEFAULT_REGION}"

aws --endpoint-url="${AWS_ENDPOINT}" --region "${AWS_DEFAULT_REGION}" sns create-topic --name "modular-monolith-topic.fifo" --attributes FifoTopic=true,ContentBasedDeduplication=true

echo "Localstack initialization finished"
