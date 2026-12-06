plugins {
    alias(libs.plugins.paperPlugin)
}

group = "net.okocraft.morevanillaportals"
// The version of the jar and of plugin.yml carries the Minecraft version it is built for.
version = "1.7-mc${libs.versions.paper.get().replaceAfter(".build", "").removeSuffix(".build")}"

repositories {
    mavenCentral()
}

paperPlugin {
    paper(libs.paper.api)
    jarName = "MoreVanillaPortals-${project.version}"
}
