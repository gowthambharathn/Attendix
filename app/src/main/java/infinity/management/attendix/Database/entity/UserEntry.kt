package infinity.management.attendix.Database.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "com_user_details")
data class UserEntry(
    @PrimaryKey(autoGenerate = true) val user_id : Int = 0,
    @ColumnInfo(name = "name") val name: String,
    @ColumnInfo(name = "mailid") val mailid: String,
    @ColumnInfo(name = "profile_url") val profile_url: String,
    @ColumnInfo(name = "phno") val phno: String,
    @ColumnInfo(name = "access") val access: String
)
