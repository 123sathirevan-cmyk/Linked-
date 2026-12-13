package ai.antigem.ui.icons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.PathParser
import androidx.compose.ui.unit.dp

/**
 * Lucide icons (https://lucide.dev, ISC license, see third_party/lucide/LICENSE): thin rounded line icons, drawn here
 * as Compose vectors so the app needs no extra library. Generated from the Lucide SVG files; only the icons the app
 * uses are included. Arrows and chevrons mirror in right-to-left languages.
 */
object LucideIcons {
    val Activity: ImageVector by lazy {
      lucide("Activity", false,
        "M22 12h-2.48a2 2 0 0 0-1.93 1.46l-2.35 8.36a.25.25 0 0 1-.48 0L9.24 2.18a.25.25 0 0 0-.48 0l-2.35 8.36A2 2 0 0 1 4.49 12H2")
    }

    val AlignLeft: ImageVector by lazy {
      lucide("AlignLeft", false,
        "M15 12H3",
        "M17 18H3",
        "M21 6H3")
    }

    val AlignVerticalJustifyCenter: ImageVector by lazy {
      lucide("AlignVerticalJustifyCenter", false,
        "M7 16h10a2 2 0 0 1 2 2v2a2 2 0 0 1 -2 2h-10a2 2 0 0 1 -2 -2v-2a2 2 0 0 1 2 -2Z",
        "M9 2h6a2 2 0 0 1 2 2v2a2 2 0 0 1 -2 2h-6a2 2 0 0 1 -2 -2v-2a2 2 0 0 1 2 -2Z",
        "M2 12h20")
    }

    val AppWindow: ImageVector by lazy {
      lucide("AppWindow", false,
        "M4 4h16a2 2 0 0 1 2 2v12a2 2 0 0 1 -2 2h-16a2 2 0 0 1 -2 -2v-12a2 2 0 0 1 2 -2Z",
        "M10 4v4",
        "M2 8h20",
        "M6 4v4")
    }

    val Archive: ImageVector by lazy {
      lucide("Archive", false,
        "M3 3h18a1 1 0 0 1 1 1v3a1 1 0 0 1 -1 1h-18a1 1 0 0 1 -1 -1v-3a1 1 0 0 1 1 -1Z",
        "M4 8v11a2 2 0 0 0 2 2h12a2 2 0 0 0 2-2V8",
        "M10 12h4")
    }

    val ArchiveRestore: ImageVector by lazy {
      lucide("ArchiveRestore", false,
        "M3 3h18a1 1 0 0 1 1 1v3a1 1 0 0 1 -1 1h-18a1 1 0 0 1 -1 -1v-3a1 1 0 0 1 1 -1Z",
        "M4 8v11a2 2 0 0 0 2 2h2",
        "M20 8v11a2 2 0 0 1-2 2h-2",
        "m9 15 3-3 3 3",
        "M12 12v9")
    }

    val ArrowDown: ImageVector by lazy {
      lucide("ArrowDown", false,
        "M12 5v14",
        "m19 12-7 7-7-7")
    }

    val ArrowDownWideNarrow: ImageVector by lazy {
      lucide("ArrowDownWideNarrow", false,
        "m3 16 4 4 4-4",
        "M7 20V4",
        "M11 4h10",
        "M11 8h7",
        "M11 12h4")
    }

    val ArrowLeft: ImageVector by lazy {
      lucide("ArrowLeft", true,
        "m12 19-7-7 7-7",
        "M19 12H5")
    }

    val ArrowLeftRight: ImageVector by lazy {
      lucide("ArrowLeftRight", false,
        "M8 3 4 7l4 4",
        "M4 7h16",
        "m16 21 4-4-4-4",
        "M20 17H4")
    }

    val ArrowRight: ImageVector by lazy {
      lucide("ArrowRight", true,
        "M5 12h14",
        "m12 5 7 7-7 7")
    }

    val ArrowUp: ImageVector by lazy {
      lucide("ArrowUp", false,
        "m5 12 7-7 7 7",
        "M12 19V5")
    }

    val ArrowUpDown: ImageVector by lazy {
      lucide("ArrowUpDown", false,
        "m21 16-4 4-4-4",
        "M17 20V4",
        "m3 8 4-4 4 4",
        "M7 4v16")
    }

    val AudioLines: ImageVector by lazy {
      lucide("AudioLines", false,
        "M2 10v3",
        "M6 6v11",
        "M10 3v18",
        "M14 8v7",
        "M18 5v13",
        "M22 10v3")
    }

    val Award: ImageVector by lazy {
      lucide("Award", false,
        "m15.477 12.89 1.515 8.526a.5.5 0 0 1-.81.47l-3.58-2.687a1 1 0 0 0-1.197 0l-3.586 2.686a.5.5 0 0 1-.81-.469l1.514-8.526",
        "M6 8a6 6 0 1 0 12 0a6 6 0 1 0 -12 0Z")
    }

    val BadgeAlert: ImageVector by lazy {
      lucide("BadgeAlert", false,
        "M3.85 8.62a4 4 0 0 1 4.78-4.77 4 4 0 0 1 6.74 0 4 4 0 0 1 4.78 4.78 4 4 0 0 1 0 6.74 4 4 0 0 1-4.77 4.78 4 4 0 0 1-6.75 0 4 4 0 0 1-4.78-4.77 4 4 0 0 1 0-6.76Z",
        "M12 8L12 12",
        "M12 16L12.01 16")
    }

    val BadgeCheck: ImageVector by lazy {
      lucide("BadgeCheck", false,
        "M3.85 8.62a4 4 0 0 1 4.78-4.77 4 4 0 0 1 6.74 0 4 4 0 0 1 4.78 4.78 4 4 0 0 1 0 6.74 4 4 0 0 1-4.77 4.78 4 4 0 0 1-6.75 0 4 4 0 0 1-4.78-4.77 4 4 0 0 1 0-6.76Z",
        "m9 12 2 2 4-4")
    }

    val Ban: ImageVector by lazy {
      lucide("Ban", false,
        "M2 12a10 10 0 1 0 20 0a10 10 0 1 0 -20 0Z",
        "m4.9 4.9 14.2 14.2")
    }

    val Bell: ImageVector by lazy {
      lucide("Bell", false,
        "M10.268 21a2 2 0 0 0 3.464 0",
        "M3.262 15.326A1 1 0 0 0 4 17h16a1 1 0 0 0 .74-1.673C19.41 13.956 18 12.499 18 8A6 6 0 0 0 6 8c0 4.499-1.411 5.956-2.738 7.326")
    }

    val BellRing: ImageVector by lazy {
      lucide("BellRing", false,
        "M10.268 21a2 2 0 0 0 3.464 0",
        "M22 8c0-2.3-.8-4.3-2-6",
        "M3.262 15.326A1 1 0 0 0 4 17h16a1 1 0 0 0 .74-1.673C19.41 13.956 18 12.499 18 8A6 6 0 0 0 6 8c0 4.499-1.411 5.956-2.738 7.326",
        "M4 2C2.8 3.7 2 5.7 2 8")
    }

    val Blocks: ImageVector by lazy {
      lucide("Blocks", false,
        "M15 3h5a1 1 0 0 1 1 1v5a1 1 0 0 1 -1 1h-5a1 1 0 0 1 -1 -1v-5a1 1 0 0 1 1 -1Z",
        "M10 21V8a1 1 0 0 0-1-1H4a1 1 0 0 0-1 1v12a1 1 0 0 0 1 1h12a1 1 0 0 0 1-1v-5a1 1 0 0 0-1-1H3")
    }

    val Bluetooth: ImageVector by lazy {
      lucide("Bluetooth", false,
        "m7 7 10 10-5 5V2l5 5L7 17")
    }

    val Book: ImageVector by lazy {
      lucide("Book", false,
        "M4 19.5v-15A2.5 2.5 0 0 1 6.5 2H19a1 1 0 0 1 1 1v18a1 1 0 0 1-1 1H6.5a1 1 0 0 1 0-5H20")
    }

    val BookOpen: ImageVector by lazy {
      lucide("BookOpen", false,
        "M12 7v14",
        "M3 18a1 1 0 0 1-1-1V4a1 1 0 0 1 1-1h5a4 4 0 0 1 4 4 4 4 0 0 1 4-4h5a1 1 0 0 1 1 1v13a1 1 0 0 1-1 1h-6a3 3 0 0 0-3 3 3 3 0 0 0-3-3z")
    }

    val BookmarkPlus: ImageVector by lazy {
      lucide("BookmarkPlus", false,
        "m19 21-7-4-7 4V5a2 2 0 0 1 2-2h10a2 2 0 0 1 2 2v16z",
        "M12 7L12 13",
        "M15 10L9 10")
    }

    val Bot: ImageVector by lazy {
      lucide("Bot", false,
        "M12 8V4H8",
        "M6 8h12a2 2 0 0 1 2 2v8a2 2 0 0 1 -2 2h-12a2 2 0 0 1 -2 -2v-8a2 2 0 0 1 2 -2Z",
        "M2 14h2",
        "M20 14h2",
        "M15 13v2",
        "M9 13v2")
    }

    val Braces: ImageVector by lazy {
      lucide("Braces", false,
        "M8 3H7a2 2 0 0 0-2 2v5a2 2 0 0 1-2 2 2 2 0 0 1 2 2v5c0 1.1.9 2 2 2h1",
        "M16 21h1a2 2 0 0 0 2-2v-5c0-1.1.9-2 2-2a2 2 0 0 1-2-2V5a2 2 0 0 0-2-2h-1")
    }

    val Brain: ImageVector by lazy {
      lucide("Brain", false,
        "M12 5a3 3 0 1 0-5.997.125 4 4 0 0 0-2.526 5.77 4 4 0 0 0 .556 6.588A4 4 0 1 0 12 18Z",
        "M12 5a3 3 0 1 1 5.997.125 4 4 0 0 1 2.526 5.77 4 4 0 0 1-.556 6.588A4 4 0 1 1 12 18Z",
        "M15 13a4.5 4.5 0 0 1-3-4 4.5 4.5 0 0 1-3 4",
        "M17.599 6.5a3 3 0 0 0 .399-1.375",
        "M6.003 5.125A3 3 0 0 0 6.401 6.5",
        "M3.477 10.896a4 4 0 0 1 .585-.396",
        "M19.938 10.5a4 4 0 0 1 .585.396",
        "M6 18a4 4 0 0 1-1.967-.516",
        "M19.967 17.484A4 4 0 0 1 18 18")
    }

    val Brush: ImageVector by lazy {
      lucide("Brush", false,
        "m9.06 11.9 8.07-8.06a2.85 2.85 0 1 1 4.03 4.03l-8.06 8.08",
        "M7.07 14.94c-1.66 0-3 1.35-3 3.02 0 1.33-2.5 1.52-2 2.02 1.08 1.1 2.49 2.02 4 2.02 2.2 0 4-1.8 4-4.04a3.01 3.01 0 0 0-3-3.02z")
    }

    val Bug: ImageVector by lazy {
      lucide("Bug", false,
        "m8 2 1.88 1.88",
        "M14.12 3.88 16 2",
        "M9 7.13v-1a3.003 3.003 0 1 1 6 0v1",
        "M12 20c-3.3 0-6-2.7-6-6v-3a4 4 0 0 1 4-4h4a4 4 0 0 1 4 4v3c0 3.3-2.7 6-6 6",
        "M12 20v-9",
        "M6.53 9C4.6 8.8 3 7.1 3 5",
        "M6 13H2",
        "M3 21c0-2.1 1.7-3.9 3.8-4",
        "M20.97 5c0 2.1-1.6 3.8-3.5 4",
        "M22 13h-4",
        "M17.2 17c2.1.1 3.8 1.9 3.8 4")
    }

    val Cable: ImageVector by lazy {
      lucide("Cable", false,
        "M17 21v-2a1 1 0 0 1-1-1v-1a2 2 0 0 1 2-2h2a2 2 0 0 1 2 2v1a1 1 0 0 1-1 1",
        "M19 15V6.5a1 1 0 0 0-7 0v11a1 1 0 0 1-7 0V9",
        "M21 21v-2h-4",
        "M3 5h4V3",
        "M7 5a1 1 0 0 1 1 1v1a2 2 0 0 1-2 2H4a2 2 0 0 1-2-2V6a1 1 0 0 1 1-1V3")
    }

