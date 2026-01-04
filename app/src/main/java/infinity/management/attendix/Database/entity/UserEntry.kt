package infinity.management.attendix.Database.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "com_user_details")
data class UserEntry(
    @PrimaryKey(autoGenerate = true) val id : Int = 0,
    @ColumnInfo(name = "name") val name: String,
    @ColumnInfo(name = "mailid") val mailid: String
)
