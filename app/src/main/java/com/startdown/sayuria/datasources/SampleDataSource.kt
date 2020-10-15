package com.startdown.sayuria.datasources

import com.startdown.sayuria.models.sample.Sample
import com.startdown.sayuria.utils.CallBack

public interface SampleDataSource {
    fun getSample( callback: CallBack<Sample?>)
}