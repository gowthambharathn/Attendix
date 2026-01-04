package infinity.management.attendix.Database.dao


import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import infinity.management.attendix.Database.entity.EmployeeEntry
import infinity.management.attendix.Database.entity.UserEntry

@Dao
interface AttendixDao {

    @Insert
    suspend fun insertUser(user: UserEntry)

    @Insert
    suspend fun insertEmployee(employee: EmployeeEntry)

    @Query("SELECT * FROM com_user_details")
    suspend fun getAllUsers(): List<UserEntry>

    @Query("SELECT * FROM com_employees_with_details")
    suspend fun getAllEmployees(): List<EmployeeEntry>
}
