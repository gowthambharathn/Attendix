package infinity.management.attendix.Database.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "com_attendence_with_details")
data class AttendenceEntry(
    @PrimaryKey(autoGenerate = true) val attendence_id: String,
    @ColumnInfo(name = "employee_id") val employee_id: String,
    @ColumnInfo(name = "attendence_date") val attendence_date: String,
    @ColumnInfo(name = "intime") val intime: String,
    @ColumnInfo(name = "outtime") val outtime: String,
    @ColumnInfo(name = "worked_hours") val worked_hours: String,
)