package com.skyd.settings

import androidx.annotation.IntRange
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.ListItemDefaults
import androidx.compose.material3.ListItemShapes
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.RadioButton
import androidx.compose.material3.SegmentedListItem
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderState
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.VerticalDivider
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.rememberVectorPainter
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.role
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.toggleableState
import androidx.compose.ui.state.ToggleableState
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.skyd.settings.dsl.SettingsBaseItemScope
import com.skyd.settings.dsl.SettingsOtherItemScope


@Composable
fun SettingsOtherItemScope.BannerItem(content: @Composable () -> Unit) {
    Column {
        val contentColor = LocalContentColor.current alwaysLight true
        CompositionLocalProvider(
            LocalContentColor provides contentColor,
            LocalSettingsStyle provides SettingsStyle(
                itemHorizontalSpace = 0.dp,
                itemVerticalSpace = 0.dp,
                baseItemBackground = Color.Transparent,
                baseItemContentColor = contentColor,
                baseItemVerticalPadding = 21.dp,
                baseItemRoundTop = true,
                baseItemRoundBottom = true,
            ),
        ) {
            Box(
                modifier = Modifier
                    .padding(horizontal = 16.dp)
                    .clip(RoundedCornerShape(36))
                    .background(MaterialTheme.colorScheme.primaryContainer alwaysLight true)
            ) {
                content()
            }
        }
    }
}

@Composable
fun SelectedItem(selected: Boolean, content: @Composable () -> Unit) {
    CompositionLocalProvider(
        LocalSettingsStyle provides LocalSettingsStyle.current.copy(
            baseItemSelected = selected,
        )
    ) {
        content()
    }
}

@Composable
fun SettingsBaseItemScope.SliderSettingsItem(
    imageVector: ImageVector?,
    text: String,
    state: SliderState,
    modifier: Modifier = Modifier,
    onValueChangeFinished: (() -> Unit)? = null,
    labelFormatter: (Float) -> String = { it.toString() },
    enabled: Boolean = SettingsDefaults.baseItemEnabled,
    onValueChange: (Float) -> Unit,
) {
    SliderSettingsItem(
        painter = imageVector?.let { rememberVectorPainter(image = it) },
        text = text,
        state = state,
        modifier = modifier,
        onValueChangeFinished = onValueChangeFinished,
        labelFormatter = labelFormatter,
        enabled = enabled,
        onValueChange = onValueChange,
    )
}

@Composable
fun SettingsBaseItemScope.SliderSettingsItem(
    painter: Painter?,
    text: String,
    state: SliderState,
    modifier: Modifier = Modifier,
    onValueChangeFinished: (() -> Unit)? = null,
    labelFormatter: (Float) -> String = { it.toString() },
    enabled: Boolean = SettingsDefaults.baseItemEnabled,
    onValueChange: (Float) -> Unit,
) {
    BaseSettingsItem(
        icon = painter,
        text = text,
        modifier = modifier,
        enabled = enabled,
        description = {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Slider(
                    state = state,
                    onValueChange = onValueChange,
                    modifier = Modifier.weight(1f),
                    enabled = enabled,
                    onValueChangeFinished = onValueChangeFinished,
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(text = labelFormatter(state.value))
            }
        },
    )
}

@Composable
fun SettingsBaseItemScope.SliderSettingsItem(
    imageVector: ImageVector?,
    text: String,
    value: Float,
    modifier: Modifier = Modifier,
    valueRange: ClosedFloatingPointRange<Float> = 0f..1f,
    @IntRange(from = 0)
    steps: Int = 0,
    onValueChangeFinished: (() -> Unit)? = null,
    labelFormatter: (Float) -> String = { it.toString() },
    enabled: Boolean = SettingsDefaults.baseItemEnabled,
    onValueChange: (Float) -> Unit,
) {
    SliderSettingsItem(
        painter = imageVector?.let { rememberVectorPainter(image = it) },
        text = text,
        value = value,
        modifier = modifier,
        valueRange = valueRange,
        steps = steps,
        onValueChangeFinished = onValueChangeFinished,
        labelFormatter = labelFormatter,
        enabled = enabled,
        onValueChange = onValueChange,
    )
}

@Composable
fun SettingsBaseItemScope.SliderSettingsItem(
    painter: Painter?,
    text: String,
    value: Float,
    modifier: Modifier = Modifier,
    valueRange: ClosedFloatingPointRange<Float> = 0f..1f,
    @IntRange(from = 0)
    steps: Int = 0,
    onValueChangeFinished: (() -> Unit)? = null,
    labelFormatter: (Float) -> String = { it.toString() },
    enabled: Boolean = SettingsDefaults.baseItemEnabled,
    onValueChange: (Float) -> Unit,
) {
    val state = remember(steps, valueRange) {
        SliderState(
            value = value,
            steps = steps,
            trackRange = valueRange,
        )
    }
    state.value = value
    SliderSettingsItem(
        painter = painter,
        text = text,
        state = state,
        modifier = modifier,
        onValueChangeFinished = onValueChangeFinished,
        labelFormatter = labelFormatter,
        enabled = enabled,
        onValueChange = onValueChange,
    )
}

