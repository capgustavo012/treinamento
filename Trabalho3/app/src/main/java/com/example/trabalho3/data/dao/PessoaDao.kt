package com.example.trabalho3.data.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.trabalho3.data.model.Pessoa
import kotlinx.coroutines.flow.Flow

@Dao
interface PessoaDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(pessoa: Pessoa)

    @Query("SELECT * FROM pessoas")
    fun getAll(): Flow<List<Pessoa>>

    @Delete
    suspend fun delete(pessoa: Pessoa): Int

    @Query("DELETE FROM pessoas WHERE id = :id")
    suspend fun deleteById(id: Int): Int

    @Query("DELETE FROM pessoas")
    suspend fun deleteAll()
}
