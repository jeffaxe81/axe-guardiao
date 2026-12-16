package com.axe.guardiao.security
import java.io.File
fun databaseArtifactsExist(database:File)=listOf(database,File(database.path+"-wal"),File(database.path+"-shm"),File(database.path+"-journal")).any{it.exists() || java.nio.file.Files.isSymbolicLink(it.toPath())}