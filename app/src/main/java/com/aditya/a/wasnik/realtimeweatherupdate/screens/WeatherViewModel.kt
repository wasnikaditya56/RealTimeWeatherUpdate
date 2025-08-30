package com.aditya.a.wasnik.realtimeweatherupdate.screens

import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.aditya.a.wasnik.realtimeweatherupdate.api.Constant
import com.aditya.a.wasnik.realtimeweatherupdate.api.NetworkResponse
import com.aditya.a.wasnik.realtimeweatherupdate.api.RetrofitInstance
import com.aditya.a.wasnik.realtimeweatherupdate.api.WeatherModel
import kotlinx.coroutines.launch

class WeatherViewModel :ViewModel() {

    private val weatherApi = RetrofitInstance.weatherApi
    private val _weatherResult = MutableLiveData<NetworkResponse<WeatherModel>>()
    val weatherResult : LiveData<NetworkResponse<WeatherModel>> = _weatherResult



    fun getData(city : String){
        _weatherResult.value = NetworkResponse.Loading
        viewModelScope.launch {
            try{
                val response = weatherApi.getWeather(Constant.apiKey,city)
                if(response.isSuccessful){
                    response.body()?.let {
                        _weatherResult.value = NetworkResponse.Success(it)
                    }
                }else{
                    _weatherResult.value = NetworkResponse.Error("Failed to load data")
                }
            }
            catch (e : Exception){
                Log.d("TAG", "getData: ${e.message}")
                _weatherResult.value = NetworkResponse.Error("Failed to load data")
            }

        }
    }

}