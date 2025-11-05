package com.pmob.igeigean_235

import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.pmob.igeigean_235.databinding.ActivityAddPostBinding

class AddPostActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAddPostBinding
    private lateinit var dbBarang: DatabaseBarang
    private lateinit var barangDao: BarangDao
    private lateinit var appExecutors: AppExecutor

    private val PICK_IMAGE_REQUEST = 100
    private var selectedImageUri: Uri? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAddPostBinding.inflate(layoutInflater)
        setContentView(binding.root)

        dbBarang = DatabaseBarang.getDatabase(applicationContext)
        barangDao = dbBarang.barangDao()
        appExecutors = AppExecutor()

        binding.btnPickImage.setOnClickListener {
            val intent = Intent(Intent.ACTION_PICK)
            intent.type = "image/*"
            startActivityForResult(intent, PICK_IMAGE_REQUEST)
        }

        binding.btnSave.setOnClickListener {
            savePost()
        }
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)

        if (requestCode == PICK_IMAGE_REQUEST && resultCode == Activity.RESULT_OK) {
            selectedImageUri = data?.data
            binding.imgPreview.setImageURI(selectedImageUri)
        }
    }

    private fun savePost() {
        val username = binding.edtUsername.text.toString().trim()
        val caption = binding.edtCaption.text.toString().trim()

        if (username.isEmpty() || caption.isEmpty() || selectedImageUri == null) {
            Toast.makeText(this, "Isi semua data & pilih foto!", Toast.LENGTH_SHORT).show()
            return
        }

        val barangBaru = Barang(
            username = username,
            caption = caption,
            imageUri = selectedImageUri.toString()
        )

        appExecutors.diskIO.execute {
            barangDao.insert(barangBaru)
            runOnUiThread {
                Toast.makeText(this, "Postingan tersimpan!", Toast.LENGTH_SHORT).show()
                finish()
            }
        }
    }
}