    val Calendar: ImageVector by lazy {
      lucide("Calendar", false,
        "M8 2v4",
        "M16 2v4",
        "M5 4h14a2 2 0 0 1 2 2v14a2 2 0 0 1 -2 2h-14a2 2 0 0 1 -2 -2v-14a2 2 0 0 1 2 -2Z",
        "M3 10h18")
    }

    val Camera: ImageVector by lazy {
      lucide("Camera", false,
        "M14.5 4h-5L7 7H4a2 2 0 0 0-2 2v9a2 2 0 0 0 2 2h16a2 2 0 0 0 2-2V9a2 2 0 0 0-2-2h-3l-2.5-3z",
        "M9 13a3 3 0 1 0 6 0a3 3 0 1 0 -6 0Z")
    }

    val Captions: ImageVector by lazy {
      lucide("Captions", false,
        "M5 5h14a2 2 0 0 1 2 2v10a2 2 0 0 1 -2 2h-14a2 2 0 0 1 -2 -2v-10a2 2 0 0 1 2 -2Z",
        "M7 15h4M15 15h2M7 11h2M13 11h4")
    }

    val CaptionsOff: ImageVector by lazy {
      lucide("CaptionsOff", false,
        "M10.5 5H19a2 2 0 0 1 2 2v8.5",
        "M17 11h-.5",
        "M19 19H5a2 2 0 0 1-2-2V7a2 2 0 0 1 2-2",
        "m2 2 20 20",
        "M7 11h4",
        "M7 15h2.5")
    }

    val ChartLine: ImageVector by lazy {
      lucide("ChartLine", false,
        "M3 3v16a2 2 0 0 0 2 2h16",
        "m19 9-5 5-4-4-3 3")
    }

    val ChartPie: ImageVector by lazy {
      lucide("ChartPie", false,
        "M21 12c.552 0 1.005-.449.95-.998a10 10 0 0 0-8.953-8.951c-.55-.055-.998.398-.998.95v8a1 1 0 0 0 1 1z",
        "M21.21 15.89A10 10 0 1 1 8 2.83")
    }

    val Check: ImageVector by lazy {
      lucide("Check", false,
        "M20 6 9 17l-5-5")
    }

    val CheckCheck: ImageVector by lazy {
      lucide("CheckCheck", false,
        "M18 6 7 17l-5-5",
        "m22 10-7.5 7.5L13 16")
    }

    val ChevronDown: ImageVector by lazy {
      lucide("ChevronDown", false,
        "m6 9 6 6 6-6")
    }

    val ChevronLeft: ImageVector by lazy {
      lucide("ChevronLeft", true,
        "m15 18-6-6 6-6")
    }

    val ChevronRight: ImageVector by lazy {
      lucide("ChevronRight", true,
        "m9 18 6-6-6-6")
    }

    val ChevronUp: ImageVector by lazy {
      lucide("ChevronUp", false,
        "m18 15-6-6-6 6")
    }

    val ChevronsDown: ImageVector by lazy {
      lucide("ChevronsDown", false,
        "m7 6 5 5 5-5",
        "m7 13 5 5 5-5")
    }

    val ChevronsUpDown: ImageVector by lazy {
      lucide("ChevronsUpDown", false,
        "m7 15 5 5 5-5",
        "m7 9 5-5 5 5")
    }

    val Circle: ImageVector by lazy {
      lucide("Circle", false,
        "M2 12a10 10 0 1 0 20 0a10 10 0 1 0 -20 0Z")
    }

    val CircleAlert: ImageVector by lazy {
      lucide("CircleAlert", false,
        "M2 12a10 10 0 1 0 20 0a10 10 0 1 0 -20 0Z",
        "M12 8L12 12",
        "M12 16L12.01 16")
    }

    val CircleCheck: ImageVector by lazy {
      lucide("CircleCheck", false,
        "M2 12a10 10 0 1 0 20 0a10 10 0 1 0 -20 0Z",
        "m9 12 2 2 4-4")
    }

    val CircleDollarSign: ImageVector by lazy {
      lucide("CircleDollarSign", false,
        "M2 12a10 10 0 1 0 20 0a10 10 0 1 0 -20 0Z",
        "M16 8h-6a2 2 0 1 0 0 4h4a2 2 0 1 1 0 4H8",
        "M12 18V6")
    }

    val CircleDot: ImageVector by lazy {
      lucide("CircleDot", false,
        "M2 12a10 10 0 1 0 20 0a10 10 0 1 0 -20 0Z",
        "M11 12a1 1 0 1 0 2 0a1 1 0 1 0 -2 0Z")
    }

    val CircleHelp: ImageVector by lazy {
      lucide("CircleHelp", false,
        "M2 12a10 10 0 1 0 20 0a10 10 0 1 0 -20 0Z",
        "M9.09 9a3 3 0 0 1 5.83 1c0 2-3 3-3 3",
        "M12 17h.01")
    }

    val CircleMinus: ImageVector by lazy {
      lucide("CircleMinus", false,
        "M2 12a10 10 0 1 0 20 0a10 10 0 1 0 -20 0Z",
        "M8 12h8")
    }

    val CirclePause: ImageVector by lazy {
      lucide("CirclePause", false,
        "M2 12a10 10 0 1 0 20 0a10 10 0 1 0 -20 0Z",
        "M10 15L10 9",
        "M14 15L14 9")
    }

    val CirclePlay: ImageVector by lazy {
      lucide("CirclePlay", false,
        "M2 12a10 10 0 1 0 20 0a10 10 0 1 0 -20 0Z",
        "M10 8 L16 12 L10 16 L10 8Z")
    }

    val CirclePlus: ImageVector by lazy {
      lucide("CirclePlus", false,
        "M2 12a10 10 0 1 0 20 0a10 10 0 1 0 -20 0Z",
        "M8 12h8",
        "M12 8v8")
    }

    val CircleStop: ImageVector by lazy {
      lucide("CircleStop", false,
        "M2 12a10 10 0 1 0 20 0a10 10 0 1 0 -20 0Z",
        "M10 9h4a1 1 0 0 1 1 1v4a1 1 0 0 1 -1 1h-4a1 1 0 0 1 -1 -1v-4a1 1 0 0 1 1 -1Z")
    }

    val CircleUser: ImageVector by lazy {
      lucide("CircleUser", false,
        "M2 12a10 10 0 1 0 20 0a10 10 0 1 0 -20 0Z",
        "M9 10a3 3 0 1 0 6 0a3 3 0 1 0 -6 0Z",
        "M7 20.662V19a2 2 0 0 1 2-2h6a2 2 0 0 1 2 2v1.662")
    }

    val CircleX: ImageVector by lazy {
      lucide("CircleX", false,
        "M2 12a10 10 0 1 0 20 0a10 10 0 1 0 -20 0Z",
        "m15 9-6 6",
        "m9 9 6 6")
    }

    val ClipboardPaste: ImageVector by lazy {
      lucide("ClipboardPaste", false,
        "M15 2H9a1 1 0 0 0-1 1v2c0 .6.4 1 1 1h6c.6 0 1-.4 1-1V3c0-.6-.4-1-1-1Z",
        "M8 4H6a2 2 0 0 0-2 2v14a2 2 0 0 0 2 2h12a2 2 0 0 0 2-2M16 4h2a2 2 0 0 1 2 2v2M11 14h10",
        "m17 10 4 4-4 4")
    }

    val Clock: ImageVector by lazy {
      lucide("Clock", false,
        "M2 12a10 10 0 1 0 20 0a10 10 0 1 0 -20 0Z",
        "M12 6 L12 12 L16 14")
    }

    val Cloud: ImageVector by lazy {
      lucide("Cloud", false,
        "M17.5 19H9a7 7 0 1 1 6.71-9h1.79a4.5 4.5 0 1 1 0 9Z")
    }

    val CloudDownload: ImageVector by lazy {
      lucide("CloudDownload", false,
        "M12 13v8l-4-4",
        "m12 21 4-4",
        "M4.393 15.269A7 7 0 1 1 15.71 8h1.79a4.5 4.5 0 0 1 2.436 8.284")
    }

    val CloudOff: ImageVector by lazy {
      lucide("CloudOff", false,
        "m2 2 20 20",
        "M5.782 5.782A7 7 0 0 0 9 19h8.5a4.5 4.5 0 0 0 1.307-.193",
        "M21.532 16.5A4.5 4.5 0 0 0 17.5 10h-1.79A7.008 7.008 0 0 0 10 5.07")
    }

    val CloudUpload: ImageVector by lazy {
      lucide("CloudUpload", false,
        "M12 13v8",
        "M4 14.899A7 7 0 1 1 15.71 8h1.79a4.5 4.5 0 0 1 2.5 8.242",
        "m8 17 4-4 4 4")
    }

    val CodeXml: ImageVector by lazy {
      lucide("CodeXml", false,
        "m18 16 4-4-4-4",
        "m6 8-4 4 4 4",
        "m14.5 4-5 16")
    }

    val Coins: ImageVector by lazy {
      lucide("Coins", false,
        "M2 8a6 6 0 1 0 12 0a6 6 0 1 0 -12 0Z",
        "M18.09 10.37A6 6 0 1 1 10.34 18",
        "M7 6h1v4",
        "m16.71 13.88.7.71-2.82 2.82")
    }

    val Contrast: ImageVector by lazy {
      lucide("Contrast", false,
        "M2 12a10 10 0 1 0 20 0a10 10 0 1 0 -20 0Z",
        "M12 18a6 6 0 0 0 0-12v12z")
    }

    val Cookie: ImageVector by lazy {
      lucide("Cookie", false,
        "M12 2a10 10 0 1 0 10 10 4 4 0 0 1-5-5 4 4 0 0 1-5-5",
        "M8.5 8.5v.01",
        "M16 15.5v.01",
        "M12 12v.01",
        "M11 17v.01",
        "M7 14v.01")
    }

    val Copy: ImageVector by lazy {
      lucide("Copy", false,
        "M10 8h10a2 2 0 0 1 2 2v10a2 2 0 0 1 -2 2h-10a2 2 0 0 1 -2 -2v-10a2 2 0 0 1 2 -2Z",
        "M4 16c-1.1 0-2-.9-2-2V4c0-1.1.9-2 2-2h10c1.1 0 2 .9 2 2")
    }

    val CopyPlus: ImageVector by lazy {
      lucide("CopyPlus", false,
        "M15 12L15 18",
        "M12 15L18 15",
        "M10 8h10a2 2 0 0 1 2 2v10a2 2 0 0 1 -2 2h-10a2 2 0 0 1 -2 -2v-10a2 2 0 0 1 2 -2Z",
        "M4 16c-1.1 0-2-.9-2-2V4c0-1.1.9-2 2-2h10c1.1 0 2 .9 2 2")
    }

    val CornerDownLeft: ImageVector by lazy {
      lucide("CornerDownLeft", true,
        "M9 10 L4 15 L9 20",
        "M20 4v7a4 4 0 0 1-4 4H4")
    }

    val Cpu: ImageVector by lazy {
      lucide("Cpu", false,
        "M6 4h12a2 2 0 0 1 2 2v12a2 2 0 0 1 -2 2h-12a2 2 0 0 1 -2 -2v-12a2 2 0 0 1 2 -2Z",
        "M10 9h4a1 1 0 0 1 1 1v4a1 1 0 0 1 -1 1h-4a1 1 0 0 1 -1 -1v-4a1 1 0 0 1 1 -1Z",
        "M15 2v2",
        "M15 20v2",
        "M2 15h2",
        "M2 9h2",
        "M20 15h2",
        "M20 9h2",
        "M9 2v2",
        "M9 20v2")
    }

    val CreditCard: ImageVector by lazy {
      lucide("CreditCard", false,
        "M4 5h16a2 2 0 0 1 2 2v10a2 2 0 0 1 -2 2h-16a2 2 0 0 1 -2 -2v-10a2 2 0 0 1 2 -2Z",
        "M2 10L22 10")
    }

    val Database: ImageVector by lazy {
      lucide("Database", false,
        "M3 5a9 3 0 1 0 18 0a9 3 0 1 0 -18 0Z",
        "M3 5V19A9 3 0 0 0 21 19V5",
        "M3 12A9 3 0 0 0 21 12")
    }

    val Delete: ImageVector by lazy {
      lucide("Delete", false,
        "M10 5a2 2 0 0 0-1.344.519l-6.328 5.74a1 1 0 0 0 0 1.481l6.328 5.741A2 2 0 0 0 10 19h10a2 2 0 0 0 2-2V7a2 2 0 0 0-2-2z",
        "m12 9 6 6",
        "m18 9-6 6")
    }

