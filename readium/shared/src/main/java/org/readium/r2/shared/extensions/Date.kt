/*
 * Module: r2-shared-kotlin
 * Developers: Mickaël Menu
 *
 * Copyright (c) 2020. Readium Foundation. All rights reserved.
 * Use of this source code is governed by a BSD-style license which is detailed in the
 * LICENSE file present in the project repository where this source code is maintained.
 */

package org.readium.r2.shared.extensions

import java.time.Instant
import java.time.format.DateTimeFormatter
import java.util.*

/**
 * ISO 8601 formatter with millisecond precision, e.g. `2001-01-01T12:36:27.000Z`.
 */
private val iso8601Formatter: DateTimeFormatter =
    DateTimeFormatter.ofPattern("uuuu-MM-dd'T'HH:mm:ss.SSSXXX", Locale.ROOT)

fun Date.toIso8601String(timeZone: TimeZone = TimeZone.getTimeZone("UTC")): String =
    Instant.ofEpochMilli(time)
        .atZone(timeZone.toZoneId())
        .format(iso8601Formatter)
