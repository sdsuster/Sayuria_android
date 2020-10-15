package com.startdown.sayuria.api.base;

import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Path;

//JUST EXAMPLE
public interface BaseService<T> {
    String path = "path";

    @GET(path+"/{id}")
    Call<T> getById(@Path("id") Long id);

    @GET(path)
    Call<T> getAll();

}
