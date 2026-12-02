package com.winlator.star.androidgames

import com.winlator.star.androidgames.AndroidGames.StaticIntentSpec
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

/** Which `<intent>` of a static shortcut is used: the last one, and only when it names the app itself. */
class AndroidGamesShortcutsTest {

    private val pkg = "com.example.game"

    private fun own(action: String) = StaticIntentSpec(action, null, null, null)

    private fun other(action: String) = StaticIntentSpec(action, "com.other.app", null, null)

    @Test fun oneIntent_isThatIntent() {
        val only = own("android.intent.action.VIEW")
        assertEquals(only, AndroidGames.pickStaticIntent(listOf(only), pkg))
    }

    @Test fun twoIntentsBothOwnApp_isTheLast() {
        val first = own("first")
        val last = StaticIntentSpec("last", pkg, ".Last", null)
        assertEquals(last, AndroidGames.pickStaticIntent(listOf(first, last), pkg))
    }

    @Test fun lastIntentOtherApp_isNull() {
        assertNull(AndroidGames.pickStaticIntent(listOf(own("first"), other("last")), pkg))
    }

    @Test fun firstOtherAppButLastOwn_isTheLast() {
        val last = own("last")
        assertEquals(last, AndroidGames.pickStaticIntent(listOf(other("first"), last), pkg))
    }

    @Test fun noIntents_isNull() {
        assertNull(AndroidGames.pickStaticIntent(emptyList(), pkg))
    }
}
