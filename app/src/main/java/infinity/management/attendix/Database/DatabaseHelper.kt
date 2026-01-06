package infinity.management.attendix.Database

import android.content.Context
import androidx.room.Room
import net.sqlcipher.database.SQLiteDatabase
import net.sqlcipher.database.SupportFactory

object DatabaseHelper {

    @Volatile
    private var INSTANCE: AttendixDatabase? = null

    fun getDatabase(context: Context): AttendixDatabase {
        return INSTANCE ?: synchronized(this) {
            val passphrase = SQLiteDatabase.getBytes("123".toCharArray())
            val factory = SupportFactory(passphrase)
            val instance = Room.databaseBuilder(
                context.applicationContext,
                AttendixDatabase::class.java,
                "attendix_db"
            )
            .openHelperFactory(factory)
            .build()

            INSTANCE = instance
            instance
        }
    }
}
