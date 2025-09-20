package a.p.a8marchstatic.model

import com.google.gson.annotations.SerializedName

data class Venue(
    @SerializedName("categories")
    val id: String,
    @SerializedName("location")
    val name: String
)