    val Diff: ImageVector by lazy {
      lucide("Diff", false,
        "M12 3v14",
        "M5 10h14",
        "M5 21h14")
    }

    val Download: ImageVector by lazy {
      lucide("Download", false,
        "M21 15v4a2 2 0 0 1-2 2H5a2 2 0 0 1-2-2v-4",
        "M7 10 L12 15 L17 10",
        "M12 15L12 3")
    }

    val Drama: ImageVector by lazy {
      lucide("Drama", false,
        "M10 11h.01",
        "M14 6h.01",
        "M18 6h.01",
        "M6.5 13.1h.01",
        "M22 5c0 9-4 12-6 12s-6-3-6-12c0-2 2-3 6-3s6 1 6 3",
        "M17.4 9.9c-.8.8-2 .8-2.8 0",
        "M10.1 7.1C9 7.2 7.7 7.7 6 8.6c-3.5 2-4.7 3.9-3.7 5.6 4.5 7.8 9.5 8.4 11.2 7.4.9-.5 1.9-2.1 1.9-4.7",
        "M9.1 16.5c.3-1.1 1.4-1.7 2.4-1.4")
    }

    val Ear: ImageVector by lazy {
      lucide("Ear", false,
        "M6 8.5a6.5 6.5 0 1 1 13 0c0 6-6 6-6 10a3.5 3.5 0 1 1-7 0",
        "M15 8.5a2.5 2.5 0 0 0-5 0v1a2 2 0 1 1 0 4")
    }

    val Ellipsis: ImageVector by lazy {
      lucide("Ellipsis", false,
        "M11 12a1 1 0 1 0 2 0a1 1 0 1 0 -2 0Z",
        "M18 12a1 1 0 1 0 2 0a1 1 0 1 0 -2 0Z",
        "M4 12a1 1 0 1 0 2 0a1 1 0 1 0 -2 0Z")
    }

    val EllipsisVertical: ImageVector by lazy {
      lucide("EllipsisVertical", false,
        "M11 12a1 1 0 1 0 2 0a1 1 0 1 0 -2 0Z",
        "M11 5a1 1 0 1 0 2 0a1 1 0 1 0 -2 0Z",
        "M11 19a1 1 0 1 0 2 0a1 1 0 1 0 -2 0Z")
    }

    val ExternalLink: ImageVector by lazy {
      lucide("ExternalLink", true,
        "M15 3h6v6",
        "M10 14 21 3",
        "M18 13v6a2 2 0 0 1-2 2H5a2 2 0 0 1-2-2V8a2 2 0 0 1 2-2h6")
    }

    val Eye: ImageVector by lazy {
      lucide("Eye", false,
        "M2.062 12.348a1 1 0 0 1 0-.696 10.75 10.75 0 0 1 19.876 0 1 1 0 0 1 0 .696 10.75 10.75 0 0 1-19.876 0",
        "M9 12a3 3 0 1 0 6 0a3 3 0 1 0 -6 0Z")
    }

    val EyeOff: ImageVector by lazy {
      lucide("EyeOff", false,
        "M10.733 5.076a10.744 10.744 0 0 1 11.205 6.575 1 1 0 0 1 0 .696 10.747 10.747 0 0 1-1.444 2.49",
        "M14.084 14.158a3 3 0 0 1-4.242-4.242",
        "M17.479 17.499a10.75 10.75 0 0 1-15.417-5.151 1 1 0 0 1 0-.696 10.75 10.75 0 0 1 4.446-5.143",
        "m2 2 20 20")
    }

    val FastForward: ImageVector by lazy {
      lucide("FastForward", true,
        "M13 19 L22 12 L13 5 L13 19Z",
        "M2 19 L11 12 L2 5 L2 19Z")
    }

    val File: ImageVector by lazy {
      lucide("File", false,
        "M15 2H6a2 2 0 0 0-2 2v16a2 2 0 0 0 2 2h12a2 2 0 0 0 2-2V7Z",
        "M14 2v4a2 2 0 0 0 2 2h4")
    }

    val FileDown: ImageVector by lazy {
      lucide("FileDown", false,
        "M15 2H6a2 2 0 0 0-2 2v16a2 2 0 0 0 2 2h12a2 2 0 0 0 2-2V7Z",
        "M14 2v4a2 2 0 0 0 2 2h4",
        "M12 18v-6",
        "m9 15 3 3 3-3")
    }

    val FilePlus: ImageVector by lazy {
      lucide("FilePlus", false,
        "M15 2H6a2 2 0 0 0-2 2v16a2 2 0 0 0 2 2h12a2 2 0 0 0 2-2V7Z",
        "M14 2v4a2 2 0 0 0 2 2h4",
        "M9 15h6",
        "M12 18v-6")
    }

    val FileText: ImageVector by lazy {
      lucide("FileText", false,
        "M15 2H6a2 2 0 0 0-2 2v16a2 2 0 0 0 2 2h12a2 2 0 0 0 2-2V7Z",
        "M14 2v4a2 2 0 0 0 2 2h4",
        "M10 9H8",
        "M16 13H8",
        "M16 17H8")
    }

    val FileUp: ImageVector by lazy {
      lucide("FileUp", false,
        "M15 2H6a2 2 0 0 0-2 2v16a2 2 0 0 0 2 2h12a2 2 0 0 0 2-2V7Z",
        "M14 2v4a2 2 0 0 0 2 2h4",
        "M12 12v6",
        "m15 15-3-3-3 3")
    }

    val Film: ImageVector by lazy {
      lucide("Film", false,
        "M5 3h14a2 2 0 0 1 2 2v14a2 2 0 0 1 -2 2h-14a2 2 0 0 1 -2 -2v-14a2 2 0 0 1 2 -2Z",
        "M7 3v18",
        "M3 7.5h4",
        "M3 12h18",
        "M3 16.5h4",
        "M17 3v18",
        "M17 7.5h4",
        "M17 16.5h4")
    }

    val Filter: ImageVector by lazy {
      lucide("Filter", false,
        "M22 3 L2 3 L10 12.46 L10 19 L14 21 L14 12.46 L22 3Z")
    }

    val Fingerprint: ImageVector by lazy {
      lucide("Fingerprint", false,
        "M12 10a2 2 0 0 0-2 2c0 1.02-.1 2.51-.26 4",
        "M14 13.12c0 2.38 0 6.38-1 8.88",
        "M17.29 21.02c.12-.6.43-2.3.5-3.02",
        "M2 12a10 10 0 0 1 18-6",
        "M2 16h.01",
        "M21.8 16c.2-2 .131-5.354 0-6",
        "M5 19.5C5.5 18 6 15 6 12a6 6 0 0 1 .34-2",
        "M8.65 22c.21-.66.45-1.32.57-2",
        "M9 6.8a6 6 0 0 1 9 5.2v2")
    }

    val Flag: ImageVector by lazy {
      lucide("Flag", false,
        "M4 15s1-1 4-1 5 2 8 2 4-1 4-1V3s-1 1-4 1-5-2-8-2-4 1-4 1z",
        "M4 22L4 15")
    }

    val FlaskConical: ImageVector by lazy {
      lucide("FlaskConical", false,
        "M14 2v6a2 2 0 0 0 .245.96l5.51 10.08A2 2 0 0 1 18 22H6a2 2 0 0 1-1.755-2.96l5.51-10.08A2 2 0 0 0 10 8V2",
        "M6.453 15h11.094",
        "M8.5 2h7")
    }

    val Folder: ImageVector by lazy {
      lucide("Folder", false,
        "M20 20a2 2 0 0 0 2-2V8a2 2 0 0 0-2-2h-7.9a2 2 0 0 1-1.69-.9L9.6 3.9A2 2 0 0 0 7.93 3H4a2 2 0 0 0-2 2v13a2 2 0 0 0 2 2Z")
    }

    val FolderArchive: ImageVector by lazy {
      lucide("FolderArchive", false,
        "M13 19a2 2 0 1 0 4 0a2 2 0 1 0 -4 0Z",
        "M20.9 19.8A2 2 0 0 0 22 18V8a2 2 0 0 0-2-2h-7.9a2 2 0 0 1-1.69-.9L9.6 3.9A2 2 0 0 0 7.93 3H4a2 2 0 0 0-2 2v13a2 2 0 0 0 2 2h5.1",
        "M15 11v-1",
        "M15 17v-2")
    }

    val FolderHeart: ImageVector by lazy {
      lucide("FolderHeart", false,
        "M11 20H4a2 2 0 0 1-2-2V5a2 2 0 0 1 2-2h3.9a2 2 0 0 1 1.69.9l.81 1.2a2 2 0 0 0 1.67.9H20a2 2 0 0 1 2 2v1.5",
        "M13.9 17.45c-1.2-1.2-1.14-2.8-.2-3.73a2.43 2.43 0 0 1 3.44 0l.36.34.34-.34a2.43 2.43 0 0 1 3.45-.01c.95.95 1 2.53-.2 3.74L17.5 21Z")
    }

    val FolderInput: ImageVector by lazy {
      lucide("FolderInput", true,
        "M2 9V5a2 2 0 0 1 2-2h3.9a2 2 0 0 1 1.69.9l.81 1.2a2 2 0 0 0 1.67.9H20a2 2 0 0 1 2 2v10a2 2 0 0 1-2 2H4a2 2 0 0 1-2-2v-1",
        "M2 13h10",
        "m9 16 3-3-3-3")
    }

    val FolderOpen: ImageVector by lazy {
      lucide("FolderOpen", false,
        "m6 14 1.5-2.9A2 2 0 0 1 9.24 10H20a2 2 0 0 1 1.94 2.5l-1.54 6a2 2 0 0 1-1.95 1.5H4a2 2 0 0 1-2-2V5a2 2 0 0 1 2-2h3.9a2 2 0 0 1 1.69.9l.81 1.2a2 2 0 0 0 1.67.9H18a2 2 0 0 1 2 2v2")
    }

    val FolderPlus: ImageVector by lazy {
      lucide("FolderPlus", false,
        "M12 10v6",
        "M9 13h6",
        "M20 20a2 2 0 0 0 2-2V8a2 2 0 0 0-2-2h-7.9a2 2 0 0 1-1.69-.9L9.6 3.9A2 2 0 0 0 7.93 3H4a2 2 0 0 0-2 2v13a2 2 0 0 0 2 2Z")
    }

    val FolderSymlink: ImageVector by lazy {
      lucide("FolderSymlink", false,
        "M2 9V5a2 2 0 0 1 2-2h3.9a2 2 0 0 1 1.69.9l.81 1.2a2 2 0 0 0 1.67.9H20a2 2 0 0 1 2 2v10a2 2 0 0 1-2 2H4a2 2 0 0 1-2-2v-3a2 2 0 0 1 2-2h7",
        "m8 16 3-3-3-3")
    }

    val FolderTree: ImageVector by lazy {
      lucide("FolderTree", false,
        "M20 10a1 1 0 0 0 1-1V6a1 1 0 0 0-1-1h-2.5a1 1 0 0 1-.8-.4l-.9-1.2A1 1 0 0 0 15 3h-2a1 1 0 0 0-1 1v5a1 1 0 0 0 1 1Z",
        "M20 21a1 1 0 0 0 1-1v-3a1 1 0 0 0-1-1h-2.9a1 1 0 0 1-.88-.55l-.42-.85a1 1 0 0 0-.92-.6H13a1 1 0 0 0-1 1v5a1 1 0 0 0 1 1Z",
        "M3 5a2 2 0 0 0 2 2h3",
        "M3 3v13a2 2 0 0 0 2 2h3")
    }

    val FolderUp: ImageVector by lazy {
      lucide("FolderUp", false,
        "M20 20a2 2 0 0 0 2-2V8a2 2 0 0 0-2-2h-7.9a2 2 0 0 1-1.69-.9L9.6 3.9A2 2 0 0 0 7.93 3H4a2 2 0 0 0-2 2v13a2 2 0 0 0 2 2Z",
        "M12 10v6",
        "m9 13 3-3 3 3")
    }

    val FolderX: ImageVector by lazy {
      lucide("FolderX", false,
        "M20 20a2 2 0 0 0 2-2V8a2 2 0 0 0-2-2h-7.9a2 2 0 0 1-1.69-.9L9.6 3.9A2 2 0 0 0 7.93 3H4a2 2 0 0 0-2 2v13a2 2 0 0 0 2 2Z",
        "m9.5 10.5 5 5",
        "m14.5 10.5-5 5")
    }

