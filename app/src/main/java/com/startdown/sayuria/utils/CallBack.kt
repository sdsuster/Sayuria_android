package com.startdown.sayuria.utils

public interface CallBack<T> {
    fun onSuccess(obj: T);
    fun onFailure(msg: String?);
}