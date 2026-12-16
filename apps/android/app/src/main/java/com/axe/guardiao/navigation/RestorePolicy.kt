package com.axe.guardiao.navigation
fun restorableRoute(route:Route):Route=when(route){Route.SHARE,Route.ANALYSIS,Route.CAMERA->Route.HOME;else->route}