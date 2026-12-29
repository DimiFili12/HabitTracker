package com.plcoding.habittracker.feature.habiteditor.presentation

/**
 * Applies the edit from [old] to [new], but only inserts as many characters as fit into [maxLength].
 * Unlike cutting off the end, this keeps the text behind the cursor when inserting in the middle.
 */
internal fun limitInput(old: String, new: String, maxLength: Int): String {
    if (new.length <= maxLength) return new

    val prefix = old.commonPrefixWith(new)
    val suffix = old.drop(prefix.length).commonSuffixWith(new.drop(prefix.length))
    val inserted = new
        .substring(prefix.length, new.length - suffix.length)
        .take((maxLength - prefix.length - suffix.length).coerceAtLeast(0))
        // Don't keep half an emoji.
        .let { if (it.lastOrNull()?.isHighSurrogate() == true) it.dropLast(1) else it }
    return prefix + inserted + suffix
}
