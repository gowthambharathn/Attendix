package infinity.management.attendix.Database.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "com_auth_log_with_details")
data class AuthEntry(
    @PrimaryKey(autoGenerate = true) val auth_id: String,
    @ColumnInfo(name = "user_id") val user_id: String,
    @ColumnInfo(name = "google_uid") val google_uid: String,
    @ColumnInfo(name = "email") val email: String,
    @ColumnInfo(name = "profile_image_url") val profile_image_url: String,
    @ColumnInfo(name = "id_token") val id_token: String,
    @ColumnInfo(name = "last_login_at") val last_login_at: String,
    @ColumnInfo(name = "device_info") val device_info: String,

)
