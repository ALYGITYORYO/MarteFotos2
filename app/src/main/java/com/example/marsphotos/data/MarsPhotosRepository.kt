package com.example.marsphotos.data
import com.example.marsphotos.model.MarsPhotoSerial
import com.example.marsphotos.network.MarsApi
import com.example.marsphotos.network.MarsApiService

interface MarsPhotosRepository {
    suspend fun getMarsPhotos(): List<MarsPhotoSerial>
}


class NetworkMarsPhotosRepository(
    private val marsApiService: MarsApiService
) : MarsPhotosRepository {
    //override suspend fun getMarsPhotos(): List<MarsPhotoSerial> {
        //return MarsApi.retrofitService.getPhotos()
        override suspend fun getMarsPhotos(): List<MarsPhotoSerial> = marsApiService.getPhotos()
    //}
    }