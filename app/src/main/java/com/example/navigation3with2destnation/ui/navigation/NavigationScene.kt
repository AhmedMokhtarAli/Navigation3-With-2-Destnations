package com.example.navigation3with2destnation.ui.navigation

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.adaptive.currentWindowAdaptiveInfo
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.navigation3.runtime.NavEntry
import androidx.navigation3.scene.Scene
import androidx.navigation3.scene.SceneStrategy
import androidx.navigation3.scene.SceneStrategyScope
import androidx.window.core.layout.WindowSizeClass
import androidx.window.core.layout.WindowSizeClass.Companion.WIDTH_DP_MEDIUM_LOWER_BOUND

data class ConversationsDetailContentScene<T : Any>(
    override val key: Any,
    override val previousEntries: List<NavEntry<T>>,
    val detailEntry: NavEntry<T>,
    val ConversationsEntry: NavEntry<T>
) : Scene<T> {
    override val entries: List<NavEntry<T>>
        get() = listOf(detailEntry, ConversationsEntry)
    override val content: @Composable (() -> Unit) = {
        Row(modifier = Modifier.fillMaxSize()) {
            Column(modifier = Modifier.weight(.4f)) {
                ConversationsEntry.Content()
            }
            Column(modifier = Modifier.weight(.6f)) {
                detailEntry.Content()
            }
        }

    }
}
@Composable
fun <T:Any>rememberConversationsDetailsSceneStrategy() :ConversationsDetailContentStrategy<T>{
   val windowSizeClass = currentWindowAdaptiveInfo().windowSizeClass
    return remember(windowSizeClass){
        ConversationsDetailContentStrategy<T>(windowSizeClass)
    }
}

class ConversationsDetailContentStrategy<T : Any>(val windowSize: WindowSizeClass) : SceneStrategy<T> {
    override fun SceneStrategyScope<T>.calculateScene(entries: List<NavEntry<T>>): Scene<T>? {
        if (!windowSize.isWidthAtLeastBreakpoint(WIDTH_DP_MEDIUM_LOWER_BOUND))
            return null
        val detailsEntry = entries.lastOrNull()?.takeIf { it.metadata.containsKey(DETAIL_KEY) }
        val conversationsEntry = entries.findLast { it.metadata.containsKey(Conversations_KEY) }

        if (detailsEntry == null || conversationsEntry == null) {
            return null
        }

        val sceneKey = conversationsEntry.contentKey

        return ConversationsDetailContentScene(
            key = sceneKey,
            previousEntries = entries.dropLast(1),
            detailEntry = detailsEntry,
            ConversationsEntry = conversationsEntry
        )
    }

    companion object {
        internal const val Conversations_KEY = "ConversationsDetailScene-List"
        internal const val DETAIL_KEY = "ConversationsDetailScene-Detail"

        /**
         * Helper function to add metadata to a [NavEntry] indicating it can be displayed
         * as a list in the [ListDetailScene].
         */
        fun conversationsPane() = mapOf(Conversations_KEY to true)

        /**
         * Helper function to add metadata to a [NavEntry] indicating it can be displayed
         * as a list in the [ListDetailScene].
         */
        fun detailPane() = mapOf(DETAIL_KEY to true)
    }
}

