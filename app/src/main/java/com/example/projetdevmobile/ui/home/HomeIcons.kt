package com.example.projetdevmobile.ui.home

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

object HomeIcons {
    val Search: ImageVector by lazy {
        ImageVector.Builder(
            name = "Search",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f
        ).apply {
            path(
                fill = SolidColor(Color.Black)
            ) {
                moveTo(15.5f, 14f)
                horizontalLineToRelative(-0.79f)
                lineToRelative(-0.28f, -0.27f)
                curveTo(15.41f, 12.59f, 16f, 11.11f, 16f, 9.5f)
                curveTo(16f, 5.91f, 13.09f, 3f, 9.5f, 3f)
                reflectiveCurveTo(3f, 5.91f, 3f, 9.5f)
                reflectiveCurveTo(5.91f, 16f, 9.5f, 16f)
                curveToRelative(1.61f, 0f, 3.09f, -0.59f, 4.23f, -1.57f)
                lineToRelative(0.27f, 0.28f)
                verticalLineToRelative(0.79f)
                lineToRelative(5f, 4.99f)
                lineTo(20.49f, 19f)
                lineToRelative(-4.99f, -5f)
                close()
                moveTo(9.5f, 14f)
                curveTo(7.01f, 14f, 5f, 11.99f, 5f, 9.5f)
                reflectiveCurveTo(7.01f, 5f, 9.5f, 5f)
                reflectiveCurveTo(14f, 7.01f, 14f, 9.5f)
                reflectiveCurveTo(11.99f, 14f, 9.5f, 14f)
                close()
            }
        }.build()
    }

    val Close: ImageVector by lazy {
        ImageVector.Builder(
            name = "Close",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f
        ).apply {
            path(fill = SolidColor(Color.Black)) {
                moveTo(19f, 6.41f)
                lineTo(17.59f, 5f)
                lineTo(12f, 10.59f)
                lineTo(6.41f, 5f)
                lineTo(5f, 6.41f)
                lineTo(10.59f, 12f)
                lineTo(5f, 17.59f)
                lineTo(6.41f, 19f)
                lineTo(12f, 13.41f)
                lineTo(17.59f, 19f)
                lineTo(19f, 17.59f)
                lineTo(13.41f, 12f)
                close()
            }
        }.build()
    }

