package com.alibaba.aliexpress.android.service;

import a9.f;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.utils.x;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Keep
public class ImageSearchServiceImpl extends IImageSearchService {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final String IMAGE_SEARCH_URL = "https://m.aliexpress.com/app/imagesearch/uploading.html";

    @Override // com.alibaba.droid.ripper.c
    public void init(Application application) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1407524462")) {
            iSurgeon.surgeon$dispatch("-1407524462", new Object[]{this, application});
        }
    }

    @Override // com.alibaba.aliexpress.android.service.IImageSearchService
    public void navigateToImageSearch(Context context, String str, long j10, int i10, boolean z10, @Nullable String str2, @Nullable String str3, @NonNull String str4, @Nullable String str5, boolean z11, @Nullable String str6, @Nullable String str7) {
        String str8 = str4;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "931776679")) {
            iSurgeon.surgeon$dispatch("931776679", new Object[]{this, context, str, Long.valueOf(j10), Integer.valueOf(i10), Boolean.valueOf(z10), str2, str3, str8, str5, Boolean.valueOf(z11), str6, str7});
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString("localpath", str);
        bundle.putLong("preloadKey", j10);
        bundle.putInt("orientation", i10);
        bundle.putBoolean("isCoinTask", z11);
        if (str6 != null) {
            bundle.putString("taskSceneId", str6);
        }
        if (str7 != null) {
            bundle.putString("taskInstanceId", str7);
        }
        if (str8 != null) {
            bundle.putString("osf", str8);
        }
        if (x.f(str3)) {
            if (str8 == null) {
                str8 = str3;
            }
            bundle.putString("cf", str8);
        }
        if (z11) {
            bundle.putString("cf", "coin_middle");
        }
        if (x.f(str5)) {
            bundle.putString("sourceFrom", str5);
        }
        if (str2 == null) {
            bundle.putString("upLoadType", z10 ? "takephoto" : "scanphoto");
        } else {
            bundle.putString("upLoadType", str2);
        }
        f.a(context, bundle, IMAGE_SEARCH_URL);
    }
}
