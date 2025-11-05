package com.pmob.igeigean_235

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "barang")
data class Barang(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    @ColumnInfo(name = "username")
    var username: String,

    @ColumnInfo(name = "caption")
    var caption: String,

    @ColumnInfo(name = "image_uri")
    var imageUri: String?
)
