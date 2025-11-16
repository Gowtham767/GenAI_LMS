package com.example.genai_lms.data.repository

import com.example.genai_lms.data.local.dao.UserDao
import com.example.genai_lms.data.model.User
import kotlinx.coroutines.flow.Flow
import java.security.MessageDigest
import java.util.UUID

class UserRepository(private val userDao: UserDao) {

    suspend fun registerUser(name: String, email: String, password: String): Result<User> {
        return try {
            // Check if user already exists
            val existingUser = userDao.getUserByEmail(email)
            if (existingUser != null) {
                return Result.failure(Exception("User with this email already exists"))
            }

            val userId = UUID.randomUUID().toString()
            val passwordHash = hashPassword(password)

            val user = User(
                id = userId,
                name = name,
                email = email,
                passwordHash = passwordHash
            )

            userDao.insertUser(user)
            Result.success(user)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun loginUser(email: String, password: String): Result<User> {
        return try {
            val user = userDao.getUserByEmail(email)
            if (user == null) {
                return Result.failure(Exception("User not found"))
            }

            val passwordHash = hashPassword(password)
            if (user.passwordHash != passwordHash) {
                return Result.failure(Exception("Invalid password"))
            }

            userDao.updateLastLogin(user.id, System.currentTimeMillis())
            Result.success(user)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun getUserById(userId: String): User? {
        return userDao.getUserById(userId)
    }

    suspend fun updateUser(user: User) {
        userDao.updateUser(user)
    }

    suspend fun updateStreak(userId: String, streak: Int) {
        userDao.updateStreak(userId, streak)
    }

    suspend fun updatePoints(userId: String, points: Int) {
        userDao.updatePoints(userId, points)
    }

    private fun hashPassword(password: String): String {
        val digest = MessageDigest.getInstance("SHA-256")
        val hash = digest.digest(password.toByteArray())
        return hash.joinToString("") { "%02x".format(it) }
    }
}

