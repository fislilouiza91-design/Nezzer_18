package com.alibaba.global.payment.sdk.repo;

import android.content.Context;
import androidx.p002lifecycle.C0250e0;
import androidx.p002lifecycle.LiveData;
import com.alibaba.arch.h;
import com.alibaba.arch.i;
import com.alibaba.global.payment.sdk.model.e;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.global.payment.AEPaymentBaseFragment2;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a extends PaymentRepository {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public final byte[] f11134e;

    public a(@Nullable Context context, @NotNull AEPaymentBaseFragment2.a aVar, @Nullable byte[] bArr, @Nullable Map map) {
        super(context, aVar, map);
        this.f11134e = bArr;
    }

    @Override // com.alibaba.global.payment.sdk.repo.PaymentRepository
    @NotNull
    public final LiveData<i<e>> d(@NotNull Map<String, String> map) {
        i iVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-824692658")) {
            return (LiveData) iSurgeon.surgeon$dispatch("-824692658", new Object[]{this, map});
        }
        C0250e0 c0250e0 = new C0250e0();
        byte[] bArr = this.f11134e;
        if (bArr == null) {
            h hVar = h.f9324d;
            iVar = new i(h.a.a(null, null), null);
        } else {
            iVar = new i(h.f9324d, c().e(bArr));
        }
        c0250e0.m(iVar);
        return c0250e0;
    }
}
