package com.aliexpress.android.aesearch.service.searchlist;

import com.alibaba.droid.ripper.c;
import com.aliexpress.adc.manifest.ManifestProperty;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.framework.base.AEBasicFragment;
import java.util.Map;
import kotlin.Metadata;
import nz.a;
import nz.b;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0003\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH&¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/aliexpress/android/aesearch/service/searchlist/ISearchListModuleService;", "Lcom/alibaba/droid/ripper/c;", "<init>", "()V", "Lcom/aliexpress/framework/base/AEBasicFragment;", "fragment", "Lnz/b;", ManifestProperty.FetchType.CONFIG, "Lnz/c;", "hostCallback", "Lnz/a;", "createBridge", "(Lcom/aliexpress/framework/base/AEBasicFragment;Lnz/b;Lnz/c;)Lnz/a;", InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, "buildInitialRequestParams", "(Lnz/b;)Ljava/util/Map;", "harness-ae-search-service_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public abstract class ISearchListModuleService extends c {
    @NotNull
    public abstract Map<String, String> buildInitialRequestParams(@NotNull b config);

    @NotNull
    public abstract a createBridge(@NotNull AEBasicFragment fragment, @NotNull b config, @NotNull nz.c hostCallback);
}
