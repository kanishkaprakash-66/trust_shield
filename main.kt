fun main() {

    val scanner = AppScanner()
    val analyzer = RiskAnalyzer()

    val apps = scanner.scanApps()

    apps.forEach {
        it.riskScore = analyzer.calculateRisk(it)

        println("App: ${it.appName}")
        println("Risk Score: ${it.riskScore}")
        println()
    }
}