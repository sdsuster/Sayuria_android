package com.startdown.sayuria.repositories

import com.startdown.sayuria.datasources.SampleDataSource
import com.startdown.sayuria.models.sample.Sample
import com.startdown.sayuria.remotedatasources.SampleRemoteDataSource
import com.startdown.sayuria.utils.CallBack

class SampleRepository: SampleDataSource {
    val sampleRemoteDataSource = SampleRemoteDataSource.getInstance();


    override fun getSample(callback: CallBack<Sample?>) {
        sampleRemoteDataSource?.getSample(callback);
    }


}