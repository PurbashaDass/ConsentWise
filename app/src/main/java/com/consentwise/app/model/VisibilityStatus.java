package com.consentwise.app.model;

/**
 * Directed pair visibility observation status.
 * Exceptions during lookup must map to UNKNOWN, never NOT_VISIBLE.
 */
public enum VisibilityStatus {
    VISIBLE,
    NOT_VISIBLE,
    UNKNOWN,
    NOT_CHECKED
}
