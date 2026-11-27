package palbp.demos.tds.isel.sliding.ui.about

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.tooling.preview.Preview
import org.jetbrains.compose.resources.painterResource
import slidingpuzzlegui.shared.generated.resources.Res
import slidingpuzzlegui.shared.generated.resources.isel


/**
 * Root composable for the About screen.
 * It doesn't have an associated view model because it displays static information.
 */
@Composable
fun AboutScreen() {
    Column(
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.fillMaxSize()
    ) {
        Image(
            painter = painterResource(Res.drawable.isel),
            contentDescription = null,
            contentScale = ContentScale.FillWidth
        )
        Text(
            text = "Demo application for the TDS course from ISEL",
            style = MaterialTheme.typography.bodyLarge
        )
        Text(
            text = "by Prof. Paulo Pereira, 2026",
            style = MaterialTheme.typography.bodyMedium
        )
    }
}

@Preview
@Composable
fun AboutScreenPreview() {
    AboutScreen()
}