    val Person: ImageVector by lazy {
        ImageVector.Builder(
            name = "Person",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f
        ).apply {
            path(fill = SolidColor(Color.Black)) {
                moveTo(12f, 12f)
                curveToRelative(2.21f, 0f, 4f, -1.79f, 4f, -4f)
                reflectiveCurveToRelative(-1.79f, -4f, -4f, -4f)
                reflectiveCurveToRelative(-4f, 1.79f, -4f, 4f)
                reflectiveCurveToRelative(1.79f, 4f, 4f, 4f)
                close()
                moveTo(12f, 14f)
                curveToRelative(-2.67f, 0f, -8f, 1.34f, -8f, 4f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(16f)
                verticalLineToRelative(-2f)
                curveToRelative(0f, -2.66f, -5.33f, -4f, -8f, -4f)
                close()
            }
        }.build()
    }

    val Phone: ImageVector by lazy {
        ImageVector.Builder(
            name = "Phone",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f
        ).apply {
            path(fill = SolidColor(Color.Black)) {
                moveTo(6.62f, 10.79f)
                curveToRelative(1.44f, 2.83f, 3.76f, 5.14f, 6.59f, 6.59f)
                lineToRelative(2.2f, -2.2f)
                curveToRelative(0.27f, -0.27f, 0.67f, -0.36f, 1.02f, -0.24f)
                curveToRelative(1.12f, 0.37f, 2.33f, 0.57f, 3.57f, 0.57f)
                curveToRelative(0.55f, 0f, 1f, 0.45f, 1f, 1f)
                verticalLineTo(20f)
                curveToRelative(0f, 0.55f, -0.45f, 1f, -1f, 1f)
                curveToRelative(-9.39f, 0f, -17f, -7.61f, -17f, -17f)
                curveToRelative(0f, -0.55f, 0.45f, -1f, 1f, -1f)
                horizontalLineToRelative(3.5f)
                curveToRelative(0.55f, 0f, 1f, 0.45f, 1f, 1f)
                curveToRelative(0f, 1.25f, 0.2f, 2.45f, 0.57f, 3.57f)
                curveToRelative(0.11f, 0.35f, 0.03f, 0.74f, -0.25f, 1.02f)
                lineToRelative(-2.2f, 2.2f)
                close()
            }
        }.build()
    }

    val Email: ImageVector by lazy {
        ImageVector.Builder(
            name = "Email",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f
        ).apply {
            path(fill = SolidColor(Color.Black)) {
                moveTo(20f, 4f)
                horizontalLineTo(4f)
                curveToRelative(-1.1f, 0f, -1.99f, 0.9f, -1.99f, 2f)
                lineTo(2f, 18f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(16f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                verticalLineTo(6f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                close()
                moveTo(20f, 8f)
                lineToRelative(-8f, 5f)
                lineToRelative(-8f, -5f)
                verticalLineTo(6f)
                lineToRelative(8f, 5f)
                lineToRelative(8f, -5f)
                verticalLineToRelative(2f)
                close()
            }
        }.build()
    }

    val Location: ImageVector by lazy {
        ImageVector.Builder(
            name = "Location",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f
        ).apply {
            path(fill = SolidColor(Color.Black)) {
                moveTo(12f, 2f)
                curveTo(8.13f, 2f, 5f, 5.13f, 5f, 9f)
                curveToRelative(0f, 5.25f, 7f, 13f, 7f, 13f)
                reflectiveCurveToRelative(7f, -7.75f, 7f, -13f)
                curveToRelative(0f, -3.87f, -3.13f, -7f, -7f, -7f)
                close()
                moveTo(12f, 11.5f)
                curveToRelative(-1.38f, 0f, -2.5f, -1.12f, -2.5f, -2.5f)
                reflectiveCurveToRelative(1.12f, -2.5f, 2.5f, -2.5f)
                reflectiveCurveToRelative(2.5f, 1.12f, 2.5f, 2.5f)
                reflectiveCurveToRelative(-1.12f, 2.5f, -2.5f, 2.5f)
                close()
            }
        }.build()
    }

    val MedicalCross: ImageVector by lazy {
        ImageVector.Builder(
            name = "MedicalCross",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f
        ).apply {
            path(
                fill = SolidColor(Color.Black),
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round
            ) {
                moveTo(19f, 3f)
                horizontalLineTo(5f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                verticalLineToRelative(14f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(14f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                verticalLineTo(5f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                close()
                moveTo(18f, 14f)
                horizontalLineToRelative(-4f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(-4f)
                verticalLineToRelative(-4f)
                horizontalLineTo(6f)
                verticalLineToRelative(-4f)
                horizontalLineToRelative(4f)
                verticalLineTo(6f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(4f)
                close()
            }
        }.build()
    }

    val Facebook: ImageVector by lazy {
        ImageVector.Builder(
            name = "Facebook",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f
        ).apply {
            path(fill = SolidColor(Color.White)) {
                moveTo(14f, 13.5f)
                horizontalLineToRelative(2.5f)
                lineToRelative(1f, -4f)
                horizontalLineTo(14f)
                verticalLineToRelative(-2f)
                curveToRelative(0f, -1.03f, 0f, -2f, 2f, -2f)
                horizontalLineToRelative(1.5f)
                verticalLineTo(2.14f)
                curveToRelative(-0.33f, -0.04f, -1.56f, -0.14f, -2.86f, -0.14f)
                curveToRelative(-2.72f, 0f, -4.64f, 1.66f, -4.64f, 4.7f)
                verticalLineTo(9.5f)
                horizontalLineTo(7f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(3f)
                verticalLineTo(22f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(-8.5f)
                close()
            }
        }.build()
    }

    val Twitter: ImageVector by lazy {
        ImageVector.Builder(
            name = "Twitter",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f
        ).apply {
            path(fill = SolidColor(Color.White)) {
                moveTo(22.46f, 6f)
                curveToRelative(-0.77f, 0.35f, -1.6f, 0.58f, -2.46f, 0.69f)
                curveToRelative(0.88f, -0.53f, 1.56f, -1.37f, 1.88f, -2.38f)
                curveToRelative(-0.83f, 0.5f, -1.75f, 0.85f, -2.72f, 1.05f)
                curveTo(18.37f, 4.5f, 17.26f, 4f, 16f, 4f)
                curveToRelative(-2.35f, 0f, -4.27f, 1.92f, -4.27f, 4.29f)
                curveToRelative(0f, 0.34f, 0.04f, 0.67f, 0.11f, 0.98f)
                curveTo(8.28f, 9.09f, 5.11f, 7.38f, 3f, 4.79f)
                curveToRelative(-0.37f, 0.63f, -0.58f, 1.37f, -0.58f, 2.15f)
                curveToRelative(0f, 1.49f, 0.75f, 2.81f, 1.91f, 3.56f)
                curveToRelative(-0.71f, 0f, -1.37f, -0.2f, -1.95f, -0.5f)
                verticalLineToRelative(0.03f)
                curveToRelative(0f, 2.08f, 1.48f, 3.82f, 3.44f, 4.21f)
                curveToRelative(-0.36f, 0.1f, -0.74f, 0.15f, -1.13f, 0.15f)
                curveToRelative(-0.27f, 0f, -0.54f, -0.03f, -0.8f, -0.08f)
                curveToRelative(0.54f, 1.69f, 2.11f, 2.95f, 4f, 2.98f)
                curveToRelative(-1.46f, 1.16f, -3.31f, 1.84f, -5.33f, 1.84f)
                curveToRelative(-0.34f, 0f, -0.68f, -0.02f, -1.02f, -0.06f)
                curveTo(3.44f, 20.29f, 5.7f, 21f, 8.12f, 21f)
                curveTo(16f, 21f, 20.33f, 14.46f, 20.33f, 8.79f)
                curveToRelative(0f, -0.19f, 0f, -0.37f, -0.01f, -0.56f)
                curveTo(21.17f, 7.62f, 21.88f, 6.86f, 22.46f, 6f)
                close()
            }
        }.build()
    }

    val Instagram: ImageVector by lazy {
        ImageVector.Builder(
            name = "Instagram",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f
        ).apply {
            path(fill = SolidColor(Color.White)) {
                moveTo(7.8f, 2f)
                horizontalLineToRelative(8.4f)
                curveTo(19.4f, 2f, 22f, 4.6f, 22f, 7.8f)
                verticalLineToRelative(8.4f)
                arcToRelative(5.8f, 5.8f, 0f, false, true, -5.8f, 5.8f)
                horizontalLineTo(7.8f)
                curveTo(4.6f, 22f, 2f, 19.4f, 2f, 16.2f)
                verticalLineTo(7.8f)
                arcTo(5.8f, 5.8f, 0f, false, true, 7.8f, 2f)
                moveToRelative(-0.2f, 2f)
                arcTo(3.6f, 3.6f, 0f, false, false, 4f, 7.6f)
                verticalLineToRelative(8.8f)
                curveTo(4f, 18.39f, 5.61f, 20f, 7.6f, 20f)
                horizontalLineToRelative(8.8f)
                arcToRelative(3.6f, 3.6f, 0f, false, false, 3.6f, -3.6f)
                verticalLineTo(7.6f)
                curveTo(20f, 5.61f, 18.39f, 4f, 16.4f, 4f)
                horizontalLineTo(7.6f)
                moveToRelative(9.65f, 1.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 1.25f, 1.25f)
                arcTo(1.25f, 1.25f, 0f, false, true, 17.25f, 8f)
                arcTo(1.25f, 1.25f, 0f, false, true, 16f, 6.75f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 1.25f, -1.25f)
                moveTo(12f, 7f)
                arcToRelative(5f, 5f, 0f, false, true, 5f, 5f)
                arcToRelative(5f, 5f, 0f, false, true, -5f, 5f)
                arcToRelative(5f, 5f, 0f, false, true, -5f, -5f)
                arcToRelative(5f, 5f, 0f, false, true, 5f, -5f)
                moveToRelative(0f, 2f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, 3f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, 3f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, -3f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, -3f)
                close()
            }
        }.build()
    }
}
