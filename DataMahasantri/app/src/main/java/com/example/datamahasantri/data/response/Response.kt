package com.example.datamahasantri.data.response

import com.google.gson.annotations.SerializedName

data class ResponseItem(

	@field:SerializedName("nama")
	val nama: String,

	@field:SerializedName("kelas")
	val kelas: String,

	@field:SerializedName("jurusan")
	val jurusan: String,

	@field:SerializedName("id")
	val id: Int

)

data class PostResponse(

	@field:SerializedName("nama")
	val nama: String,

	@field:SerializedName("kelas")
	val kelas: String,

	@field:SerializedName("jurusan")
	val jurusan: String,

	)