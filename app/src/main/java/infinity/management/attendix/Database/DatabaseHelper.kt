package infinity.management.attendix.Database

import android.content.Context
import androidx.room.Room

object DatabaseHelper {

    @Volatile
    private var INSTANCE: AttendixDatabase? = null

    fun getDatabase(context: Context): AttendixDatabase {
        return INSTANCE ?: synchronized(this) {
            val instance = Room.databaseBuilder(
                context.applicationContext,
                AttendixDatabase::class.java,
                "attendix_db"
            ).build()
            INSTANCE = instance
            instance
        }
    }
}
