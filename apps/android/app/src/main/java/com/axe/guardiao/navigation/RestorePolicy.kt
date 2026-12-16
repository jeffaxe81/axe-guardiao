package com.axe.guardiao.navigation
fun restorableRoute(route:Route):Route=when(route){Route.FAMILY_SETUP,Route.PRIVACY->route;else->Route.HOME}