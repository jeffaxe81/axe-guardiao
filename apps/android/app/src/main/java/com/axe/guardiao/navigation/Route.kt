package com.axe.guardiao.navigation
enum class Route { HOME, FAMILY_SETUP, PRIVACY, HELP, ANALYSIS, CAMERA, SHARE }
fun allowedRoute(route:Route,familyAuthorized:Boolean):Route = if(route==Route.FAMILY_SETUP && !familyAuthorized) Route.HOME else route
