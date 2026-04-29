package com.example.proba.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Arrays;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

@Getter
@AllArgsConstructor
public enum AssignmentStatus {
    NOT_STARTED(1, "Не начато"),
    SENT(2,"Отправлено"),
    CHECKED(3,"Проверено"),
    EXPIRED(4, "Просрочено")
    ;
    private final int id;
    private final String name;

    private static final Map<Integer, AssignmentStatus> idToEnum = Arrays.stream(values())
            .collect(Collectors.toMap(AssignmentStatus::getId, Function.identity()));

    public static AssignmentStatus getByID(int id) {
        return idToEnum.getOrDefault(id, null);
    }
}
