package com.pmob.igeigean_235

import androidx.lifecycle.LiveData
import androidx.room.*

@Dao
interface BarangDao {

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    fun insert(barang: Barang)

    @Update
    fun update(barang: Barang)

    @Delete
    fun delete(barang: Barang)

    @Query("SELECT * FROM barang ORDER BY id DESC")
    fun getAllBarang(): LiveData<List<Barang>>

    @Query("SELECT * FROM barang WHERE id = :barangId LIMIT 1")
    fun getBarangById(barangId: Int): LiveData<Barang>

    @Query("SELECT COUNT(*) FROM barang")
    fun getCount(): Int

    @Query("SELECT * FROM barang WHERE username = :username LIMIT 1")
    fun findByUsername(username: String): Barang?
}