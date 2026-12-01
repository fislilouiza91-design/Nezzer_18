package com.iap.ac.android.common.container.model;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import aq0.a0;
import com.iap.ac.android.common.container.constant.StartMethod;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class ContainerParams {
    public String appId;

    @Nullable
    public Bundle containerBundle;

    @Nullable
    public String postParams;

    @NonNull
    public StartMethod startMethod = StartMethod.GET;
    public String url;

    public ContainerParams(@NonNull String str) {
        this.url = str;
    }

    public static ContainerParams createForMniProgram(@NonNull String str) {
        ContainerParams containerParams = new ContainerParams("");
        containerParams.appId = str;
        return containerParams;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("ContainerParams{appId='");
        sb2.append(this.appId);
        sb2.append("', containerBundle=");
        sb2.append(this.containerBundle);
        sb2.append(", postParams='");
        sb2.append(this.postParams);
        sb2.append("', startMethod=");
        sb2.append(this.startMethod);
        sb2.append(", url='");
        return a0.b(sb2, this.url, "'}");
    }
}
