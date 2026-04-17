package com.projects.tasktrackingservice.Enum;

public enum Fields {
    HEADER("Header"),
    SIDE_BAR("SideBar"),
    HEADER_ANIMATION("HeaderAnimation"),
    SIDE_BAR_ANIMATION("SideBarAnimation"),
    TASK_ANIMATION("TaskAnimation"),
    PROJECT_ANIMATION("ProjectAnimation");

    private final String name;

    Fields(String name) {
        this.name = name;
    }

    public boolean equalsName(String otherName) {
        return name.equals(otherName);
    }

    public String toString() {
        return this.name;
    }
}
