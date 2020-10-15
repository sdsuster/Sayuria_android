package com.startdown.sayuria.api.sample

import com.startdown.sayuria.api.base.BaseAPI


class SampleServiceProvider{

    private constructor(){}

    companion object {
        private var instance : SampleService? = null

        fun getInstance(): SampleService? {

            if(instance == null)

                instance = BaseAPI.getInstance()?.create(SampleService::class.java)

            return instance
        }

    }
}