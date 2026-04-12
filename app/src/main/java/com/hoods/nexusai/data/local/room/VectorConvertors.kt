package com.hoods.nexusai.data.local.room

import androidx.room.TypeConverter
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json
import java.nio.ByteBuffer

class VectorConvertors {
    @TypeConverter
    fun fromFloatList(list: List<Float>?): ByteArray? {
        if (list == null) return null
        val buffer = ByteBuffer.allocate(list.size * 4) // 4 bytes per Float
        for (f in list) buffer.putFloat(f)
        return buffer.array()
    }

    @TypeConverter
    fun toFloatList(byteArray: ByteArray?): List<Float>? {
        if (byteArray == null) return null
        val buffer = ByteBuffer.wrap(byteArray)
        val list = ArrayList<Float>(byteArray.size / 4)
        while (buffer.hasRemaining()) list.add(buffer.float)
        return list
    }
    @TypeConverter
    fun fromStringList(value: List<String>?): String? {
        if (value == null) return null
        return Json.encodeToString(value)
    }

    @TypeConverter
    fun toStringList(value: String?): List<String>? {
        if (value == null) return null
        return try {
            Json.decodeFromString<List<String>>(value)
        } catch (e: Exception) {
            emptyList()
        }
    }
}