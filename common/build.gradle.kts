plugins {
    alias(libs.plugins.multimod)
}

multimod {
    minecraft {
        classTweakers.from("src/main/resources/customtimecycle.classtweaker")
    }

    common()
}
