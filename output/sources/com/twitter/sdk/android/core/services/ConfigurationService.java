package com.twitter.sdk.android.core.services;

import retrofit2.b;
import retrofit2.http.GET;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public interface ConfigurationService {
    @GET("/1.1/help/configuration.json")
    b<Object> configuration();
}
