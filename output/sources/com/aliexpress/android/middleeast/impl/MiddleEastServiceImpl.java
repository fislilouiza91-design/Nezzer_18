package com.aliexpress.android.middleeast.impl;

import android.app.Application;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.middleeast.service.IMiddleEastService;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/aliexpress/android/middleeast/impl/MiddleEastServiceImpl;", "Lcom/aliexpress/android/middleeast/service/IMiddleEastService;", "<init>", "()V", "Landroid/app/Application;", "application", "Lkotlin/l;", "init", "(Landroid/app/Application;)V", "region-middleeast_release"}, k = 1, mv = {1, 4, 2})
public final class MiddleEastServiceImpl extends IMiddleEastService {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // com.alibaba.droid.ripper.c
    public void init(@Nullable Application application) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "967324814")) {
            iSurgeon.surgeon$dispatch("967324814", new Object[]{this, application});
        }
    }
}
