package com.startdown.sayuria.api.sample

import com.startdown.sayuria.api.APIConstant
import com.startdown.sayuria.models.sample.Sample
import retrofit2.Call
import retrofit2.http.GET
import retrofit2.http.Path


public interface SampleService {
    companion object{
        const val PATH = APIConstant.BASEPATH + "sample"
    }

    @GET(PATH)
    fun getSample(): Call<Sample>?


}