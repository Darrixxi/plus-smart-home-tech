package ru.yandex.practicum.telemetry.collector.utils;

public class EnumMapper {

    public static <T extends Enum<T>> T map(Enum<?> source, Class<T> targetEnumClass) {
        if (source == null) {
            return null;
        }
        return Enum.valueOf(targetEnumClass, source.name());
    }
}