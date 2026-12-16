package com.s2511530012.akademik.model
import com.google.gson.annotations.SerializedName

data class MahasiswaPostResponse(
    @SerializedName("status") val status: Boolean,
    @SerializedName("message") val message: String? = null,
    @SerializedName("data") val data: PostId? = null
)

data class PostId(
    @SerializedName("id") val id: String? = null
)
