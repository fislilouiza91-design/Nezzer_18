package com.twitter.sdk.android.core.services;

import com.aliexpress.module.productdesc.service.pojo.Block;
import okhttp3.c0;
import retrofit2.b;
import retrofit2.http.Multipart;
import retrofit2.http.POST;
import retrofit2.http.Part;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public interface MediaService {
    @POST("https://upload.twitter.com/1.1/media/upload.json")
    @Multipart
    b<Object> upload(@Part(Block.BLOCK_TYPE_MEDIA) c0 c0Var, @Part("media_data") c0 c0Var2, @Part("additional_owners") c0 c0Var3);
}
