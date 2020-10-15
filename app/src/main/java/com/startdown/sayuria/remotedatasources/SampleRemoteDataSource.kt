package com.startdown.sayuria.remotedatasources

import com.startdown.sayuria.api.sample.SampleService
import com.startdown.sayuria.api.sample.SampleServiceProvider
import com.startdown.sayuria.datasources.SampleDataSource
import com.startdown.sayuria.models.sample.Sample
import com.startdown.sayuria.utils.CallBack
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response


public class SampleRemoteDataSource: SampleDataSource{

    companion object{
        private var instance : SampleRemoteDataSource? = null

        fun getInstance(): SampleRemoteDataSource? {
            if(instance == null)
                instance = SampleRemoteDataSource()

            return instance
        }
    }

    var sampleService = SampleServiceProvider.getInstance()

    override fun getSample(callback: CallBack<Sample?> ) {
        sampleService?.getSample()?.enqueue(object : Callback<Sample> {
            override fun onFailure(call: Call<Sample>, t: Throwable) {
                callback.onFailure(t.message)
            }

            override fun onResponse(call: Call<Sample>, response: Response<Sample>) {
                if(response.isSuccessful){
                    callback.onSuccess(response.body())
                }else{
                    callback.onFailure(response.message())
                }
            }

        })
    }


}