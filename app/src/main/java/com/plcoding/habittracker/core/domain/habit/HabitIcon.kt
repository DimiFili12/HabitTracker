package com.plcoding.habittracker.core.domain.habit

/** [id] is persisted, so existing values must never change. */
enum class HabitIcon(val id: String) {
    RUN("run"),
    READ("read"),
    WATER("water"),
    MEDITATE("meditate"),
    SLEEP("sleep"),
    CODE("code"),
    MUSIC("music"),
    COOK("cook"),
    JOURNAL("journal"),
    GYM("gym"),
    YOGA("yoga"),
    WALK("walk"),
    CYCLE("cycle"),
    STUDY("study"),
    NO_PHONE("no_phone"),
    VITAMINS("vitamins"),
    LANGUAGE("language"),
    GRATITUDE("gratitude"),
    HEALTH("health"),
    ORGANIZE("organize")
}
