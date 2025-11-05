package com.pmob.igeigean_235

import android.net.Uri
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.Observer
import com.pmob.igeigean_235.databinding.ActivityDetailBinding

class DetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDetailBinding
    private lateinit var barangDao: BarangDao

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        barangDao = DatabaseBarang.getDatabase(this).barangDao()

        val barangId = intent.getIntExtra("barang_id", -1)

        if (barangId != -1) {
            barangDao.getBarangById(barangId).observe(this, Observer { post ->
                if (post != null) {
                    // tampilkan username
                    binding.tvNamaDetail.text = post.username

                    // tampilkan caption
                    binding.tvCaptionDetail.text = post.caption

                    // tampilkan gambar
                    if (post.imageUri != null) {
                        binding.imgDetail.setImageURI(Uri.parse(post.imageUri))
                    }
                }
            })
        }
    }
}
