package com.t8rin.imagetoolbox.core.domain

const val AUTHOR_NICK = "SGSS"
const val AUTHOR_NAME = "Walusimbi Leon"
const val AUTHOR_EMAIL = "walusimbileon2@gmail.com"

const val DONATE_LINK = "https://donate-to-sgss.pages.dev/"
const val DISCORD_LINK = "https://discord.gg/sRdgEJmDwp"
const val AMAZON_AUTHOR_LINK = "https://www.amazon.com/author/walusimbileon"
const val AUTHOR_LINKEDIN = "https://www.linkedin.com/in/walusimbileon"
const val SGSS_LINKEDIN = "https://www.linkedin.com/company/sgss-org"

const val AUTHOR_TELEGRAM = DISCORD_LINK
const val TELEGRAM_GROUP_LINK = DISCORD_LINK
const val TELEGRAM_CHANNEL_LINK = SGSS_LINKEDIN

const val AUTHOR_GITHUB = "https://www.github.com/Walusimbi-Leon"
const val APP_GITHUB_LINK = "https://github.com/English-Hub1/SGSS-Image-Studio"
const val ISSUE_TRACKER = "$APP_GITHUB_LINK/issues"
const val APP_RELEASES = "$APP_GITHUB_LINK/releases"
const val APP_CHANGELOG = "$APP_RELEASES.atom"

const val RES_HOST = "https://github.com/T8RIN/ImageToolboxRemoteResources"
const val LENS_PROFILES_LINK = "$RES_HOST/tree/main/lens_profile"
const val RES_BASE_URL = "$RES_HOST/raw/refs/heads/main/*"

const val DEFAULT_HF_HOST = "huggingface.co"

@Volatile
var HF_HOST = DEFAULT_HF_HOST
    private set

fun updateHuggingFaceHost(host: String) {
    HF_HOST = host
}

val HF_ORIGIN: String
    get() = "https://$HF_HOST"

const val HF_MODEL_PATH = "/T8RIN/imagetoolbox-models/resolve/main/*"
const val HF_DIFFUSION_PATH = "/T8RIN/imagetoolbox-diffusion-models/resolve/main/*"

val HF_BASE_URL: String
    get() = "$HF_ORIGIN$HF_MODEL_PATH"

val EMOJI_KITCHEN_HOME_URL: String
    get() = "$HF_ORIGIN/datasets/T8RIN/emoji-kitchen"

const val EMOJI_KITCHEN_COLLECTION_SIZE = 2_248_752_546L

const val GLOBAL_STORAGE_NAME = "sgss_image_studio"
const val BACKUP_FILE_EXT = "imtbx_backup"
const val THEME_FILE_EXT = "itt"
const val TEMPLATE_EXT = "imtbx_template"
const val COLLAGE_PROJECT_EXT = "itc"
const val SHADER_EXT = "itshader"
const val PDF = "pdf/"

const val WEBLATE_TITLE = "GitHub"
const val WEBLATE_LINK = APP_GITHUB_LINK
const val PARTNER_FREE_SOFTWARE = AMAZON_AUTHOR_LINK

const val USER_AGENT =
    "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/130.0.0.0 Safari/537.36"

const val TON_SPACE_WALLET = ""
const val BOOSTY_LINK = DONATE_LINK
const val LEGACY_CAMERA_ACTION_REVIEW = "com.android.camera.action.REVIEW"
