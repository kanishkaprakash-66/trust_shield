class AppScanner {

    fun scanApps(): List<AppInfo> {
        return listOf(
            AppInfo(
                "Sample App",
                "com.sample.app",
                listOf("CAMERA", "INTERNET")
            )
        )
    }
}