    val Folders: ImageVector by lazy {
      lucide("Folders", false,
        "M20 17a2 2 0 0 0 2-2V9a2 2 0 0 0-2-2h-3.9a2 2 0 0 1-1.69-.9l-.81-1.2a2 2 0 0 0-1.67-.9H8a2 2 0 0 0-2 2v9a2 2 0 0 0 2 2Z",
        "M2 8v11a2 2 0 0 0 2 2h14")
    }

    val Gauge: ImageVector by lazy {
      lucide("Gauge", false,
        "m12 14 4-4",
        "M3.34 19a10 10 0 1 1 17.32 0")
    }

    val GitBranch: ImageVector by lazy {
      lucide("GitBranch", false,
        "M6 3L6 15",
        "M15 6a3 3 0 1 0 6 0a3 3 0 1 0 -6 0Z",
        "M3 18a3 3 0 1 0 6 0a3 3 0 1 0 -6 0Z",
        "M18 9a9 9 0 0 1-9 9")
    }

    val GitCompare: ImageVector by lazy {
      lucide("GitCompare", false,
        "M15 18a3 3 0 1 0 6 0a3 3 0 1 0 -6 0Z",
        "M3 6a3 3 0 1 0 6 0a3 3 0 1 0 -6 0Z",
        "M13 6h3a2 2 0 0 1 2 2v7",
        "M11 18H8a2 2 0 0 1-2-2V9")
    }

    val Globe: ImageVector by lazy {
      lucide("Globe", false,
        "M2 12a10 10 0 1 0 20 0a10 10 0 1 0 -20 0Z",
        "M12 2a14.5 14.5 0 0 0 0 20 14.5 14.5 0 0 0 0-20",
        "M2 12h20")
    }

    val GripVertical: ImageVector by lazy {
      lucide("GripVertical", false,
        "M8 12a1 1 0 1 0 2 0a1 1 0 1 0 -2 0Z",
        "M8 5a1 1 0 1 0 2 0a1 1 0 1 0 -2 0Z",
        "M8 19a1 1 0 1 0 2 0a1 1 0 1 0 -2 0Z",
        "M14 12a1 1 0 1 0 2 0a1 1 0 1 0 -2 0Z",
        "M14 5a1 1 0 1 0 2 0a1 1 0 1 0 -2 0Z",
        "M14 19a1 1 0 1 0 2 0a1 1 0 1 0 -2 0Z")
    }

    val Hammer: ImageVector by lazy {
      lucide("Hammer", false,
        "m15 12-8.373 8.373a1 1 0 1 1-3-3L12 9",
        "m18 15 4-4",
        "m21.5 11.5-1.914-1.914A2 2 0 0 1 19 8.172V7l-2.26-2.26a6 6 0 0 0-4.202-1.756L9 2.96l.92.82A6.18 6.18 0 0 1 12 8.4V10l2 2h1.172a2 2 0 0 1 1.414.586L18.5 14.5")
    }

    val Hand: ImageVector by lazy {
      lucide("Hand", false,
        "M18 11V6a2 2 0 0 0-2-2a2 2 0 0 0-2 2",
        "M14 10V4a2 2 0 0 0-2-2a2 2 0 0 0-2 2v2",
        "M10 10.5V6a2 2 0 0 0-2-2a2 2 0 0 0-2 2v8",
        "M18 8a2 2 0 1 1 4 0v6a8 8 0 0 1-8 8h-2c-2.8 0-4.5-.86-5.99-2.34l-3.6-3.6a2 2 0 0 1 2.83-2.82L7 15")
    }

    val HardDrive: ImageVector by lazy {
      lucide("HardDrive", false,
        "M22 12L2 12",
        "M5.45 5.11 2 12v6a2 2 0 0 0 2 2h16a2 2 0 0 0 2-2v-6l-3.45-6.89A2 2 0 0 0 16.76 4H7.24a2 2 0 0 0-1.79 1.11z",
        "M6 16L6.01 16",
        "M10 16L10.01 16")
    }

    val Hash: ImageVector by lazy {
      lucide("Hash", false,
        "M4 9L20 9",
        "M4 15L20 15",
        "M10 3L8 21",
        "M16 3L14 21")
    }

    val Headphones: ImageVector by lazy {
      lucide("Headphones", false,
        "M3 14h3a2 2 0 0 1 2 2v3a2 2 0 0 1-2 2H5a2 2 0 0 1-2-2v-7a9 9 0 0 1 18 0v7a2 2 0 0 1-2 2h-1a2 2 0 0 1-2-2v-3a2 2 0 0 1 2-2h3")
    }

    val Headset: ImageVector by lazy {
      lucide("Headset", false,
        "M3 11h3a2 2 0 0 1 2 2v3a2 2 0 0 1-2 2H5a2 2 0 0 1-2-2v-5Zm0 0a9 9 0 1 1 18 0m0 0v5a2 2 0 0 1-2 2h-1a2 2 0 0 1-2-2v-3a2 2 0 0 1 2-2h3Z",
        "M21 16v2a4 4 0 0 1-4 4h-5")
    }

    val Heart: ImageVector by lazy {
      lucide("Heart", false,
        "M19 14c1.49-1.46 3-3.21 3-5.5A5.5 5.5 0 0 0 16.5 3c-1.76 0-3 .5-4.5 2-1.5-1.5-2.74-2-4.5-2A5.5 5.5 0 0 0 2 8.5c0 2.3 1.5 4.05 3 5.5l7 7Z")
    }

    val History: ImageVector by lazy {
      lucide("History", false,
        "M3 12a9 9 0 1 0 9-9 9.75 9.75 0 0 0-6.74 2.74L3 8",
        "M3 3v5h5",
        "M12 7v5l4 2")
    }

    val Hourglass: ImageVector by lazy {
      lucide("Hourglass", false,
        "M5 22h14",
        "M5 2h14",
        "M17 22v-4.172a2 2 0 0 0-.586-1.414L12 12l-4.414 4.414A2 2 0 0 0 7 17.828V22",
        "M7 2v4.172a2 2 0 0 0 .586 1.414L12 12l4.414-4.414A2 2 0 0 0 17 6.172V2")
    }

    val House: ImageVector by lazy {
      lucide("House", false,
        "M15 21v-8a1 1 0 0 0-1-1h-4a1 1 0 0 0-1 1v8",
        "M3 10a2 2 0 0 1 .709-1.528l7-5.999a2 2 0 0 1 2.582 0l7 5.999A2 2 0 0 1 21 10v9a2 2 0 0 1-2 2H5a2 2 0 0 1-2-2z")
    }

    val Image: ImageVector by lazy {
      lucide("Image", false,
        "M5 3h14a2 2 0 0 1 2 2v14a2 2 0 0 1 -2 2h-14a2 2 0 0 1 -2 -2v-14a2 2 0 0 1 2 -2Z",
        "M7 9a2 2 0 1 0 4 0a2 2 0 1 0 -4 0Z",
        "m21 15-3.086-3.086a2 2 0 0 0-2.828 0L6 21")
    }

    val ImageOff: ImageVector by lazy {
      lucide("ImageOff", false,
        "M2 2L22 22",
        "M10.41 10.41a2 2 0 1 1-2.83-2.83",
        "M13.5 13.5L6 21",
        "M18 12L21 15",
        "M3.59 3.59A1.99 1.99 0 0 0 3 5v14a2 2 0 0 0 2 2h14c.55 0 1.052-.22 1.41-.59",
        "M21 15V5a2 2 0 0 0-2-2H9")
    }

    val Images: ImageVector by lazy {
      lucide("Images", false,
        "M18 22H4a2 2 0 0 1-2-2V6",
        "m22 13-1.296-1.296a2.41 2.41 0 0 0-3.408 0L11 18",
        "M10 8a2 2 0 1 0 4 0a2 2 0 1 0 -4 0Z",
        "M8 2h12a2 2 0 0 1 2 2v12a2 2 0 0 1 -2 2h-12a2 2 0 0 1 -2 -2v-12a2 2 0 0 1 2 -2Z")
    }

    val Inbox: ImageVector by lazy {
      lucide("Inbox", false,
        "M22 12 L16 12 L14 15 L10 15 L8 12 L2 12",
        "M5.45 5.11 2 12v6a2 2 0 0 0 2 2h16a2 2 0 0 0 2-2v-6l-3.45-6.89A2 2 0 0 0 16.76 4H7.24a2 2 0 0 0-1.79 1.11z")
    }

    val Infinity: ImageVector by lazy {
      lucide("Infinity", false,
        "M12 12c-2-2.67-4-4-6-4a4 4 0 1 0 0 8c2 0 4-1.33 6-4Zm0 0c2 2.67 4 4 6 4a4 4 0 0 0 0-8c-2 0-4 1.33-6 4Z")
    }

    val Info: ImageVector by lazy {
      lucide("Info", false,
        "M2 12a10 10 0 1 0 20 0a10 10 0 1 0 -20 0Z",
        "M12 16v-4",
        "M12 8h.01")
    }

    val KeyRound: ImageVector by lazy {
      lucide("KeyRound", false,
        "M2.586 17.414A2 2 0 0 0 2 18.828V21a1 1 0 0 0 1 1h3a1 1 0 0 0 1-1v-1a1 1 0 0 1 1-1h1a1 1 0 0 0 1-1v-1a1 1 0 0 1 1-1h.172a2 2 0 0 0 1.414-.586l.814-.814a6.5 6.5 0 1 0-4-4z",
        "M16 7.5a0.5 0.5 0 1 0 1 0a0.5 0.5 0 1 0 -1 0Z")
    }

    val Keyboard: ImageVector by lazy {
      lucide("Keyboard", false,
        "M10 8h.01",
        "M12 12h.01",
        "M14 8h.01",
        "M16 12h.01",
        "M18 8h.01",
        "M6 8h.01",
        "M7 16h10",
        "M8 12h.01",
        "M4 4h16a2 2 0 0 1 2 2v12a2 2 0 0 1 -2 2h-16a2 2 0 0 1 -2 -2v-12a2 2 0 0 1 2 -2Z")
    }

    val Languages: ImageVector by lazy {
      lucide("Languages", false,
        "m5 8 6 6",
        "m4 14 6-6 2-3",
        "M2 5h12",
        "M7 2h1",
        "m22 22-5-10-5 10",
        "M14 18h6")
    }

    val Laptop: ImageVector by lazy {
      lucide("Laptop", false,
        "M20 16V7a2 2 0 0 0-2-2H6a2 2 0 0 0-2 2v9m16 0H4m16 0 1.28 2.55a1 1 0 0 1-.9 1.45H3.62a1 1 0 0 1-.9-1.45L4 16")
    }

    val Layers: ImageVector by lazy {
      lucide("Layers", false,
        "M12.83 2.18a2 2 0 0 0-1.66 0L2.6 6.08a1 1 0 0 0 0 1.83l8.58 3.91a2 2 0 0 0 1.66 0l8.58-3.9a1 1 0 0 0 0-1.83z",
        "M2 12a1 1 0 0 0 .58.91l8.6 3.91a2 2 0 0 0 1.65 0l8.58-3.9A1 1 0 0 0 22 12",
        "M2 17a1 1 0 0 0 .58.91l8.6 3.91a2 2 0 0 0 1.65 0l8.58-3.9A1 1 0 0 0 22 17")
    }

    val LayoutDashboard: ImageVector by lazy {
      lucide("LayoutDashboard", false,
        "M4 3h5a1 1 0 0 1 1 1v7a1 1 0 0 1 -1 1h-5a1 1 0 0 1 -1 -1v-7a1 1 0 0 1 1 -1Z",
        "M15 3h5a1 1 0 0 1 1 1v3a1 1 0 0 1 -1 1h-5a1 1 0 0 1 -1 -1v-3a1 1 0 0 1 1 -1Z",
        "M15 12h5a1 1 0 0 1 1 1v7a1 1 0 0 1 -1 1h-5a1 1 0 0 1 -1 -1v-7a1 1 0 0 1 1 -1Z",
        "M4 16h5a1 1 0 0 1 1 1v3a1 1 0 0 1 -1 1h-5a1 1 0 0 1 -1 -1v-3a1 1 0 0 1 1 -1Z")
    }

