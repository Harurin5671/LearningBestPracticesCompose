package com.crowns.learningbestpracticescompose.feature.dashboard.ui.components.greeting

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.crowns.learningbestpracticescompose.R
import com.crowns.learningbestpracticescompose.core.ui.theme.TextMetadata
import com.crowns.learningbestpracticescompose.feature.dashboard.ui.GreetingType
import com.crowns.learningbestpracticescompose.core.ui.components.AppText

@Composable
fun GreetingHeader(
    greetingType: GreetingType,
    userName: String
) {
    val greetingRes: Int = when (greetingType) {
        GreetingType.MORNING -> R.string.dashboard_greeting_morning
        GreetingType.AFTERNOON -> R.string.dashboard_greeting_afternoon
        GreetingType.NIGHT -> R.string.dashboard_greeting_night
    }

    Column(
        verticalArrangement = Arrangement.spacedBy(4.dp),
        modifier = Modifier
            .padding(bottom = 32.dp)
    ) {
        AppText(text = stringResource(R.string.dashboard_greeting_welcome_back), color = TextMetadata, allCaps = true)
        AppText(
            text = stringResource(id = greetingRes, userName),
            fontWeight = FontWeight.Bold,
            fontSize = 30.sp
        )
    }
}