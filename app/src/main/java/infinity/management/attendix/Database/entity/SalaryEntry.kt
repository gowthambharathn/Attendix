package infinity.management.attendix.Database.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "com_salary_logs_with_details")
data class SalaryEntry(
    @PrimaryKey(autoGenerate = true) val salary_id: String,
    @ColumnInfo(name = "employee_id") val employee_id: String,
    @ColumnInfo(name = "period_start") val period_start: String,
    @ColumnInfo(name = "period_end") val period_end: String,
    @ColumnInfo(name = "total_worked_minutes") val total_worked_minutes: String,
    @ColumnInfo(name = "calculated_salary") val calculated_salary: String,
    @ColumnInfo(name = "additional_salary") val additional_salary: String,
    @ColumnInfo(name = "generated_at") val generated_at: String
)
