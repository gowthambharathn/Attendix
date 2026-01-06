package infinity.management.attendix.ViewModel

import infinity.management.attendix.Database.dao.AttendixDao
import infinity.management.attendix.Database.entity.EmployeeEntry
import infinity.management.attendix.Database.entity.UserEntry

class AttendixRepository(private val dao: AttendixDao) {

    suspend fun addUser(user: UserEntry) = dao.insertUser(user)

    suspend fun addEmployeeEntry(employee: EmployeeEntry) = dao.insertEmployee(employee)
}