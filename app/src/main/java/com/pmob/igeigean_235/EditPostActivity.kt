package com.pmob.igeigean_235

import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.Observer
import com.bumptech.glide.Glide
import com.pmob.igeigean_235.databinding.ActivityEditPostBinding

class EditPostActivity : AppCompatActivity() {

    private lateinit var binding: ActivityEditPostBinding
    private lateinit var barangDao: BarangDao
    private lateinit var appExecutors: AppExecutor

    private val PICK_IMAGE_REQUEST = 101
    private var selectedImageUri: String? = null
    private var barangId: Int = -1

    private var currentBarang: Barang? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityEditPostBinding.inflate(layoutInflater)
        setContentView(binding.root)

        barangDao = DatabaseBarang.getDatabase(applicationContext).barangDao()
        appExecutors = AppExecutor()

        barangId = intent.getIntExtra("barang_id", -1)

        if (barangId != -1) {
            barangDao.getBarangById(barangId).observe(this, Observer { barang ->
                if (barang != null) {
                    currentBarang = barang

                    selectedImageUri = barang.imageUri
                    binding.edtUsernameEdit.setText(barang.username)
                    binding.edtCaptionEdit.setText(barang.caption)

                    if (barang.imageUri != null) {
                        Glide.with(this)
                            .load(Uri.parse(barang.imageUri))
                            .into(binding.imgPreviewEdit)
                    }
                }
            })
        }

        binding.btnPickImageEdit.setOnClickListener {
            val intent = Intent(Intent.ACTION_PICK)
            intent.type = "image/*"
            startActivityForResult(intent, PICK_IMAGE_REQUEST)
        }

        binding.btnUpdate.setOnClickListener {
            updatePost()
        }
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (requestCode == PICK_IMAGE_REQUEST && resultCode == Activity.RESULT_OK) {
            val uri = data?.data
            if (uri != null) {
                selectedImageUri = uri.toString()

                Glide.with(this)
                    .load(uri)
                    .into(binding.imgPreviewEdit)
            }
        }
    }

    private fun updatePost() {
        val nama = binding.edtUsernameEdit.text.toString().trim()
        val caption = binding.edtCaptionEdit.text.toString().trim()

        if (nama.isEmpty() || caption.isEmpty() || selectedImageUri == null) {
            Toast.makeText(this, "Isi semua data!", Toast.LENGTH_SHORT).show()
            return
        }

        if (currentBarang != null) {
            val updatedBarang = currentBarang!!.copy(
                username = nama,
                caption = caption,
                imageUri = selectedImageUri
            )

            appExecutors.diskIO.execute {
                barangDao.update(updatedBarang)
                runOnUiThread {
                    Toast.makeText(this, "Postingan berhasil diupdate!", Toast.LENGTH_SHORT).show()
                    finish()
                }
            }
        } else {
            Toast.makeText(this, "Error: Data tidak ditemukan.", Toast.LENGTH_SHORT).show()
        }
    }
}