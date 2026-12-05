package com.vp.alp.data.remote

import com.vp.alp.data.remote.dto.CourseDto
import com.vp.alp.data.remote.dto.CreateCourseRequest
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST

/**
 * Daftar endpoint backend ALP (folder backend/). Semua fungsi `suspend` -> aman dipanggil dari coroutine
 * (Retrofit sendiri yang memindahkan pekerjaan jaringan keluar dari Main thread).
 */
interface AlpApi {

    /** Semua course untuk Menu Utama. */
    @GET("courses")
    suspend fun getCourses(): List<CourseDto>

    @POST("courses")
    suspend fun createCourse(
        @Body request: CreateCourseRequest
    ): CourseDto
}
