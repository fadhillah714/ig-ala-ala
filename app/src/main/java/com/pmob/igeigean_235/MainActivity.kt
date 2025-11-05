package com.pmob.igeigean_235

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.Observer
import androidx.recyclerview.widget.LinearLayoutManager
import com.pmob.igeigean_235.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var dbBarang: DatabaseBarang
    private lateinit var barangDao: BarangDao
    private lateinit var appExecutors: AppExecutor
    private lateinit var adapter: BarangAdapter

    private lateinit var profileAdapter: UserProfileAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayShowTitleEnabled(false)

        setupToolbarProfiles()


        dbBarang = DatabaseBarang.getDatabase(applicationContext)
        barangDao = dbBarang.barangDao()
        appExecutors = AppExecutor()

        appExecutors.diskIO.execute {

            if (barangDao.findByUsername("Folkative Bali") == null) {
                val post1 = Barang(
                    username = "Folkative Bali",
                    caption = "BAli sahkan aturan hanya warga lokal yang boleh jadi driver wissata disana.",
                    imageUri = "android.resource://$packageName/drawable/driver_bali"
                )
                barangDao.insert(post1)
            }

            if (barangDao.findByUsername("Folkative Pendidikan") == null) {
                val post2 = Barang(
                    username = "Folkative Pendidikan",
                    caption = "Momen para siswa mengerjakan TKA pada hari pertama dengan lancar.",
                    imageUri = "android.resource://$packageName/drawable/tka_2025"
                )
                barangDao.insert(post2)
            }

            if (barangDao.findByUsername("Folkative Politik") == null) {
                val post3 = Barang(
                    username = "Folkative Politik",
                    caption = "Presiden Prabowo soal polemik utang whoosh: Saya akan tanggung jawab.",
                    imageUri = "android.resource://$packageName/drawable/prabowo_wus"
                )
                barangDao.insert(post3)
            }
        }

        binding.rvRoomDb.layoutManager = LinearLayoutManager(this)
        barangDao.getAllBarang().observe(this, Observer { list ->
            adapter = BarangAdapter(
                this,
                list,
                onDelete = { post ->
                    appExecutors.diskIO.execute {
                        barangDao.delete(post)
                    }
                },
                onEdit = { post ->
                    val intent = Intent(this, EditPostActivity::class.java)
                    intent.putExtra("barang_id", post.id)
                    startActivity(intent)
                }
            )
            binding.rvRoomDb.adapter = adapter
        })

        // 5. Tombol floating add (Tidak Berubah)
        binding.fabAdd.setOnClickListener {
            val intent = Intent(this, AddPostActivity::class.java)
            startActivity(intent)
        }
    }

    private fun setupToolbarProfiles() {
        // Membuat data profil
        val profileData = listOf(
            StoryProfile("asep", R.drawable.kucing_1),
            StoryProfile("andre", R.drawable.kucing_2),
            StoryProfile("tom", R.drawable.kucing_3),
            StoryProfile("bubub", R.drawable.kucing_4),
            StoryProfile("jay", R.drawable.kucing_5),
            StoryProfile("amba", R.drawable.kucing_6)
        )

        val profileDataFixed = listOf(
            StoryProfile("asep", R.drawable.kucing_1),
            StoryProfile("andre", R.drawable.kucing_2),
            StoryProfile("tom", R.drawable.kucing_3),
            StoryProfile("bubub", R.drawable.kucing_4),
            StoryProfile("jay", R.drawable.kucing_5),
            StoryProfile("amba", R.drawable.kucing_6)
        )


        profileAdapter = UserProfileAdapter(profileDataFixed)

        binding.rvUserProfilesToolbar.layoutManager = LinearLayoutManager(
            this,
            LinearLayoutManager.HORIZONTAL,
            false
        )
        binding.rvUserProfilesToolbar.adapter = profileAdapter
    }
}