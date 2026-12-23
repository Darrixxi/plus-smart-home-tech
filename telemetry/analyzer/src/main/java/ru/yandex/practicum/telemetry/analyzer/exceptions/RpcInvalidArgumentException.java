package ru.yandex.practicum.telemetry.analyzer.exceptions;

import io.grpc.Status;
import io.grpc.StatusRuntimeException;

public class RpcInvalidArgumentException extends StatusRuntimeException {
    public RpcInvalidArgumentException(String message) {
        super(Status.INVALID_ARGUMENT.withDescription(message));
    }
}