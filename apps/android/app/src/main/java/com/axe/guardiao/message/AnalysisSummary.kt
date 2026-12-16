package com.axe.guardiao.message
data class AnalysisSummary(val signals:Set<String>,val urls:Int)
fun summarize(text:String):AnalysisSummary { val urls=extractUrls(text);return AnalysisSummary(textSignals(text)+urls.flatMap(::urlSignals),urls.size) }