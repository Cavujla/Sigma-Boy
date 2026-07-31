import korlibs.event.Key
import korlibs.image.color.*
import korlibs.image.format.*
import korlibs.io.file.std.*
import korlibs.korge.*
import korlibs.korge.scene.*
import korlibs.korge.tween.*
import korlibs.korge.view.*
import korlibs.math.geom.*
import korlibs.time.*

suspend fun main() {
    // Kills the buggy Windows title bar system and forces native fullscreen
    System.setProperty("korgw.awt", "false")

    Korge(
        virtualSize = Size(512, 512),
        backgroundColor = Colors["#FF0000"],
        fullscreen = true // Starts completely borderless
    ) {
        val sceneContainer = sceneContainer()
        sceneContainer.changeTo { MyScene() }
    }
}

class MyScene : Scene() {
    override suspend fun SContainer.sceneMain() {
        val minDegrees = (-26).degrees
        val maxDegrees = (+26).degrees

        val image = image(resourcesVfs["korge.png"].readBitmap()) {
            rotation = maxDegrees
            anchor(.5, .5)
            scale(0.8)
            position(256, 256)
        }

        // F11 cleanly toggles between true fullscreen and windowed mode
        addUpdater {
            if (input.keys.justPressed(Key.F11)) {
                gameWindow.fullscreen = !gameWindow.fullscreen
            }
        }

        while (true) {
            image.tween(image::rotation[minDegrees], time = 1.seconds)
            image.tween(image::rotation[maxDegrees], time = 1.seconds)
        }
    }
}
