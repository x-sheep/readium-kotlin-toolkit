package org.readium.r2.shared.extensions

import java.time.Instant
import java.util.*
import kotlin.test.assertEquals
import kotlin.test.assertNull
import org.junit.Test

class DateTest {

    private fun date(iso: String): Date = Date(Instant.parse(iso).toEpochMilli())

    @Test
    fun `parse reduced precision dates as UTC`() {
        assertEquals(date("2012-01-01T00:00:00Z"), "2012".iso8601ToDate())
        assertEquals(date("2012-04-01T00:00:00Z"), "2012-04".iso8601ToDate())
        assertEquals(date("2012-04-02T00:00:00Z"), "2012-04-02".iso8601ToDate())
        assertEquals(date("1865-07-04T00:00:00Z"), "1865-07-04".iso8601ToDate())
    }

    @Test
    fun `parse date times without offset as UTC`() {
        assertEquals(date("2012-04-02T12:47:00Z"), "2012-04-02T12:47".iso8601ToDate())
        assertEquals(date("2012-04-02T12:47:13Z"), "2012-04-02T12:47:13".iso8601ToDate())
        assertEquals(date("2012-04-02T12:47:13.123Z"), "2012-04-02T12:47:13.123".iso8601ToDate())
    }

    @Test
    fun `parse date times with offset`() {
        assertEquals(date("2012-04-02T12:47:00Z"), "2012-04-02T12:47:00Z".iso8601ToDate())
        assertEquals(date("2001-01-01T12:36:27Z"), "2001-01-01T12:36:27.000Z".iso8601ToDate())
        assertEquals(date("2012-04-02T10:47:00Z"), "2012-04-02T12:47:00+02:00".iso8601ToDate())
        assertEquals(date("2012-04-02T14:17:00Z"), "2012-04-02T12:47:00-01:30".iso8601ToDate())
        assertEquals(date("2016-12-16T11:24:14.673Z"), "2016-12-16T11:24:14.673557+00:00".iso8601ToDate())
    }

    @Test
    fun `parse invalid dates returns null`() {
        assertNull("".iso8601ToDate())
        assertNull("not a date".iso8601ToDate())
        assertNull("2012-13-01".iso8601ToDate())
        assertNull("2012-04-02T12:47:00Zgarbage".iso8601ToDate())
        assertNull("2012-04-02T12".iso8601ToDate())
        assertNull("2012-04-02T12:47:00+0200".iso8601ToDate())
        assertNull(" 2012-04-02".iso8601ToDate())
    }

    @Test
    fun `format to ISO 8601`() {
        val date = date("2001-01-01T12:36:27Z")
        assertEquals("2001-01-01T12:36:27.000Z", date.toIso8601String())
        assertEquals(
            "2001-01-01T14:36:27.000+02:00",
            date.toIso8601String(TimeZone.getTimeZone("GMT+02:00"))
        )
    }

    @Test
    fun `round trip`() {
        val date = date("2012-04-02T12:47:13.456Z")
        assertEquals(date, date.toIso8601String().iso8601ToDate())
        assertEquals(date, date.toIso8601String(TimeZone.getTimeZone("America/New_York")).iso8601ToDate())
    }
}
