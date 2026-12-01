package com.taobao.phenix.builder;

import com.taobao.phenix.loader.network.DefaultHttpLoader;
import com.taobao.phenix.loader.network.HttpLoader;
import com.taobao.tcommon.core.Preconditions;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class HttpLoaderBuilder implements Builder<HttpLoader> {
    public static final int DEFAULT_CONNECT_TIMEOUT = 15000;
    public static final int DEFAULT_READ_TIMEOUT = 10000;
    private Integer mConnectTimeout;
    private boolean mHaveBuilt;
    private HttpLoader mHttpLoader;
    private Integer mReadTimeout;

    public HttpLoaderBuilder connectTimeout(int i12) {
        Preconditions.checkState(!this.mHaveBuilt, "HttpLoaderBuilder has been built, not allow connectTimeout() now");
        this.mConnectTimeout = Integer.valueOf(i12);
        return this;
    }

    public HttpLoaderBuilder readTimeout(int i12) {
        Preconditions.checkState(!this.mHaveBuilt, "HttpLoaderBuilder has been built, not allow readTimeout() now");
        this.mReadTimeout = Integer.valueOf(i12);
        return this;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.taobao.phenix.builder.Builder
    public synchronized HttpLoader build() {
        if (this.mHaveBuilt) {
            return this.mHttpLoader;
        }
        this.mHaveBuilt = true;
        if (this.mHttpLoader == null) {
            this.mHttpLoader = new DefaultHttpLoader();
        }
        HttpLoader httpLoader = this.mHttpLoader;
        Integer num = this.mConnectTimeout;
        httpLoader.connectTimeout(num != null ? num.intValue() : DEFAULT_CONNECT_TIMEOUT);
        HttpLoader httpLoader2 = this.mHttpLoader;
        Integer num2 = this.mReadTimeout;
        httpLoader2.readTimeout(num2 != null ? num2.intValue() : 10000);
        return this.mHttpLoader;
    }

    @Override // com.taobao.phenix.builder.Builder
    public HttpLoaderBuilder with(HttpLoader httpLoader) {
        Preconditions.checkState(!this.mHaveBuilt, "HttpLoaderBuilder has been built, not allow with() now");
        this.mHttpLoader = httpLoader;
        return this;
    }
}
