package com.t8rin.imagetoolbox.feature.settings.presentation.components.additional

import android.content.Intent
import androidx.activity.compose.LocalActivity
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.core.net.toUri
import com.t8rin.imagetoolbox.core.domain.AMAZON_AUTHOR_LINK
import com.t8rin.imagetoolbox.core.domain.AUTHOR_EMAIL
import com.t8rin.imagetoolbox.core.domain.AUTHOR_GITHUB
import com.t8rin.imagetoolbox.core.domain.AUTHOR_LINKEDIN
import com.t8rin.imagetoolbox.core.domain.DISCORD_LINK
import com.t8rin.imagetoolbox.core.domain.DONATE_LINK
import com.t8rin.imagetoolbox.core.domain.SGSS_LINKEDIN
import com.t8rin.imagetoolbox.core.resources.Icons
import com.t8rin.imagetoolbox.core.resources.R
import com.t8rin.imagetoolbox.core.resources.icons.AlternateEmail
import com.t8rin.imagetoolbox.core.resources.icons.Forum
import com.t8rin.imagetoolbox.core.resources.icons.Github
import com.t8rin.imagetoolbox.core.resources.icons.Link
import com.t8rin.imagetoolbox.core.resources.icons.VolunteerActivism
import com.t8rin.imagetoolbox.core.ui.utils.helper.ContextUtils.shareText
import com.t8rin.imagetoolbox.core.ui.widget.enhanced.EnhancedButton
import com.t8rin.imagetoolbox.core.ui.widget.enhanced.EnhancedModalBottomSheet
import com.t8rin.imagetoolbox.core.ui.widget.enhanced.enhancedVerticalScroll
import com.t8rin.imagetoolbox.core.ui.widget.modifier.ShapeDefaults
import com.t8rin.imagetoolbox.core.ui.widget.preferences.PreferenceItem
import com.t8rin.imagetoolbox.core.ui.widget.text.AutoSizeText
import com.t8rin.imagetoolbox.core.ui.widget.text.TitleItem
import com.t8rin.imagetoolbox.core.utils.appContext

@Composable
fun AuthorLinksSheet(
    visible: Boolean,
    onDismiss: () -> Unit
) {
    EnhancedModalBottomSheet(
        visible = visible,
        onDismiss = {
            if (!it) onDismiss()
        },
        title = {
            TitleItem(
                text = "SGSS — Walusimbi Leon",
                icon = Icons.Rounded.Forum
            )
        },
        confirmButton = {
            EnhancedButton(
                containerColor = MaterialTheme.colorScheme.secondaryContainer,
                onClick = onDismiss,
            ) {
                AutoSizeText(stringResource(R.string.close))
            }
        },
        sheetContent = {
            val activity = LocalActivity.current
            val linkHandler = LocalUriHandler.current
            val items = listOf(
                Triple("Donate / Support SGSS", DONATE_LINK, Icons.Rounded.VolunteerActivism),
                Triple("Join the community on Discord", DISCORD_LINK, Icons.Rounded.Forum),
                Triple("Amazon Author Page", AMAZON_AUTHOR_LINK, Icons.Rounded.Link),
                Triple("GitHub (Walusimbi-Leon)", AUTHOR_GITHUB, Icons.Rounded.Github),
                Triple("LinkedIn (Walusimbi Leon)", AUTHOR_LINKEDIN, Icons.Rounded.Link),
                Triple("SGSS on LinkedIn", SGSS_LINKEDIN, Icons.Rounded.Link),
            )
            val total = items.size + 1
            Column(
                modifier = Modifier.enhancedVerticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Spacer(Modifier.height(12.dp))
                items.forEachIndexed { index, (title, url, icon) ->
                    PreferenceItem(
                        containerColor = if (index % 2 == 0) {
                            MaterialTheme.colorScheme.primaryContainer
                        } else {
                            MaterialTheme.colorScheme.secondaryContainer
                        },
                        onClick = { linkHandler.openUri(url) },
                        shape = ShapeDefaults.byIndex(index = index, size = total),
                        startIcon = icon,
                        endIcon = Icons.Rounded.Link,
                        title = title,
                        subtitle = url
                    )
                }
                PreferenceItem(
                    containerColor = MaterialTheme.colorScheme.tertiaryContainer,
                    onClick = {
                        runCatching {
                            activity!!.startActivity(
                                Intent(Intent.ACTION_SENDTO).apply {
                                    data = "mailto:$AUTHOR_EMAIL".toUri()
                                }
                            )
                        }.onFailure {
                            appContext.shareText(AUTHOR_EMAIL)
                        }
                    },
                    shape = ShapeDefaults.byIndex(index = total - 1, size = total),
                    startIcon = Icons.Rounded.AlternateEmail,
                    endIcon = Icons.Rounded.Link,
                    title = stringResource(R.string.email),
                    subtitle = AUTHOR_EMAIL
                )
                Spacer(Modifier.height(16.dp))
            }
        }
    )
}
