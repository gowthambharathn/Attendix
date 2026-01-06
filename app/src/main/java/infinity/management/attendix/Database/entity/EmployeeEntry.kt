package infinity.management.attendix.Database.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity("com_employees_with_details")
data class EmployeeEntry(
    @PrimaryKey(autoGenerate = true) val employee_id: Int = 0,
    @ColumnInfo(name = "name") val user_id: String,
    @ColumnInfo(name = "employee_type") val employee_type: String,
    @ColumnInfo(name = "hourly_rate") val hourly_rate: String,
    @ColumnInfo(name = "employee_phno") val employee_phno: String,
    @ColumnInfo(name = "employee_mailid") val employee_mailid: String,
    @ColumnInfo(name = "is_active") val is_active: String,
    @ColumnInfo(name = "profile_image_url") val profile_image_url: String
)
