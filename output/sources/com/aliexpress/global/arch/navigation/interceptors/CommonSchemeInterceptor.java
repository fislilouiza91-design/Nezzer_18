package com.aliexpress.global.arch.navigation.interceptors;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.taobao.windvane.webview.h;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.huawei.hms.support.api.entity.common.CommonConstant;
import com.huawei.hms.support.api.entity.core.CommonCode;
import gh0.a;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/aliexpress/global/arch/navigation/interceptors/CommonSchemeInterceptor;", "Lgh0/a;", "<init>", "()V", "module-navigation-enhance_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class CommonSchemeInterceptor implements a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // gh0.a
    public final boolean a(@NotNull Context context, @Nullable h hVar, @NotNull String url, @Nullable Uri uri) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-543623348")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-543623348", new Object[]{this, context, hVar, url, uri})).booleanValue();
        }
        i.f(context, "context");
        i.f(url, "url");
        String scheme = uri == null ? null : uri.getScheme();
        if (!"tel".equals(scheme) && !"mailto".equals(scheme) && !"market".equals(scheme) && !CommonCode.Resolution.HAS_RESOLUTION_FROM_APK.equals(scheme)) {
            return false;
        }
        try {
            context.startActivity(new Intent(CommonConstant.ACTION.HWID_SCHEME_URL, uri));
        } catch (Exception e12) {
            e12.printStackTrace();
        }
        return true;
    }
}
