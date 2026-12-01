package jq;

import android.content.Context;
import android.os.Handler;
import com.alibaba.fastjson.JSONObject;
import com.aliexpress.adc.manifest.model.ManifestModel;
import com.aliexpress.adc.monitor.g;
import com.aliexpress.adc.offlineresource.ResourceCacheInterceptor;
import com.aliexpress.adc.ui.base.BaseAdcAppFragment;
import com.aliexpress.adc.ui.model.bean.AdcAppInfoBean;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public interface c {
    void a(@NotNull BaseAdcAppFragment baseAdcAppFragment, @Nullable d dVar);

    @Nullable
    ManifestModel b();

    long c();

    @NotNull
    g d();

    void destroy();

    @Nullable
    AdcAppInfoBean e();

    @Nullable
    ResourceCacheInterceptor f();

    @Nullable
    JSONObject g();

    @Nullable
    Context getContext();

    @NotNull
    Handler getHandler();

    @Nullable
    cr.b h();

    @NotNull
    String i();

    boolean isDisposed();

    @NotNull
    e j();

    int k();
}
