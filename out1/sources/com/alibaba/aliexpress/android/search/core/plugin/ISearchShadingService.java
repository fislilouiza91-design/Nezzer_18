package com.alibaba.aliexpress.android.search.core.plugin;

import android.app.Application;
import com.alibaba.droid.ripper.c;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0014¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/alibaba/aliexpress/android/search/core/plugin/ISearchShadingService;", "Lcom/alibaba/droid/ripper/c;", "<init>", "()V", CodeInputView.EMPTY_TEXT, "params", "Lkotlin/l;", "updateShading", "(Ljava/lang/String;)V", "Landroid/app/Application;", "application", "init", "(Landroid/app/Application;)V", "module-search-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public class ISearchShadingService extends c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // com.alibaba.droid.ripper.c
    public void init(@NotNull Application application) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-196906543")) {
            iSurgeon.surgeon$dispatch("-196906543", new Object[]{this, application});
        } else {
            i.f(application, "application");
        }
    }

    public void updateShading(@NotNull String params) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "744127477")) {
            iSurgeon.surgeon$dispatch("744127477", new Object[]{this, params});
        } else {
            i.f(params, "params");
        }
    }
}
