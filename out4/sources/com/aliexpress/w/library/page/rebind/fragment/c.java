package com.aliexpress.w.library.page.rebind.fragment;

import androidx.lifecycle.a1;
import androidx.lifecycle.v0;
import androidx.lifecycle.z0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.w.library.page.rebind.rep.RebindPhoneDataSource;
import com.aliexpress.w.library.page.rebind.rep.RebindPhoneRepository;
import com.aliexpress.w.library.page.rebind.vm.RebindVerifyViewModel;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class c implements z0.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public final /* synthetic */ v0 a(Class cls, i2.c cVar) {
        return a1.a(this, cls, cVar);
    }

    public final <T extends v0> T b(@NotNull Class<T> cls) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "138481202")) {
            return (T) iSurgeon.surgeon$dispatch("138481202", new Object[]{this, cls});
        }
        i.f(cls, "modelClass");
        return new RebindVerifyViewModel(new RebindPhoneRepository(new RebindPhoneDataSource()));
    }
}