@Composable
fun SettingsBaseItemScope.SwitchSettingsItem(
    checked: Boolean,
    text: String,
    imageVector: ImageVector?,
    modifier: Modifier = Modifier,
    description: String? = null,
    enabled: Boolean = SettingsDefaults.baseItemEnabled,
    onCheckedChange: ((Boolean) -> Unit)?,
) {
    SwitchSettingsItem(
        painter = imageVector?.let { rememberVectorPainter(image = it) },
        text = text,
        modifier = modifier,
        description = description,
        checked = checked,
        enabled = enabled,
        onCheckedChange = onCheckedChange,
    )
}

@Composable
fun SettingsBaseItemScope.SwitchSettingsItem(
    checked: Boolean,
    text: String,
    painter: Painter?,
    modifier: Modifier = Modifier,
    description: String? = null,
    enabled: Boolean = SettingsDefaults.baseItemEnabled,
    onCheckedChange: ((Boolean) -> Unit)?,
) {
    val interactionSource: MutableInteractionSource = remember { MutableInteractionSource() }
    SettingsListItem(
        modifier = modifier.semantics {
            role = Role.Switch
            toggleableState = ToggleableState(checked)
        },
        icon = painter,
        text = text,
        description = description?.let {
            {
                Text(
                    text = it,
                    maxLines = 3,
                    overflow = TextOverflow.Ellipsis,
                )
            }
        },
        enabled = enabled,
        onClick = onCheckedChange?.let { callback -> { callback(!checked) } },
        interactionSource = interactionSource,
    ) {
        Switch(
            checked = checked,
            enabled = enabled,
            onCheckedChange = onCheckedChange,
            interactionSource = interactionSource,
        )
    }
}

@Composable
fun SettingsBaseItemScope.SwitchBaseSettingsItem(
    checked: Boolean,
    text: String,
    imageVector: ImageVector?,
    modifier: Modifier = Modifier,
    description: String? = null,
    enabled: Boolean = SettingsDefaults.baseItemEnabled,
    onClick: (() -> Unit)? = null,
    onLongClick: (() -> Unit)? = null,
    extraContent: (@Composable () -> Unit)? = null,
    onCheckedChange: ((Boolean) -> Unit)?,
) {
    SwitchBaseSettingsItem(
        checked = checked,
        text = text,
        painter = imageVector?.let { rememberVectorPainter(image = it) },
        modifier = modifier,
        description = description,
        enabled = enabled,
        onClick = onClick,
        onLongClick = onLongClick,
        extraContent = extraContent,
        onCheckedChange = onCheckedChange,
    )
}

@Composable
fun SettingsBaseItemScope.SwitchBaseSettingsItem(
    checked: Boolean,
    text: String,
    painter: Painter?,
    modifier: Modifier = Modifier,
    description: String? = null,
    enabled: Boolean = SettingsDefaults.baseItemEnabled,
    onClick: (() -> Unit)? = null,
    onLongClick: (() -> Unit)? = null,
    extraContent: (@Composable () -> Unit)? = null,
    onCheckedChange: ((Boolean) -> Unit)?,
) {
    BaseSettingsItem(
        modifier = modifier,
        icon = painter,
        text = text,
        descriptionText = description,
        enabled = enabled,
        onClick = onClick,
        onLongClick = onLongClick,
        extraContent = extraContent,
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            VerticalDivider(modifier = Modifier.height(32.dp))
            Spacer(modifier = Modifier.width(16.dp))
            Switch(
                checked = checked,
                enabled = enabled,
                onCheckedChange = onCheckedChange,
            )
        }
    }
}

@Composable
fun SettingsBaseItemScope.RadioSettingsItem(
    imageVector: ImageVector?,
    text: String,
    modifier: Modifier = Modifier,
    description: String? = null,
    selected: Boolean = false,
    enabled: Boolean = SettingsDefaults.baseItemEnabled,
    onClick: (() -> Unit)? = null,
) {
    RadioSettingsItem(
        painter = imageVector?.let { rememberVectorPainter(image = it) },
        text = text,
        modifier = modifier,
        description = description,
        selected = selected,
        enabled = enabled,
        onClick = onClick,
    )
}

