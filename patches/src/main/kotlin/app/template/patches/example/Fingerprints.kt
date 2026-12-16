package com.custom.morphe.patches.brave.extensions

import app.morphe.patcher.Fingerprint
import app.morphe.patcher.resourceLiteral
import app.morphe.patcher.resource.ResourceType

/**
 * ToolbarManager (ya ControlContainer) me us method ko match karta hai
 * jo R.id.extension_toolbar_container ko lookup karta hai.
 */
internal object ExtensionToolbarInitFingerprint : Fingerprint(
    filters = listOf(
        resourceLiteral(ResourceType.ID, "extension_toolbar_container"),
    ),
)

/**
 * Fallback: agar aapke Brave Beta build me ViewStub ka ID
 * extension_toolbar_container_stub ke naam se hai.
 */
internal object ExtensionToolbarStubInitFingerprint : Fingerprint(
    filters = listOf(
        resourceLiteral(ResourceType.ID, "extension_toolbar_container_stub"),
    ),
)
