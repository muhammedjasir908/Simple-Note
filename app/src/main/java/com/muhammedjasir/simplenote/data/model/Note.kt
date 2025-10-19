package com.muhammedjasir.simplenote.data.model

import java.util.UUID

data class Note(
    val id: String = UUID.randomUUID().toString(),
    val title: String,
    val content: String,
    val timeStamp: Long = System.currentTimeMillis()
) {
    companion object
}