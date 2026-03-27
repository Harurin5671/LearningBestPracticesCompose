package com.crowns.learningbestpracticescompose.feature.dashboard.ui.components.health

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.crowns.learningbestpracticescompose.R
import com.crowns.learningbestpracticescompose.core.ui.theme.TextMetadata
import com.crowns.learningbestpracticescompose.core.ui.components.AppText
import com.crowns.learningbestpracticescompose.feature.dashboard.ui.components.base.DashboardCard
import com.crowns.learningbestpracticescompose.feature.dashboard.ui.components.base.DashboardGradientButton

@Composable
fun HealthScoreCard() {
    DashboardCard {
        Image(
            painter = painterResource(id = R.drawable.line),
            contentDescription = null,
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 50.dp)
                .alpha(0.5f),
            contentScale = ContentScale.FillWidth
        )
        Column(
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier
                .fillMaxWidth()  // <- solo ancho, no alto
                .padding(32.dp)
        ) {
            AppText(
                textResId = R.string.dashboard_health_score_title,
                allCaps = true,
                color = TextMetadata,
                fontWeight = FontWeight.Bold
            )
            Spacer(Modifier.height(16.dp))
            AppText(
                textResId = R.string.dashboard_health_score_label_excellent,
                fontWeight = FontWeight.Bold,
                fontSize = 36.sp
            )
            Spacer(Modifier.height(4.dp))
            AppText(
                textResId = R.string.dashboard_health_score_description,
                color = TextMetadata,
                textAlign = TextAlign.Center
            )
            Spacer(Modifier.height(8.dp))
            DashboardGradientButton(
                textRestId = R.string.dashboard_health_score_button_insights,
                colorText = Color(0xFF3F008E),
                onClick = {}
            )
            Spacer(Modifier.height(12.dp))
            HealthScoreCircle(
                score = 82,
                modifier = Modifier.align(Alignment.CenterHorizontally)
            )
        }
    }
}