@Composable
fun SettingsBaseItemScope.RadioSettingsItem(
    painter: Painter?,
    text: String,
    modifier: Modifier = Modifier,
    description: String? = null,
    selected: Boolean = false,
    enabled: Boolean = SettingsDefaults.baseItemEnabled,
    onClick: (() -> Unit)? = null,
) {
    val interactionSource: MutableInteractionSource = remember { MutableInteractionSource() }
    SettingsListItem(
        modifier = modifier,
        icon = painter,
        text = text,
        description = description?.let {
            {
                Text(
                    text = it,
                    maxLines = 3,
                    overflow = TextOverflow.Ellipsis,
                )
            }
        },
        enabled = enabled,
        selectable = true,
        selected = selected,
        onClick = onClick,
        interactionSource = interactionSource,
    ) {
        RadioButton(
            selected = selected,
            onClick = null,
            enabled = enabled,
            interactionSource = interactionSource,
        )
    }
}

@Composable
fun SettingsBaseItemScope.ColorSettingsItem(
    imageVector: ImageVector?,
    text: String,
    modifier: Modifier = Modifier,
    description: String? = null,
    onClick: (() -> Unit)? = null,
    initColor: Color,
) {
    ColorSettingsItem(
        painter = imageVector?.let { rememberVectorPainter(image = it) },
        text = text,
        modifier = modifier,
        description = description,
        onClick = onClick,
        initColor = initColor,
    )
}

@Composable
fun SettingsBaseItemScope.ColorSettingsItem(
    painter: Painter?,
    text: String,
    modifier: Modifier = Modifier,
    description: String? = null,
    onClick: (() -> Unit)? = null,
    initColor: Color,
) {
    BaseSettingsItem(
        icon = painter,
        text = text,
        modifier = modifier,
        descriptionText = description,
        onClick = onClick,
    ) {
        IconButton(onClick = { onClick?.invoke() }) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        color = initColor,
                        shape = RoundedCornerShape(50.dp),
                    )
            )
        }
    }
}

@Composable
fun SettingsBaseItemScope.BaseSettingsItem(
    modifier: Modifier = Modifier,
    icon: Painter?,
    text: String,
    descriptionText: String? = null,
    enabled: Boolean = SettingsDefaults.baseItemEnabled,
    onClick: (() -> Unit)? = null,
    onLongClick: (() -> Unit)? = null,
    extraContent: (@Composable () -> Unit)? = null,
    content: (@Composable () -> Unit)? = null,
) {
    BaseSettingsItem(
        modifier = modifier,
        icon = icon,
        text = text,
        description = if (descriptionText != null) {
            {
                Text(
                    text = descriptionText,
                    maxLines = 3,
                    overflow = TextOverflow.Ellipsis,
                )
            }
        } else {
            null
        },
        enabled = enabled,
        onClick = onClick,
        onLongClick = onLongClick,
        extraContent = extraContent,
        content = content,
    )
}

@Composable
fun SettingsBaseItemScope.BaseSettingsItem(
    modifier: Modifier = Modifier,
    icon: Painter?,
    text: String,
    description: (@Composable () -> Unit)? = null,
    enabled: Boolean = SettingsDefaults.baseItemEnabled,
    onClick: (() -> Unit)? = null,
    onLongClick: (() -> Unit)? = null,
    extraContent: (@Composable () -> Unit)? = null,
    content: (@Composable () -> Unit)? = null,
) {
    val selectedState = SettingsDefaults.baseItemSelected
    SettingsListItem(
        modifier = modifier,
        icon = icon,
        text = text,
        description = description,
        enabled = enabled,
        selectable = selectedState != null,
        selected = selectedState == true,
        onClick = onClick,
        onLongClick = onLongClick,
        extraContent = extraContent,
        trailingContent = content,
    )
}

@Composable
private fun currentSegmentedShapes(): ListItemShapes {
    val roundTop = SettingsDefaults.baseItemRoundTop
    val roundBottom = SettingsDefaults.baseItemRoundBottom
    return when {
        roundTop && roundBottom -> ListItemDefaults.segmentedShapes(index = 0, count = 1)
        roundTop -> ListItemDefaults.segmentedShapes(index = 0, count = 2)
        roundBottom -> ListItemDefaults.segmentedShapes(index = 1, count = 2)
        else -> ListItemDefaults.segmentedShapes(index = 1, count = 3)
    }
}

