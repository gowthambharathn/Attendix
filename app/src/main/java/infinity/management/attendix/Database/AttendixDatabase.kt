package infinity.management.attendix.Database

import androidx.room.Database
import androidx.room.RoomDatabase
import infinity.management.attendix.Database.dao.AttendixDao
import infinity.management.attendix.Database.entity.EmployeeEntry
import infinity.management.attendix.Database.entity.UserEntry

@Database(
    entities = [
        UserEntry::class,
        EmployeeEntry::class
    ],
    version = 1,
    exportSchema = false
)
abstract class AttendixDatabase : RoomDatabase() {

    abstract fun attendixDao(): AttendixDao
}
