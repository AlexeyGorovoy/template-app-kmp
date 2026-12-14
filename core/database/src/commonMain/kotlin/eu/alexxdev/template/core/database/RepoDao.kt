package eu.alexxdev.template.core.database

import androidx.room3.Dao
import androidx.room3.Insert
import androidx.room3.Query
import androidx.room3.Transaction
import kotlinx.coroutines.flow.Flow

@Dao
interface RepoDao {

    @Query("SELECT * FROM repos")
    fun observeAll(): Flow<List<RepoEntity>>

    @Insert
    suspend fun insertAll(repos: List<RepoEntity>)

    @Query("DELETE FROM repos")
    suspend fun deleteAll()

    @Transaction
    suspend fun replaceAll(repos: List<RepoEntity>) {
        deleteAll()
        insertAll(repos)
    }
}
