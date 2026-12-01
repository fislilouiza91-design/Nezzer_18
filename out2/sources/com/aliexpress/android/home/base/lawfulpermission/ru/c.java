package com.aliexpress.android.home.base.lawfulpermission.ru;

import androidx.lifecycle.d0;
import androidx.lifecycle.e0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static void a(d0 d0Var, Boolean bool) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1525880558")) {
            iSurgeon.surgeon$dispatch("1525880558", new Object[]{d0Var, bool});
        } else {
            if (bool == null) {
                return;
            }
            d0Var.m(bool);
        }
    }

    @NotNull
    public final e0<Boolean> b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "891811303")) {
            return (e0) iSurgeon.surgeon$dispatch("891811303", new Object[]{this});
        }
        d0 d0Var = new d0();
        d0Var.m(Boolean.FALSE);
        d0Var.n(DataModel.b.a().b(), new b(d0Var, 0));
        return d0Var;
    }

    public final void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1255511550")) {
            iSurgeon.surgeon$dispatch("-1255511550", new Object[]{this});
        } else {
            DataModel.b.a().d();
        }
    }
}
