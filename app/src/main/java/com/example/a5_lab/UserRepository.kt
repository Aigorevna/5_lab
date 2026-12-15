package com.example.a5_lab

class UserRepository(private val api: UserApi = RetrofitClient.userApi) {
    suspend fun getUsers(): List<User> = api.getUsers()
}