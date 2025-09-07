package edu.nfeen.processors;

public enum ConsoleOperationType {
    ADD_CLIENT("1", "Добавить клиента"),
    DELETE_CLIENT("2", "Удалить клиента"),
    EDIT_CLIENT("3", "Редактировать клиента"),
    ADD_ORDER("4", "Добавить заказ"),
    EDIT_COUPON("5", "Редактировать купон"),
    FIND_ORDERS("6", "Найти заказы"),
    EXIT("7", "Выход");

    private final String code;
    private final String description;

    ConsoleOperationType(String code, String description) {
        this.code = code;
        this.description = description;
    }

    public String getCode() {
        return code;
    }

    public String getDescription() {
        return description;
    }
}
