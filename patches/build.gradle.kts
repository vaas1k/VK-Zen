group = "app.morphe"

patches {
    about {
        name = "VK Zen Patches"
        description = "Patches for VKontakte (com.vkontakte.android)"
        source = "https://github.com/vaas1k/VK-Zen"
        author = "vaas1k"
        contact = "na"
        website = "https://github.com/vaas1k/VK-Zen"
        license = "GPLv3"
    }
}

dependencies {
    compileOnly(libs.gson)
}
