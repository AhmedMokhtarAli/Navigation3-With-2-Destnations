package com.example.navigation3with2destnation.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import com.example.navigation3with2destnation.entity.Conversation
import com.example.navigation3with2destnation.ui.screens.ConversationDetailScreen
import com.example.navigation3with2destnation.ui.screens.ConversationListScreen
import kotlinx.serialization.Serializable


@Serializable
data object ConversationList : NavKey

@Serializable
data class ConversationDetail(val conversation: Conversation) : NavKey

@Composable
fun MyAppContent(modifier: Modifier = Modifier) {
    val backStack = rememberNavBackStack(ConversationList)
    val conversationsDetailContentStrategy = rememberConversationsDetailsSceneStrategy<NavKey>()

    NavDisplay(
        backStack = backStack,
        sceneStrategy = conversationsDetailContentStrategy,
        modifier = modifier,
        onBack = { backStack.removeLastOrNull() },
        entryProvider = entryProvider {
            entry<ConversationList>(metadata = ConversationsDetailContentStrategy.conversationsPane()) {
                ConversationListScreen {conversation ->
                    backStack.add(ConversationDetail(conversation))
                }
            }
            entry<ConversationDetail>(metadata = ConversationsDetailContentStrategy.detailPane()) {
                ConversationDetailScreen(conversation = it.conversation)
            }
        }
    )
}