    val LayoutGrid: ImageVector by lazy {
      lucide("LayoutGrid", false,
        "M4 3h5a1 1 0 0 1 1 1v5a1 1 0 0 1 -1 1h-5a1 1 0 0 1 -1 -1v-5a1 1 0 0 1 1 -1Z",
        "M15 3h5a1 1 0 0 1 1 1v5a1 1 0 0 1 -1 1h-5a1 1 0 0 1 -1 -1v-5a1 1 0 0 1 1 -1Z",
        "M15 14h5a1 1 0 0 1 1 1v5a1 1 0 0 1 -1 1h-5a1 1 0 0 1 -1 -1v-5a1 1 0 0 1 1 -1Z",
        "M4 14h5a1 1 0 0 1 1 1v5a1 1 0 0 1 -1 1h-5a1 1 0 0 1 -1 -1v-5a1 1 0 0 1 1 -1Z")
    }

    val Leaf: ImageVector by lazy {
      lucide("Leaf", false,
        "M11 20A7 7 0 0 1 9.8 6.1C15.5 5 17 4.48 19 2c1 2 2 4.18 2 8 0 5.5-4.78 10-10 10Z",
        "M2 21c0-3 1.85-5.36 5.08-6C9.5 14.52 12 13 13 12")
    }

    val Lightbulb: ImageVector by lazy {
      lucide("Lightbulb", false,
        "M15 14c.2-1 .7-1.7 1.5-2.5 1-.9 1.5-2.2 1.5-3.5A6 6 0 0 0 6 8c0 1 .2 2.2 1.5 3.5.7.7 1.3 1.5 1.5 2.5",
        "M9 18h6",
        "M10 22h4")
    }

    val Link: ImageVector by lazy {
      lucide("Link", false,
        "M10 13a5 5 0 0 0 7.54.54l3-3a5 5 0 0 0-7.07-7.07l-1.72 1.71",
        "M14 11a5 5 0 0 0-7.54-.54l-3 3a5 5 0 0 0 7.07 7.07l1.71-1.71")
    }

    val Link2Off: ImageVector by lazy {
      lucide("Link2Off", false,
        "M9 17H7A5 5 0 0 1 7 7",
        "M15 7h2a5 5 0 0 1 4 8",
        "M8 12L12 12",
        "M2 2L22 22")
    }

    val List: ImageVector by lazy {
      lucide("List", true,
        "M3 12h.01",
        "M3 18h.01",
        "M3 6h.01",
        "M8 12h13",
        "M8 18h13",
        "M8 6h13")
    }

    val ListChecks: ImageVector by lazy {
      lucide("ListChecks", true,
        "m3 17 2 2 4-4",
        "m3 7 2 2 4-4",
        "M13 6h8",
        "M13 12h8",
        "M13 18h8")
    }

    val ListOrdered: ImageVector by lazy {
      lucide("ListOrdered", false,
        "M10 12h11",
        "M10 18h11",
        "M10 6h11",
        "M4 10h2",
        "M4 6h1v4",
        "M6 18H4c0-1 2-2 2-3s-1-1.5-2-1")
    }

    val ListVideo: ImageVector by lazy {
      lucide("ListVideo", false,
        "M12 12H3",
        "M16 6H3",
        "M12 18H3",
        "m16 12 5 3-5 3v-6Z")
    }

    val ListX: ImageVector by lazy {
      lucide("ListX", false,
        "M11 12H3",
        "M16 6H3",
        "M16 18H3",
        "m19 10-4 4",
        "m15 10 4 4")
    }

    val Lock: ImageVector by lazy {
      lucide("Lock", false,
        "M5 11h14a2 2 0 0 1 2 2v7a2 2 0 0 1 -2 2h-14a2 2 0 0 1 -2 -2v-7a2 2 0 0 1 2 -2Z",
        "M7 11V7a5 5 0 0 1 10 0v4")
    }

    val LockOpen: ImageVector by lazy {
      lucide("LockOpen", false,
        "M5 11h14a2 2 0 0 1 2 2v7a2 2 0 0 1 -2 2h-14a2 2 0 0 1 -2 -2v-7a2 2 0 0 1 2 -2Z",
        "M7 11V7a5 5 0 0 1 9.9-1")
    }

    val LogIn: ImageVector by lazy {
      lucide("LogIn", true,
        "M15 3h4a2 2 0 0 1 2 2v14a2 2 0 0 1-2 2h-4",
        "M10 17 L15 12 L10 7",
        "M15 12L3 12")
    }

    val LogOut: ImageVector by lazy {
      lucide("LogOut", true,
        "M9 21H5a2 2 0 0 1-2-2V5a2 2 0 0 1 2-2h4",
        "M16 17 L21 12 L16 7",
        "M21 12L9 12")
    }

    val Mail: ImageVector by lazy {
      lucide("Mail", false,
        "M4 4h16a2 2 0 0 1 2 2v12a2 2 0 0 1 -2 2h-16a2 2 0 0 1 -2 -2v-12a2 2 0 0 1 2 -2Z",
        "m22 7-8.97 5.7a1.94 1.94 0 0 1-2.06 0L2 7")
    }

    val Map: ImageVector by lazy {
      lucide("Map", false,
        "M14.106 5.553a2 2 0 0 0 1.788 0l3.659-1.83A1 1 0 0 1 21 4.619v12.764a1 1 0 0 1-.553.894l-4.553 2.277a2 2 0 0 1-1.788 0l-4.212-2.106a2 2 0 0 0-1.788 0l-3.659 1.83A1 1 0 0 1 3 19.381V6.618a1 1 0 0 1 .553-.894l4.553-2.277a2 2 0 0 1 1.788 0z",
        "M15 5.764v15",
        "M9 3.236v15")
    }

    val Maximize: ImageVector by lazy {
      lucide("Maximize", false,
        "M8 3H5a2 2 0 0 0-2 2v3",
        "M21 8V5a2 2 0 0 0-2-2h-3",
        "M3 16v3a2 2 0 0 0 2 2h3",
        "M16 21h3a2 2 0 0 0 2-2v-3")
    }

    val Maximize2: ImageVector by lazy {
      lucide("Maximize2", false,
        "M15 3 L21 3 L21 9",
        "M9 21 L3 21 L3 15",
        "M21 3L14 10",
        "M3 21L10 14")
    }

    val Menu: ImageVector by lazy {
      lucide("Menu", false,
        "M4 12L20 12",
        "M4 6L20 6",
        "M4 18L20 18")
    }

    val Merge: ImageVector by lazy {
      lucide("Merge", false,
        "m8 6 4-4 4 4",
        "M12 2v10.3a4 4 0 0 1-1.172 2.872L4 22",
        "m20 22-5-5")
    }

    val MessageCircle: ImageVector by lazy {
      lucide("MessageCircle", false,
        "M7.9 20A9 9 0 1 0 4 16.1L2 22Z")
    }

    val MessageSquare: ImageVector by lazy {
      lucide("MessageSquare", false,
        "M21 15a2 2 0 0 1-2 2H7l-4 4V5a2 2 0 0 1 2-2h14a2 2 0 0 1 2 2z")
    }

    val MessageSquarePlus: ImageVector by lazy {
      lucide("MessageSquarePlus", false,
        "M21 15a2 2 0 0 1-2 2H7l-4 4V5a2 2 0 0 1 2-2h14a2 2 0 0 1 2 2z",
        "M12 7v6",
        "M9 10h6")
    }

    val MessagesSquare: ImageVector by lazy {
      lucide("MessagesSquare", false,
        "M14 9a2 2 0 0 1-2 2H6l-4 4V4a2 2 0 0 1 2-2h8a2 2 0 0 1 2 2z",
        "M18 9h2a2 2 0 0 1 2 2v11l-4-4h-6a2 2 0 0 1-2-2v-1")
    }

    val Mic: ImageVector by lazy {
      lucide("Mic", false,
        "M12 2a3 3 0 0 0-3 3v7a3 3 0 0 0 6 0V5a3 3 0 0 0-3-3Z",
        "M19 10v2a7 7 0 0 1-14 0v-2",
        "M12 19L12 22")
    }

    val MicOff: ImageVector by lazy {
      lucide("MicOff", false,
        "M2 2L22 22",
        "M18.89 13.23A7.12 7.12 0 0 0 19 12v-2",
        "M5 10v2a7 7 0 0 0 12 5",
        "M15 9.34V5a3 3 0 0 0-5.68-1.33",
        "M9 9v3a3 3 0 0 0 5.12 2.12",
        "M12 19L12 22")
    }

    val MicVocal: ImageVector by lazy {
      lucide("MicVocal", false,
        "m11 7.601-5.994 8.19a1 1 0 0 0 .1 1.298l.817.818a1 1 0 0 0 1.314.087L15.09 12",
        "M16.5 21.174C15.5 20.5 14.372 20 13 20c-2.058 0-3.928 2.356-6 2-2.072-.356-2.775-3.369-1.5-4.5",
        "M11 7a5 5 0 1 0 10 0a5 5 0 1 0 -10 0Z")
    }

    val Minimize: ImageVector by lazy {
      lucide("Minimize", false,
        "M8 3v3a2 2 0 0 1-2 2H3",
        "M21 8h-3a2 2 0 0 1-2-2V3",
        "M3 16h3a2 2 0 0 1 2 2v3",
        "M16 21v-3a2 2 0 0 1 2-2h3")
    }

    val Minimize2: ImageVector by lazy {
      lucide("Minimize2", false,
        "M4 14 L10 14 L10 20",
        "M20 10 L14 10 L14 4",
        "M14 10L21 3",
        "M3 21L10 14")
    }

    val Minus: ImageVector by lazy {
      lucide("Minus", false,
        "M5 12h14")
    }

    val Monitor: ImageVector by lazy {
      lucide("Monitor", false,
        "M4 3h16a2 2 0 0 1 2 2v10a2 2 0 0 1 -2 2h-16a2 2 0 0 1 -2 -2v-10a2 2 0 0 1 2 -2Z",
        "M8 21L16 21",
        "M12 17L12 21")
    }

    val MonitorPlay: ImageVector by lazy {
      lucide("MonitorPlay", false,
        "M10 7.75a.75.75 0 0 1 1.142-.638l3.664 2.249a.75.75 0 0 1 0 1.278l-3.664 2.25a.75.75 0 0 1-1.142-.64z",
        "M12 17v4",
        "M8 21h8",
        "M4 3h16a2 2 0 0 1 2 2v10a2 2 0 0 1 -2 2h-16a2 2 0 0 1 -2 -2v-10a2 2 0 0 1 2 -2Z")
    }

    val MonitorSmartphone: ImageVector by lazy {
      lucide("MonitorSmartphone", false,
        "M18 8V6a2 2 0 0 0-2-2H4a2 2 0 0 0-2 2v7a2 2 0 0 0 2 2h8",
        "M10 19v-3.96 3.15",
        "M7 19h5",
        "M18 12h2a2 2 0 0 1 2 2v6a2 2 0 0 1 -2 2h-2a2 2 0 0 1 -2 -2v-6a2 2 0 0 1 2 -2Z")
    }

    val Moon: ImageVector by lazy {
      lucide("Moon", false,
        "M12 3a6 6 0 0 0 9 9 9 9 0 1 1-9-9Z")
    }

    val Mountain: ImageVector by lazy {
      lucide("Mountain", false,
        "m8 3 4 8 5-5 5 15H2L8 3z")
    }

    val Music: ImageVector by lazy {
      lucide("Music", false,
        "M9 18V5l12-2v13",
        "M3 18a3 3 0 1 0 6 0a3 3 0 1 0 -6 0Z",
        "M15 16a3 3 0 1 0 6 0a3 3 0 1 0 -6 0Z")
    }

    val Network: ImageVector by lazy {
      lucide("Network", false,
        "M17 16h4a1 1 0 0 1 1 1v4a1 1 0 0 1 -1 1h-4a1 1 0 0 1 -1 -1v-4a1 1 0 0 1 1 -1Z",
        "M3 16h4a1 1 0 0 1 1 1v4a1 1 0 0 1 -1 1h-4a1 1 0 0 1 -1 -1v-4a1 1 0 0 1 1 -1Z",
        "M10 2h4a1 1 0 0 1 1 1v4a1 1 0 0 1 -1 1h-4a1 1 0 0 1 -1 -1v-4a1 1 0 0 1 1 -1Z",
        "M5 16v-3a1 1 0 0 1 1-1h12a1 1 0 0 1 1 1v3",
        "M12 12V8")
    }

