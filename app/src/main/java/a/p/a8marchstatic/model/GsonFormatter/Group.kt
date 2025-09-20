package a.p.a8marchstatic.model


import com.google.gson.annotations.SerializedName

data class Group(
    @SerializedName("items")
    val items: List<Item>,
    @SerializedName("name")
    val name: String,
    @SerializedName("type")
    val type: String
)