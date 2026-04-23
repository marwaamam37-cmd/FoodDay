package com.example.eatik.ui

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.eatik.data.FoodRepository
import com.example.eatik.data.Result
import com.example.eatik.data.retrofit.ApiConfig
import com.example.eatik.data.local.entity.FoodEntity
import com.example.eatik.utils.Event
import okhttp3.MultipartBody
import okhttp3.RequestBody
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import com.example.eatik.data.response.PostResponse
import kotlinx.coroutines.launch

class MenuViewModel(private val foodRepository: FoodRepository) : ViewModel() {
    private val _isLoading = MutableLiveData<Boolean>()
    val isLoading: LiveData<Boolean> = _isLoading
    private val _isDeleteSuccess = MutableLiveData<Event<String>>()
    val isDeleteSuccess: LiveData<Event<String>> = _isDeleteSuccess
    private val _toastText = MutableLiveData<Event<String>>()
    val toastText: LiveData<Event<String>> = _toastText
    fun getAllMenus(): LiveData<Result<List<FoodEntity>>> {
        return foodRepository.getAllFood()
    }
    fun addDataMenu(
        rbNama: RequestBody,
        rbHarga: RequestBody,
        rbDesc: RequestBody,
        rbCat: RequestBody,
        rbStat: RequestBody,
        imagePart: MultipartBody.Part
    ) {
        _isLoading.value = true
        val client = ApiConfig.getApiService().addFood(
            rbNama, rbHarga, rbDesc, rbCat, rbStat, imagePart
        )
        client.enqueue(object : Callback<PostResponse> {
            override fun onResponse(call: Call<PostResponse>, response: Response<PostResponse>) {
                _isLoading.value = false
                if (response.isSuccessful) {
                    _toastText.value = Event("Data added successfully")
                    viewModelScope.launch {
                        foodRepository.refreshFood()
                    }
                } else {
                    _toastText.value = Event("Failed to add data: ${response.message()}")
                }
            }
            override fun onFailure(call: Call<PostResponse>, t: Throwable) {
                _isLoading.value = false
                _toastText.value = Event("Connection error: ${t.message}")
            }
        })
    }
    fun deleteMenu(id: Int) {
        _isLoading.value = true
        ApiConfig.getApiService().deleteFood(id)
            .enqueue(object : Callback<Void> {
                override fun onResponse(call: Call<Void?>, response: Response<Void?>) {
                    _isLoading.value = false
                    if (response.isSuccessful) {
                        _isDeleteSuccess.value = Event("Data deleted successfully")
                        viewModelScope.launch {
                            foodRepository.refreshFood()
                        }
                    } else {
                        _toastText.value = Event("Failed to delete data")
                    }
                }
                override fun onFailure(call: Call<Void?>, t: Throwable) {
                    _isLoading.value = false
                    _toastText.value = Event("Failed to delete data")
                }
            })
    }
    class Factory(private val repository: FoodRepository) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            if (modelClass.isAssignableFrom(MenuViewModel::class.java)) {
                return MenuViewModel(repository) as T
            }
            throw IllegalArgumentException("Unknown ViewModel class")
        }
    }
    fun refreshMenu() {
        foodRepository.getAllFood()
    }
}