    val Newspaper: ImageVector by lazy {
      lucide("Newspaper", false,
        "M4 22h16a2 2 0 0 0 2-2V4a2 2 0 0 0-2-2H8a2 2 0 0 0-2 2v16a2 2 0 0 1-2 2Zm0 0a2 2 0 0 1-2-2v-9c0-1.1.9-2 2-2h2",
        "M18 14h-8",
        "M15 18h-5",
        "M10 6h8v4h-8V6Z")
    }

    val OctagonAlert: ImageVector by lazy {
      lucide("OctagonAlert", false,
        "M12 16h.01",
        "M12 8v4",
        "M15.312 2a2 2 0 0 1 1.414.586l4.688 4.688A2 2 0 0 1 22 8.688v6.624a2 2 0 0 1-.586 1.414l-4.688 4.688a2 2 0 0 1-1.414.586H8.688a2 2 0 0 1-1.414-.586l-4.688-4.688A2 2 0 0 1 2 15.312V8.688a2 2 0 0 1 .586-1.414l4.688-4.688A2 2 0 0 1 8.688 2z")
    }

    val Package: ImageVector by lazy {
      lucide("Package", false,
        "M11 21.73a2 2 0 0 0 2 0l7-4A2 2 0 0 0 21 16V8a2 2 0 0 0-1-1.73l-7-4a2 2 0 0 0-2 0l-7 4A2 2 0 0 0 3 8v8a2 2 0 0 0 1 1.73z",
        "M12 22V12",
        "m3.3 7 7.703 4.734a2 2 0 0 0 1.994 0L20.7 7",
        "m7.5 4.27 9 5.15")
    }

    val Palette: ImageVector by lazy {
      lucide("Palette", false,
        "M13 6.5a0.5 0.5 0 1 0 1 0a0.5 0.5 0 1 0 -1 0Z",
        "M17 10.5a0.5 0.5 0 1 0 1 0a0.5 0.5 0 1 0 -1 0Z",
        "M8 7.5a0.5 0.5 0 1 0 1 0a0.5 0.5 0 1 0 -1 0Z",
        "M6 12.5a0.5 0.5 0 1 0 1 0a0.5 0.5 0 1 0 -1 0Z",
        "M12 2C6.5 2 2 6.5 2 12s4.5 10 10 10c.926 0 1.648-.746 1.648-1.688 0-.437-.18-.835-.437-1.125-.29-.289-.438-.652-.438-1.125a1.64 1.64 0 0 1 1.668-1.668h1.996c3.051 0 5.555-2.503 5.555-5.554C21.965 6.012 17.461 2 12 2z")
    }

    val PanelTop: ImageVector by lazy {
      lucide("PanelTop", false,
        "M5 3h14a2 2 0 0 1 2 2v14a2 2 0 0 1 -2 2h-14a2 2 0 0 1 -2 -2v-14a2 2 0 0 1 2 -2Z",
        "M3 9h18")
    }

    val Paperclip: ImageVector by lazy {
      lucide("Paperclip", false,
        "M13.234 20.252 21 12.3",
        "m16 6-8.414 8.586a2 2 0 0 0 0 2.828 2 2 0 0 0 2.828 0l8.414-8.586a4 4 0 0 0 0-5.656 4 4 0 0 0-5.656 0l-8.415 8.585a6 6 0 1 0 8.486 8.486")
    }

    val Pause: ImageVector by lazy {
      lucide("Pause", false,
        "M15 4h2a1 1 0 0 1 1 1v14a1 1 0 0 1 -1 1h-2a1 1 0 0 1 -1 -1v-14a1 1 0 0 1 1 -1Z",
        "M7 4h2a1 1 0 0 1 1 1v14a1 1 0 0 1 -1 1h-2a1 1 0 0 1 -1 -1v-14a1 1 0 0 1 1 -1Z")
    }

    val PawPrint: ImageVector by lazy {
      lucide("PawPrint", false,
        "M9 4a2 2 0 1 0 4 0a2 2 0 1 0 -4 0Z",
        "M16 8a2 2 0 1 0 4 0a2 2 0 1 0 -4 0Z",
        "M18 16a2 2 0 1 0 4 0a2 2 0 1 0 -4 0Z",
        "M9 10a5 5 0 0 1 5 5v3.5a3.5 3.5 0 0 1-6.84 1.045Q6.52 17.48 4.46 16.84A3.5 3.5 0 0 1 5.5 10Z")
    }

    val Pencil: ImageVector by lazy {
      lucide("Pencil", false,
        "M21.174 6.812a1 1 0 0 0-3.986-3.987L3.842 16.174a2 2 0 0 0-.5.83l-1.321 4.352a.5.5 0 0 0 .623.622l4.353-1.32a2 2 0 0 0 .83-.497z",
        "m15 5 4 4")
    }

    val PencilLine: ImageVector by lazy {
      lucide("PencilLine", false,
        "M12 20h9",
        "M16.376 3.622a1 1 0 0 1 3.002 3.002L7.368 18.635a2 2 0 0 1-.855.506l-2.872.838a.5.5 0 0 1-.62-.62l.838-2.872a2 2 0 0 1 .506-.854z",
        "m15 5 3 3")
    }

    val PhoneOff: ImageVector by lazy {
      lucide("PhoneOff", false,
        "M10.68 13.31a16 16 0 0 0 3.41 2.6l1.27-1.27a2 2 0 0 1 2.11-.45 12.84 12.84 0 0 0 2.81.7 2 2 0 0 1 1.72 2v3a2 2 0 0 1-2.18 2 19.79 19.79 0 0 1-8.63-3.07 19.42 19.42 0 0 1-3.33-2.67m-2.67-3.34a19.79 19.79 0 0 1-3.07-8.63A2 2 0 0 1 4.11 2h3a2 2 0 0 1 2 1.72 12.84 12.84 0 0 0 .7 2.81 2 2 0 0 1-.45 2.11L8.09 9.91",
        "M22 2L2 22")
    }

    val PictureInPicture2: ImageVector by lazy {
      lucide("PictureInPicture2", false,
        "M21 9V6a2 2 0 0 0-2-2H4a2 2 0 0 0-2 2v10c0 1.1.9 2 2 2h4",
        "M14 13h6a2 2 0 0 1 2 2v3a2 2 0 0 1 -2 2h-6a2 2 0 0 1 -2 -2v-3a2 2 0 0 1 2 -2Z")
    }

    val Pin: ImageVector by lazy {
      lucide("Pin", false,
        "M12 17v5",
        "M9 10.76a2 2 0 0 1-1.11 1.79l-1.78.9A2 2 0 0 0 5 15.24V16a1 1 0 0 0 1 1h12a1 1 0 0 0 1-1v-.76a2 2 0 0 0-1.11-1.79l-1.78-.9A2 2 0 0 1 15 10.76V7a1 1 0 0 1 1-1 2 2 0 0 0 0-4H8a2 2 0 0 0 0 4 1 1 0 0 1 1 1z")
    }

    val Play: ImageVector by lazy {
      lucide("Play", false,
        "M6 3 L20 12 L6 21 L6 3Z")
    }

    val Plus: ImageVector by lazy {
      lucide("Plus", false,
        "M5 12h14",
        "M12 5v14")
    }

    val Pointer: ImageVector by lazy {
      lucide("Pointer", false,
        "M22 14a8 8 0 0 1-8 8",
        "M18 11v-1a2 2 0 0 0-2-2a2 2 0 0 0-2 2",
        "M14 10V9a2 2 0 0 0-2-2a2 2 0 0 0-2 2v1",
        "M10 9.5V4a2 2 0 0 0-2-2a2 2 0 0 0-2 2v10",
        "M18 11a2 2 0 1 1 4 0v3a8 8 0 0 1-8 8h-2c-2.8 0-4.5-.86-5.99-2.34l-3.6-3.6a2 2 0 0 1 2.83-2.82L7 15")
    }

    val Power: ImageVector by lazy {
      lucide("Power", false,
        "M12 2v10",
        "M18.4 6.6a9 9 0 1 1-12.77.04")
    }

    val Puzzle: ImageVector by lazy {
      lucide("Puzzle", false,
        "M15.39 4.39a1 1 0 0 0 1.68-.474 2.5 2.5 0 1 1 3.014 3.015 1 1 0 0 0-.474 1.68l1.683 1.682a2.414 2.414 0 0 1 0 3.414L19.61 15.39a1 1 0 0 1-1.68-.474 2.5 2.5 0 1 0-3.014 3.015 1 1 0 0 1 .474 1.68l-1.683 1.682a2.414 2.414 0 0 1-3.414 0L8.61 19.61a1 1 0 0 0-1.68.474 2.5 2.5 0 1 1-3.014-3.015 1 1 0 0 0 .474-1.68l-1.683-1.682a2.414 2.414 0 0 1 0-3.414L4.39 8.61a1 1 0 0 1 1.68.474 2.5 2.5 0 1 0 3.014-3.015 1 1 0 0 1-.474-1.68l1.683-1.682a2.414 2.414 0 0 1 3.414 0z")
    }

    val RectangleEllipsis: ImageVector by lazy {
      lucide("RectangleEllipsis", false,
        "M4 6h16a2 2 0 0 1 2 2v8a2 2 0 0 1 -2 2h-16a2 2 0 0 1 -2 -2v-8a2 2 0 0 1 2 -2Z",
        "M12 12h.01",
        "M17 12h.01",
        "M7 12h.01")
    }

    val Redo2: ImageVector by lazy {
      lucide("Redo2", true,
        "m15 14 5-5-5-5",
        "M20 9H9.5A5.5 5.5 0 0 0 4 14.5A5.5 5.5 0 0 0 9.5 20H13")
    }

    val RefreshCw: ImageVector by lazy {
      lucide("RefreshCw", false,
        "M3 12a9 9 0 0 1 9-9 9.75 9.75 0 0 1 6.74 2.74L21 8",
        "M21 3v5h-5",
        "M21 12a9 9 0 0 1-9 9 9.75 9.75 0 0 1-6.74-2.74L3 16",
        "M8 16H3v5")
    }

    val Repeat: ImageVector by lazy {
      lucide("Repeat", false,
        "m17 2 4 4-4 4",
        "M3 11v-1a4 4 0 0 1 4-4h14",
        "m7 22-4-4 4-4",
        "M21 13v1a4 4 0 0 1-4 4H3")
    }

    val Replace: ImageVector by lazy {
      lucide("Replace", false,
        "M14 4a2 2 0 0 1 2-2",
        "M16 10a2 2 0 0 1-2-2",
        "M20 2a2 2 0 0 1 2 2",
        "M22 8a2 2 0 0 1-2 2",
        "m3 7 3 3 3-3",
        "M6 10V5a3 3 0 0 1 3-3h1",
        "M4 14h4a2 2 0 0 1 2 2v4a2 2 0 0 1 -2 2h-4a2 2 0 0 1 -2 -2v-4a2 2 0 0 1 2 -2Z")
    }

    val Rewind: ImageVector by lazy {
      lucide("Rewind", true,
        "M11 19 L2 12 L11 5 L11 19Z",
        "M22 19 L13 12 L22 5 L22 19Z")
    }

    val Rocket: ImageVector by lazy {
      lucide("Rocket", false,
        "M4.5 16.5c-1.5 1.26-2 5-2 5s3.74-.5 5-2c.71-.84.7-2.13-.09-2.91a2.18 2.18 0 0 0-2.91-.09z",
        "m12 15-3-3a22 22 0 0 1 2-3.95A12.88 12.88 0 0 1 22 2c0 2.72-.78 7.5-6 11a22.35 22.35 0 0 1-4 2z",
        "M9 12H4s.55-3.03 2-4c1.62-1.08 5 0 5 0",
        "M12 15v5s3.03-.55 4-2c1.08-1.62 0-5 0-5")
    }

    val RotateCcw: ImageVector by lazy {
      lucide("RotateCcw", false,
        "M3 12a9 9 0 1 0 9-9 9.75 9.75 0 0 0-6.74 2.74L3 8",
        "M3 3v5h5")
    }

    val RotateCw: ImageVector by lazy {
      lucide("RotateCw", false,
        "M21 12a9 9 0 1 1-9-9c2.52 0 4.93 1 6.74 2.74L21 8",
        "M21 3v5h-5")
    }

    val Route: ImageVector by lazy {
      lucide("Route", false,
        "M3 19a3 3 0 1 0 6 0a3 3 0 1 0 -6 0Z",
        "M9 19h8.5a3.5 3.5 0 0 0 0-7h-11a3.5 3.5 0 0 1 0-7H15",
        "M15 5a3 3 0 1 0 6 0a3 3 0 1 0 -6 0Z")
    }

