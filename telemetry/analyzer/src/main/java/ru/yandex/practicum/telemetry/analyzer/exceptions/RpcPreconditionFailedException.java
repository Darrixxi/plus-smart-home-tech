package ru.yandex.practicum.telemetry.analyzer.exceptions;

import io.grpc.Status;
import io.grpc.StatusRuntimeException;

public class RpcPreconditionFailedException extends StatusRuntimeException {
    public RpcPreconditionFailedException(String message) {
        super(Status.FAILED_PRECONDITION.withDescription(message));
    }
}