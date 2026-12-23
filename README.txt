STORM MENU — Fabric 1.21.11
===========================

This is the starter source project for the STORM MENU client-side mod.

Target:
- Minecraft 1.21.11
- Fabric Loader
- Java 21
- Fabric API
- Right Shift opens/closes the menu

IMPORTANT:
This archive is source code, not an installable .jar yet. A compiled mod requires
Gradle to download Minecraft/Fabric dependencies. The build environment used to
prepare this archive has Java 21 but no Gradle installation and no network access,
so I could not compile or test the .jar here.

Build on a computer with internet:
1. Install Java 21.
2. Install Gradle 9.2 or newer.
3. Open this project folder in a terminal.
4. Run: gradle build
5. The mod jar will be in: build/libs/storm-menu-0.1.0.jar

Install:
Put the compiled jar into the Minecraft instance's mods folder.
Install Fabric API for Minecraft 1.21.11 as well.

This is an early UI prototype: module switches are visual demo toggles only.
They do not implement gameplay features yet.
