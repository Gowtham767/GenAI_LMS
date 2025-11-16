package com.example.genai_lms.data.local

import androidx.room.TypeConverter
import com.example.genai_lms.data.model.*
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

class Converters {
    private val gson = Gson()

    @TypeConverter
    fun fromStringMap(value: String): Map<String, Int> {
        val mapType = object : TypeToken<Map<String, Int>>() {}.type
        return gson.fromJson(value, mapType)
    }

    @TypeConverter
    fun toStringMap(map: Map<String, Int>): String {
        return gson.toJson(map)
    }

    @TypeConverter
    fun fromStringList(value: String): List<String> {
        val listType = object : TypeToken<List<String>>() {}.type
        return gson.fromJson(value, listType)
    }

    @TypeConverter
    fun toStringList(list: List<String>): String {
        return gson.toJson(list)
    }

    @TypeConverter
    fun fromSemesterList(value: String): List<Semester> {
        val listType = object : TypeToken<List<Semester>>() {}.type
        return gson.fromJson(value, listType)
    }

    @TypeConverter
    fun toSemesterList(list: List<Semester>): String {
        return gson.toJson(list)
    }

    @TypeConverter
    fun fromQuestionList(value: String): List<Question> {
        val listType = object : TypeToken<List<Question>>() {}.type
        return gson.fromJson(value, listType)
    }

    @TypeConverter
    fun toQuestionList(list: List<Question>): String {
        return gson.toJson(list)
    }

    @TypeConverter
    fun fromQuizType(value: String): QuizType {
        return QuizType.valueOf(value)
    }

    @TypeConverter
    fun toQuizType(type: QuizType): String {
        return type.name
    }
}

