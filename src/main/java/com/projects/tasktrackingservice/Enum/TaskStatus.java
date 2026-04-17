package com.projects.tasktrackingservice.Enum;

public enum TaskStatus {
    STARTED("Started"),
    ON_HOLD("OnHold"),
    PARTIAL("Partial"),
    WAITING_ON("WaitingOn"),
    WAITING_FOR("WaitingFor"),
    DONE("Done");

    private final String name;

    TaskStatus(String name) {
        this.name = name;
    }

    public boolean equalsName(String otherName) {
        return name.equals(otherName);
    }

    public String toString() {
        return this.name;
    }
}
