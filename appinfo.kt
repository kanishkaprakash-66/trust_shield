data class AppInfo(
    val appName: String,
    val packageName: String,
    val permissions: List<String>,
    var riskScore: Int = 0
)