    val Save: ImageVector by lazy {
      lucide("Save", false,
        "M15.2 3a2 2 0 0 1 1.4.6l3.8 3.8a2 2 0 0 1 .6 1.4V19a2 2 0 0 1-2 2H5a2 2 0 0 1-2-2V5a2 2 0 0 1 2-2z",
        "M17 21v-7a1 1 0 0 0-1-1H8a1 1 0 0 0-1 1v7",
        "M7 3v4a1 1 0 0 0 1 1h7")
    }

    val Scissors: ImageVector by lazy {
      lucide("Scissors", false,
        "M3 6a3 3 0 1 0 6 0a3 3 0 1 0 -6 0Z",
        "M8.12 8.12 12 12",
        "M20 4 8.12 15.88",
        "M3 18a3 3 0 1 0 6 0a3 3 0 1 0 -6 0Z",
        "M14.8 14.8 20 20")
    }

    val Search: ImageVector by lazy {
      lucide("Search", false,
        "M3 11a8 8 0 1 0 16 0a8 8 0 1 0 -16 0Z",
        "m21 21-4.3-4.3")
    }

    val SearchX: ImageVector by lazy {
      lucide("SearchX", false,
        "m13.5 8.5-5 5",
        "m8.5 8.5 5 5",
        "M3 11a8 8 0 1 0 16 0a8 8 0 1 0 -16 0Z",
        "m21 21-4.3-4.3")
    }

    val Send: ImageVector by lazy {
      lucide("Send", true,
        "M14.536 21.686a.5.5 0 0 0 .937-.024l6.5-19a.496.496 0 0 0-.635-.635l-19 6.5a.5.5 0 0 0-.024.937l7.93 3.18a2 2 0 0 1 1.112 1.11z",
        "m21.854 2.147-10.94 10.939")
    }

    val Server: ImageVector by lazy {
      lucide("Server", false,
        "M4 2h16a2 2 0 0 1 2 2v4a2 2 0 0 1 -2 2h-16a2 2 0 0 1 -2 -2v-4a2 2 0 0 1 2 -2Z",
        "M4 14h16a2 2 0 0 1 2 2v4a2 2 0 0 1 -2 2h-16a2 2 0 0 1 -2 -2v-4a2 2 0 0 1 2 -2Z",
        "M6 6L6.01 6",
        "M6 18L6.01 18")
    }

    val Settings: ImageVector by lazy {
      lucide("Settings", false,
        "M12.22 2h-.44a2 2 0 0 0-2 2v.18a2 2 0 0 1-1 1.73l-.43.25a2 2 0 0 1-2 0l-.15-.08a2 2 0 0 0-2.73.73l-.22.38a2 2 0 0 0 .73 2.73l.15.1a2 2 0 0 1 1 1.72v.51a2 2 0 0 1-1 1.74l-.15.09a2 2 0 0 0-.73 2.73l.22.38a2 2 0 0 0 2.73.73l.15-.08a2 2 0 0 1 2 0l.43.25a2 2 0 0 1 1 1.73V20a2 2 0 0 0 2 2h.44a2 2 0 0 0 2-2v-.18a2 2 0 0 1 1-1.73l.43-.25a2 2 0 0 1 2 0l.15.08a2 2 0 0 0 2.73-.73l.22-.39a2 2 0 0 0-.73-2.73l-.15-.08a2 2 0 0 1-1-1.74v-.5a2 2 0 0 1 1-1.74l.15-.09a2 2 0 0 0 .73-2.73l-.22-.38a2 2 0 0 0-2.73-.73l-.15.08a2 2 0 0 1-2 0l-.43-.25a2 2 0 0 1-1-1.73V4a2 2 0 0 0-2-2z",
        "M9 12a3 3 0 1 0 6 0a3 3 0 1 0 -6 0Z")
    }

    val Shapes: ImageVector by lazy {
      lucide("Shapes", false,
        "M8.3 10a.7.7 0 0 1-.626-1.079L11.4 3a.7.7 0 0 1 1.198-.043L16.3 8.9a.7.7 0 0 1-.572 1.1Z",
        "M4 14h5a1 1 0 0 1 1 1v5a1 1 0 0 1 -1 1h-5a1 1 0 0 1 -1 -1v-5a1 1 0 0 1 1 -1Z",
        "M14 17.5a3.5 3.5 0 1 0 7 0a3.5 3.5 0 1 0 -7 0Z")
    }

    val Share2: ImageVector by lazy {
      lucide("Share2", false,
        "M15 5a3 3 0 1 0 6 0a3 3 0 1 0 -6 0Z",
        "M3 12a3 3 0 1 0 6 0a3 3 0 1 0 -6 0Z",
        "M15 19a3 3 0 1 0 6 0a3 3 0 1 0 -6 0Z",
        "M8.59 13.51L15.42 17.49",
        "M15.41 6.51L8.59 10.49")
    }

    val Shield: ImageVector by lazy {
      lucide("Shield", false,
        "M20 13c0 5-3.5 7.5-7.66 8.95a1 1 0 0 1-.67-.01C7.5 20.5 4 18 4 13V6a1 1 0 0 1 1-1c2 0 4.5-1.2 6.24-2.72a1.17 1.17 0 0 1 1.52 0C14.51 3.81 17 5 19 5a1 1 0 0 1 1 1z")
    }

    val ShieldAlert: ImageVector by lazy {
      lucide("ShieldAlert", false,
        "M20 13c0 5-3.5 7.5-7.66 8.95a1 1 0 0 1-.67-.01C7.5 20.5 4 18 4 13V6a1 1 0 0 1 1-1c2 0 4.5-1.2 6.24-2.72a1.17 1.17 0 0 1 1.52 0C14.51 3.81 17 5 19 5a1 1 0 0 1 1 1z",
        "M12 8v4",
        "M12 16h.01")
    }

    val ShieldCheck: ImageVector by lazy {
      lucide("ShieldCheck", false,
        "M20 13c0 5-3.5 7.5-7.66 8.95a1 1 0 0 1-.67-.01C7.5 20.5 4 18 4 13V6a1 1 0 0 1 1-1c2 0 4.5-1.2 6.24-2.72a1.17 1.17 0 0 1 1.52 0C14.51 3.81 17 5 19 5a1 1 0 0 1 1 1z",
        "m9 12 2 2 4-4")
    }

    val ShieldPlus: ImageVector by lazy {
      lucide("ShieldPlus", false,
        "M20 13c0 5-3.5 7.5-7.66 8.95a1 1 0 0 1-.67-.01C7.5 20.5 4 18 4 13V6a1 1 0 0 1 1-1c2 0 4.5-1.2 6.24-2.72a1.17 1.17 0 0 1 1.52 0C14.51 3.81 17 5 19 5a1 1 0 0 1 1 1z",
        "M9 12h6",
        "M12 9v6")
    }

    val ShieldQuestion: ImageVector by lazy {
      lucide("ShieldQuestion", false,
        "M20 13c0 5-3.5 7.5-7.66 8.95a1 1 0 0 1-.67-.01C7.5 20.5 4 18 4 13V6a1 1 0 0 1 1-1c2 0 4.5-1.2 6.24-2.72a1.17 1.17 0 0 1 1.52 0C14.51 3.81 17 5 19 5a1 1 0 0 1 1 1z",
        "M9.1 9a3 3 0 0 1 5.82 1c0 2-3 3-3 3",
        "M12 17h.01")
    }

    val ShieldX: ImageVector by lazy {
      lucide("ShieldX", false,
        "M20 13c0 5-3.5 7.5-7.66 8.95a1 1 0 0 1-.67-.01C7.5 20.5 4 18 4 13V6a1 1 0 0 1 1-1c2 0 4.5-1.2 6.24-2.72a1.17 1.17 0 0 1 1.52 0C14.51 3.81 17 5 19 5a1 1 0 0 1 1 1z",
        "m14.5 9.5-5 5",
        "m9.5 9.5 5 5")
    }

    val Shuffle: ImageVector by lazy {
      lucide("Shuffle", false,
        "m18 14 4 4-4 4",
        "m18 2 4 4-4 4",
        "M2 18h1.973a4 4 0 0 0 3.3-1.7l5.454-8.6a4 4 0 0 1 3.3-1.7H22",
        "M2 6h1.972a4 4 0 0 1 3.6 2.2",
        "M22 18h-6.041a4 4 0 0 1-3.3-1.8l-.359-.45")
    }

    val Sigma: ImageVector by lazy {
      lucide("Sigma", false,
        "M18 7V5a1 1 0 0 0-1-1H6.5a.5.5 0 0 0-.4.8l4.5 6a2 2 0 0 1 0 2.4l-4.5 6a.5.5 0 0 0 .4.8H17a1 1 0 0 0 1-1v-2")
    }

    val SkipBack: ImageVector by lazy {
      lucide("SkipBack", true,
        "M19 20 L9 12 L19 4 L19 20Z",
        "M5 19L5 5")
    }

    val SkipForward: ImageVector by lazy {
      lucide("SkipForward", true,
        "M5 4 L15 12 L5 20 L5 4Z",
        "M19 5L19 19")
    }

    val SlidersHorizontal: ImageVector by lazy {
      lucide("SlidersHorizontal", false,
        "M21 4L14 4",
        "M10 4L3 4",
        "M21 12L12 12",
        "M8 12L3 12",
        "M21 20L16 20",
        "M12 20L3 20",
        "M14 2L14 6",
        "M8 10L8 14",
        "M16 18L16 22")
    }

    val Smartphone: ImageVector by lazy {
      lucide("Smartphone", false,
        "M7 2h10a2 2 0 0 1 2 2v16a2 2 0 0 1 -2 2h-10a2 2 0 0 1 -2 -2v-16a2 2 0 0 1 2 -2Z",
        "M12 18h.01")
    }

    val Sparkles: ImageVector by lazy {
      lucide("Sparkles", false,
        "M9.937 15.5A2 2 0 0 0 8.5 14.063l-6.135-1.582a.5.5 0 0 1 0-.962L8.5 9.936A2 2 0 0 0 9.937 8.5l1.582-6.135a.5.5 0 0 1 .963 0L14.063 8.5A2 2 0 0 0 15.5 9.937l6.135 1.581a.5.5 0 0 1 0 .964L15.5 14.063a2 2 0 0 0-1.437 1.437l-1.582 6.135a.5.5 0 0 1-.963 0z",
        "M20 3v4",
        "M22 5h-4",
        "M4 17v2",
        "M5 18H3")
    }

    val Square: ImageVector by lazy {
      lucide("Square", false,
        "M5 3h14a2 2 0 0 1 2 2v14a2 2 0 0 1 -2 2h-14a2 2 0 0 1 -2 -2v-14a2 2 0 0 1 2 -2Z")
    }

    val SquareCheck: ImageVector by lazy {
      lucide("SquareCheck", false,
        "M5 3h14a2 2 0 0 1 2 2v14a2 2 0 0 1 -2 2h-14a2 2 0 0 1 -2 -2v-14a2 2 0 0 1 2 -2Z",
        "m9 12 2 2 4-4")
    }

    val SquareDashed: ImageVector by lazy {
      lucide("SquareDashed", false,
        "M5 3a2 2 0 0 0-2 2",
        "M19 3a2 2 0 0 1 2 2",
        "M21 19a2 2 0 0 1-2 2",
        "M5 21a2 2 0 0 1-2-2",
        "M9 3h1",
        "M9 21h1",
        "M14 3h1",
        "M14 21h1",
        "M3 9v1",
        "M21 9v1",
        "M3 14v1",
        "M21 14v1")
    }

    val SquarePen: ImageVector by lazy {
      lucide("SquarePen", false,
        "M12 3H5a2 2 0 0 0-2 2v14a2 2 0 0 0 2 2h14a2 2 0 0 0 2-2v-7",
        "M18.375 2.625a1 1 0 0 1 3 3l-9.013 9.014a2 2 0 0 1-.853.505l-2.873.84a.5.5 0 0 1-.62-.62l.84-2.873a2 2 0 0 1 .506-.852z")
    }

    val SquareTerminal: ImageVector by lazy {
      lucide("SquareTerminal", false,
        "m7 11 2-2-2-2",
        "M11 13h4",
        "M5 3h14a2 2 0 0 1 2 2v14a2 2 0 0 1 -2 2h-14a2 2 0 0 1 -2 -2v-14a2 2 0 0 1 2 -2Z")
    }

