package com.aliexpress.android.aesearch.service.recommend;

import android.app.Application;
import com.alibaba.droid.ripper.c;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.manifest.ManifestProperty;
import com.aliexpress.framework.base.AEBasicFragment;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import lz.a;
import lz.b;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ'\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH&¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/aliexpress/android/aesearch/service/recommend/ICommonRecommendModuleService;", "Lcom/alibaba/droid/ripper/c;", "<init>", "()V", "Landroid/app/Application;", "application", "Lkotlin/l;", "init", "(Landroid/app/Application;)V", "Lcom/aliexpress/framework/base/AEBasicFragment;", "fragment", "Llz/b;", ManifestProperty.FetchType.CONFIG, "Llz/c;", "hostCallback", "Llz/a;", "createBridge", "(Lcom/aliexpress/framework/base/AEBasicFragment;Llz/b;Llz/c;)Llz/a;", "harness-ae-search-service_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public abstract class ICommonRecommendModuleService extends c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public abstract a createBridge(@NotNull AEBasicFragment fragment, @NotNull b config, @NotNull lz.c hostCallback);

    public void init(@NotNull Application application) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "847736909")) {
            iSurgeon.surgeon$dispatch("847736909", new Object[]{this, application});
        } else {
            i.f(application, "application");
        }
    }
}
