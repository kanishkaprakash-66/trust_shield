class RiskAnalyzer {

    fun calculateRisk(app: AppInfo): Int {
        var score = 0

        if ("CAMERA" in app.permissions) score += 20
        if ("RECORD_AUDIO" in app.permissions) score += 20
        if ("INTERNET" in app.permissions) score += 10

        return score
    }
}