    val Star: ImageVector by lazy {
      lucide("Star", false,
        "M11.525 2.295a.53.53 0 0 1 .95 0l2.31 4.679a2.123 2.123 0 0 0 1.595 1.16l5.166.756a.53.53 0 0 1 .294.904l-3.736 3.638a2.123 2.123 0 0 0-.611 1.878l.882 5.14a.53.53 0 0 1-.771.56l-4.618-2.428a2.122 2.122 0 0 0-1.973 0L6.396 21.01a.53.53 0 0 1-.77-.56l.881-5.139a2.122 2.122 0 0 0-.611-1.879L2.16 9.795a.53.53 0 0 1 .294-.906l5.165-.755a2.122 2.122 0 0 0 1.597-1.16z")
    }

    val StickyNote: ImageVector by lazy {
      lucide("StickyNote", false,
        "M16 3H5a2 2 0 0 0-2 2v14a2 2 0 0 0 2 2h14a2 2 0 0 0 2-2V8Z",
        "M15 3v4a2 2 0 0 0 2 2h4")
    }

    val Store: ImageVector by lazy {
      lucide("Store", false,
        "m2 7 4.41-4.41A2 2 0 0 1 7.83 2h8.34a2 2 0 0 1 1.42.59L22 7",
        "M4 12v8a2 2 0 0 0 2 2h12a2 2 0 0 0 2-2v-8",
        "M15 22v-4a2 2 0 0 0-2-2h-2a2 2 0 0 0-2 2v4",
        "M2 7h20",
        "M22 7v3a2 2 0 0 1-2 2a2.7 2.7 0 0 1-1.59-.63.7.7 0 0 0-.82 0A2.7 2.7 0 0 1 16 12a2.7 2.7 0 0 1-1.59-.63.7.7 0 0 0-.82 0A2.7 2.7 0 0 1 12 12a2.7 2.7 0 0 1-1.59-.63.7.7 0 0 0-.82 0A2.7 2.7 0 0 1 8 12a2.7 2.7 0 0 1-1.59-.63.7.7 0 0 0-.82 0A2.7 2.7 0 0 1 4 12a2 2 0 0 1-2-2V7")
    }

    val Sun: ImageVector by lazy {
      lucide("Sun", false,
        "M8 12a4 4 0 1 0 8 0a4 4 0 1 0 -8 0Z",
        "M12 2v2",
        "M12 20v2",
        "m4.93 4.93 1.41 1.41",
        "m17.66 17.66 1.41 1.41",
        "M2 12h2",
        "M20 12h2",
        "m6.34 17.66-1.41 1.41",
        "m19.07 4.93-1.41 1.41")
    }

    val SunMoon: ImageVector by lazy {
      lucide("SunMoon", false,
        "M12 8a2.83 2.83 0 0 0 4 4 4 4 0 1 1-4-4",
        "M12 2v2",
        "M12 20v2",
        "m4.9 4.9 1.4 1.4",
        "m17.7 17.7 1.4 1.4",
        "M2 12h2",
        "M20 12h2",
        "m6.3 17.7-1.4 1.4",
        "m19.1 4.9-1.4 1.4")
    }

    val SwatchBook: ImageVector by lazy {
      lucide("SwatchBook", false,
        "M11 17a4 4 0 0 1-8 0V5a2 2 0 0 1 2-2h4a2 2 0 0 1 2 2Z",
        "M16.7 13H19a2 2 0 0 1 2 2v4a2 2 0 0 1-2 2H7",
        "M 7 17h.01",
        "m11 8 2.3-2.3a2.4 2.4 0 0 1 3.404.004L18.6 7.6a2.4 2.4 0 0 1 .026 3.434L9.9 19.8")
    }

    val Tag: ImageVector by lazy {
      lucide("Tag", false,
        "M12.586 2.586A2 2 0 0 0 11.172 2H4a2 2 0 0 0-2 2v7.172a2 2 0 0 0 .586 1.414l8.704 8.704a2.426 2.426 0 0 0 3.42 0l6.58-6.58a2.426 2.426 0 0 0 0-3.42z",
        "M7 7.5a0.5 0.5 0 1 0 1 0a0.5 0.5 0 1 0 -1 0Z")
    }

    val Terminal: ImageVector by lazy {
      lucide("Terminal", false,
        "M4 17 L10 11 L4 5",
        "M12 19L20 19")
    }

    val Timer: ImageVector by lazy {
      lucide("Timer", false,
        "M10 2L14 2",
        "M12 14L15 11",
        "M4 14a8 8 0 1 0 16 0a8 8 0 1 0 -16 0Z")
    }

    val Trash: ImageVector by lazy {
      lucide("Trash", false,
        "M3 6h18",
        "M19 6v14c0 1-1 2-2 2H7c-1 0-2-1-2-2V6",
        "M8 6V4c0-1 1-2 2-2h4c1 0 2 1 2 2v2")
    }

    val Trash2: ImageVector by lazy {
      lucide("Trash2", false,
        "M3 6h18",
        "M19 6v14c0 1-1 2-2 2H7c-1 0-2-1-2-2V6",
        "M8 6V4c0-1 1-2 2-2h4c1 0 2 1 2 2v2",
        "M10 11L10 17",
        "M14 11L14 17")
    }

    val TriangleAlert: ImageVector by lazy {
      lucide("TriangleAlert", false,
        "m21.73 18-8-14a2 2 0 0 0-3.48 0l-8 14A2 2 0 0 0 4 21h16a2 2 0 0 0 1.73-3",
        "M12 9v4",
        "M12 17h.01")
    }

    val Type: ImageVector by lazy {
      lucide("Type", false,
        "M4 7 L4 4 L20 4 L20 7",
        "M9 20L15 20",
        "M12 4L12 20")
    }

    val Undo2: ImageVector by lazy {
      lucide("Undo2", true,
        "M9 14 4 9l5-5",
        "M4 9h10.5a5.5 5.5 0 0 1 5.5 5.5a5.5 5.5 0 0 1-5.5 5.5H11")
    }

    val Upload: ImageVector by lazy {
      lucide("Upload", false,
        "M21 15v4a2 2 0 0 1-2 2H5a2 2 0 0 1-2-2v-4",
        "M17 8 L12 3 L7 8",
        "M12 3L12 15")
    }

    val User: ImageVector by lazy {
      lucide("User", false,
        "M19 21v-2a4 4 0 0 0-4-4H9a4 4 0 0 0-4 4v2",
        "M8 7a4 4 0 1 0 8 0a4 4 0 1 0 -8 0Z")
    }

    val UserPlus: ImageVector by lazy {
      lucide("UserPlus", false,
        "M16 21v-2a4 4 0 0 0-4-4H6a4 4 0 0 0-4 4v2",
        "M5 7a4 4 0 1 0 8 0a4 4 0 1 0 -8 0Z",
        "M19 8L19 14",
        "M22 11L16 11")
    }

    val Users: ImageVector by lazy {
      lucide("Users", false,
        "M16 21v-2a4 4 0 0 0-4-4H6a4 4 0 0 0-4 4v2",
        "M5 7a4 4 0 1 0 8 0a4 4 0 1 0 -8 0Z",
        "M22 21v-2a4 4 0 0 0-3-3.87",
        "M16 3.13a4 4 0 0 1 0 7.75")
    }

    val UsersRound: ImageVector by lazy {
      lucide("UsersRound", false,
        "M18 21a8 8 0 0 0-16 0",
        "M5 8a5 5 0 1 0 10 0a5 5 0 1 0 -10 0Z",
        "M22 20c0-3.37-2-6.5-4-8a5 5 0 0 0-.45-8.3")
    }

    val Volume2: ImageVector by lazy {
      lucide("Volume2", false,
        "M11 4.702a.705.705 0 0 0-1.203-.498L6.413 7.587A1.4 1.4 0 0 1 5.416 8H3a1 1 0 0 0-1 1v6a1 1 0 0 0 1 1h2.416a1.4 1.4 0 0 1 .997.413l3.383 3.384A.705.705 0 0 0 11 19.298z",
        "M16 9a5 5 0 0 1 0 6",
        "M19.364 18.364a9 9 0 0 0 0-12.728")
    }

    val VolumeOff: ImageVector by lazy {
      lucide("VolumeOff", false,
        "M16 9a5 5 0 0 1 .95 2.293",
        "M19.364 5.636a9 9 0 0 1 1.889 9.96",
        "m2 2 20 20",
        "m7 7-.587.587A1.4 1.4 0 0 1 5.416 8H3a1 1 0 0 0-1 1v6a1 1 0 0 0 1 1h2.416a1.4 1.4 0 0 1 .997.413l3.383 3.384A.705.705 0 0 0 11 19.298V11",
        "M9.828 4.172A.686.686 0 0 1 11 4.657v.686")
    }

    val WandSparkles: ImageVector by lazy {
      lucide("WandSparkles", false,
        "m21.64 3.64-1.28-1.28a1.21 1.21 0 0 0-1.72 0L2.36 18.64a1.21 1.21 0 0 0 0 1.72l1.28 1.28a1.2 1.2 0 0 0 1.72 0L21.64 5.36a1.2 1.2 0 0 0 0-1.72",
        "m14 7 3 3",
        "M5 6v4",
        "M19 14v4",
        "M10 2v2",
        "M7 8H3",
        "M21 16h-4",
        "M11 3H9")
    }

    val Webhook: ImageVector by lazy {
      lucide("Webhook", false,
        "M18 16.98h-5.99c-1.1 0-1.95.94-2.48 1.9A4 4 0 0 1 2 17c.01-.7.2-1.4.57-2",
        "m6 17 3.13-5.78c.53-.97.1-2.18-.5-3.1a4 4 0 1 1 6.89-4.06",
        "m12 6 3.13 5.73C15.66 12.7 16.9 13 18 13a4 4 0 0 1 0 8")
    }

    val Wifi: ImageVector by lazy {
      lucide("Wifi", false,
        "M12 20h.01",
        "M2 8.82a15 15 0 0 1 20 0",
        "M5 12.859a10 10 0 0 1 14 0",
        "M8.5 16.429a5 5 0 0 1 7 0")
    }

    val WrapText: ImageVector by lazy {
      lucide("WrapText", false,
        "M3 6L21 6",
        "M3 12h15a3 3 0 1 1 0 6h-4",
        "M16 16 L14 18 L16 20",
        "M3 18L10 18")
    }

    val Wrench: ImageVector by lazy {
      lucide("Wrench", false,
        "M14.7 6.3a1 1 0 0 0 0 1.4l1.6 1.6a1 1 0 0 0 1.4 0l3.77-3.77a6 6 0 0 1-7.94 7.94l-6.91 6.91a2.12 2.12 0 0 1-3-3l6.91-6.91a6 6 0 0 1 7.94-7.94l-3.76 3.76z")
    }

    val X: ImageVector by lazy {
      lucide("X", false,
        "M18 6 6 18",
        "m6 6 12 12")
    }

    val Zap: ImageVector by lazy {
      lucide("Zap", false,
        "M4 14a1 1 0 0 1-.78-1.63l9.9-10.2a.5.5 0 0 1 .86.46l-1.92 6.02A1 1 0 0 0 13 10h7a1 1 0 0 1 .78 1.63l-9.9 10.2a.5.5 0 0 1-.86-.46l1.92-6.02A1 1 0 0 0 11 14z")
    }

    val ZoomIn: ImageVector by lazy {
      lucide("ZoomIn", false,
        "M3 11a8 8 0 1 0 16 0a8 8 0 1 0 -16 0Z",
        "M21 21L16.65 16.65",
        "M11 8L11 14",
        "M8 11L14 11")
    }

    val ZoomOut: ImageVector by lazy {
      lucide("ZoomOut", false,
        "M3 11a8 8 0 1 0 16 0a8 8 0 1 0 -16 0Z",
        "M21 21L16.65 16.65",
        "M8 11L14 11")
    }
}

private fun lucide(name: String, autoMirror: Boolean, vararg paths: String): ImageVector =
    ImageVector.Builder(
        name = "Lucide.$name",
        defaultWidth = 24.dp,
        defaultHeight = 24.dp,
        viewportWidth = 24f,
        viewportHeight = 24f,
        autoMirror = autoMirror,
    ).apply {
        for (d in paths) {
            addPath(
                pathData = PathParser().parsePathString(d).toNodes(),
                fill = null,
                stroke = SolidColor(Color.Black),
                strokeLineWidth = 2f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
            )
        }
    }.build()