@Composable
private fun SettingsListItem(
    modifier: Modifier = Modifier,
    icon: Painter?,
    text: String,
    description: (@Composable () -> Unit)? = null,
    enabled: Boolean = SettingsDefaults.baseItemEnabled,
    selectable: Boolean = false,
    selected: Boolean = false,
    onClick: (() -> Unit)? = null,
    onLongClick: (() -> Unit)? = null,
    extraContent: (@Composable () -> Unit)? = null,
    interactionSource: MutableInteractionSource? = null,
    trailingContent: (@Composable () -> Unit)? = null,
) {
    val shapes = currentSegmentedShapes()
    val customContentColor = SettingsDefaults.baseItemContentColor
    val containerColor = SettingsDefaults.baseItemBackground
    val colors = ListItemDefaults.segmentedColors(
        containerColor = containerColor,
        disabledContainerColor = containerColor,
        contentColor = customContentColor ?: Color.Unspecified,
        leadingContentColor = customContentColor ?: Color.Unspecified,
        supportingContentColor = customContentColor ?: Color.Unspecified,
        trailingContentColor = customContentColor ?: Color.Unspecified,
    )
    val contentPadding = PaddingValues(
        horizontal = 16.dp,
        vertical = SettingsDefaults.baseItemVerticalPadding,
    )
    val leading: (@Composable () -> Unit)? = icon?.let { painter ->
        {
            if (SettingsDefaults.baseItemUseColorfulIcon) {
                Image(
                    modifier = Modifier.size(24.dp),
                    painter = painter,
                    contentDescription = null,
                )
            } else {
                Icon(
                    modifier = Modifier.size(24.dp),
                    painter = painter,
                    contentDescription = null,
                )
            }
        }
    }
    val headlineContent: @Composable () -> Unit = {
        Column {
            Text(
                text = text,
                fontSize = 20.sp,
                style = MaterialTheme.typography.titleLarge,
                maxLines = 3,
                overflow = TextOverflow.Ellipsis,
            )
            extraContent?.invoke()
        }
    }

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(
                horizontal = SettingsDefaults.itemHorizontalSpace,
                vertical = SettingsDefaults.itemVerticalSpace,
            ),
    ) {
        val itemModifier = if (onClick == null) {
            Modifier
                .fillMaxWidth()
                .clip(shapes.shape)
                .then(modifier)
        } else {
            Modifier
                .fillMaxWidth()
                .then(modifier)
        }
        when {
            selectable && onClick != null -> SegmentedListItem(
                selected = selected,
                onClick = onClick,
                shapes = shapes,
                modifier = itemModifier,
                enabled = enabled,
                leadingContent = leading,
                trailingContent = trailingContent,
                supportingContent = description,
                onLongClick = onLongClick,
                colors = colors,
                contentPadding = contentPadding,
                interactionSource = interactionSource,
                content = headlineContent,
            )

            onClick != null -> SegmentedListItem(
                onClick = onClick,
                shapes = shapes,
                modifier = itemModifier,
                enabled = enabled,
                leadingContent = leading,
                trailingContent = trailingContent,
                supportingContent = description,
                onLongClick = onLongClick,
                colors = colors,
                contentPadding = contentPadding,
                interactionSource = interactionSource,
                content = headlineContent,
            )

            else -> SegmentedListItem(
                shapes = shapes,
                modifier = itemModifier,
                enabled = enabled,
                leadingContent = leading,
                trailingContent = trailingContent,
                supportingContent = description,
                colors = if (selected) {
                    colors.copy(
                        containerColor = colors.selectedContainerColor,
                        contentColor = colors.selectedContentColor,
                        leadingContentColor = colors.selectedLeadingContentColor,
                        supportingContentColor = colors.selectedSupportingContentColor,
                        trailingContentColor = colors.selectedTrailingContentColor,
                    )
                } else {
                    colors
                },
                contentPadding = contentPadding,
                content = headlineContent,
            )
        }
    }
}

@Composable
fun SettingsOtherItemScope.CategorySettingsItem(text: String) {
    Text(
        modifier = Modifier.padding(
            start = 20.dp,
            end = 20.dp,
            bottom = 8.dp,
        ),
        text = text,
        style = MaterialTheme.typography.titleMedium,
        color = MaterialTheme.colorScheme.primary,
        maxLines = 3,
        overflow = TextOverflow.Ellipsis,
    )
}

@Composable
fun SettingsOtherItemScope.TipSettingsItem(text: String) {
    Column(
        modifier = Modifier.padding(horizontal = 20.dp, vertical = 12.dp)
    ) {
        Icon(imageVector = Icons.Outlined.Info, contentDescription = null)
        Spacer(modifier = Modifier.height(10.dp))
        Text(text = text, style = MaterialTheme.typography.bodyMedium)
    }
}

@Composable
fun SettingsOtherItemScope.TipSettingsItem(text: AnnotatedString) {
    Column(
        modifier = Modifier.padding(horizontal = 20.dp, vertical = 12.dp)
    ) {
        Icon(imageVector = Icons.Outlined.Info, contentDescription = null)
        Spacer(modifier = Modifier.height(10.dp))
        Text(text = text, style = MaterialTheme.typography.bodyMedium)
    }
}
