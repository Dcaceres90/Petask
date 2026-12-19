package com.deviar.petask.common.database

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.deviar.petask.common.database.dao.GoalDao
import com.deviar.petask.common.database.dao.PetDao
import com.deviar.petask.common.database.dao.TaskDao
import com.deviar.petask.common.database.dao.UserDao
import com.deviar.petask.common.database.model.GoalModel
import com.deviar.petask.common.database.model.PetModel
import com.deviar.petask.common.database.model.TaskModel
import com.deviar.petask.common.database.model.UserModel
import com.deviar.petask.common.database.typeconverter.PetaskTypeConverter

@Database(entities = [UserModel::class, PetModel::class, GoalModel::class, TaskModel::class], version = 6)

@TypeConverters(PetaskTypeConverter::class)
abstract class PetaskDataBase: RoomDatabase() {
    abstract val userDao: UserDao
    abstract val petDao: PetDao
    abstract val goalDao : GoalDao
    abstract val taskDao: TaskDao
}