package com.alibaba.global.payment.googlepay;

import android.app.Activity;
import android.app.Fragment;
import android.app.FragmentTransaction;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.o;
import com.google.android.gms.common.i;
import com.google.android.gms.wallet.IsReadyToPayRequest;
import com.google.android.gms.wallet.PaymentData;
import com.google.android.gms.wallet.PaymentDataRequest;
import com.google.android.gms.wallet.c;
import com.google.android.gms.wallet.d;
import com.google.android.gms.wallet.f;
import com.google.android.gms.wallet.p;
import tj.e;
import tj.g;
import tj.h;
import xi1.a0;
import xi1.b0;
import xi1.q;
import xi1.r;
import xi1.s;
import xi1.x;
import xi1.z;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class GooglePayHelper {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Activity f11003a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public d f11004b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public a f11005c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f11006d;

    public static class GooglePayException extends Exception {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Nullable
        private Status mStatus;

        public GooglePayException(@Nullable Status status) {
            this.mStatus = status;
        }

        @Nullable
        public Status getStatus() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1840197300") ? (Status) iSurgeon.surgeon$dispatch("-1840197300", new Object[]{this}) : this.mStatus;
        }
    }

    public final void a(String str, h hVar) {
        Activity activity = this.f11003a;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1421540015")) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            if (com.google.android.gms.common.h.d.b(i.a, activity) != 0) {
                hVar.b(null);
                return;
            }
            IsReadyToPayRequest isReadyToPayRequestFromJson = IsReadyToPayRequest.fromJson(str);
            d dVar = this.f11004b;
            dVar.getClass();
            b0 b0VarB = dVar.b(0, new f(isReadyToPayRequestFromJson));
            e eVar = new e(hVar);
            b0VarB.getClass();
            z zVar = xi1.i.a;
            q qVar = new q(zVar, eVar);
            b0VarB.b.a(qVar);
            a0.i(activity).j(qVar);
            b0VarB.u();
            r rVar = new r(zVar, new tj.f(hVar));
            x xVar = b0VarB.b;
            xVar.a(rVar);
            a0.i(activity).j(rVar);
            b0VarB.u();
            s sVar = new s(zVar, new g(hVar));
            xVar.a(sVar);
            a0.i(activity).j(sVar);
            b0VarB.u();
        } catch (Exception e10) {
            e10.printStackTrace();
            hVar.b(e10);
        }
    }

    public final boolean b(int i10, int i11, @Nullable Intent intent) {
        PaymentData fromIntent;
        Status parcelableExtra;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1326191370")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1326191370", new Object[]{this, Integer.valueOf(i10), Integer.valueOf(i11), intent})).booleanValue();
        }
        if (i10 <= 0 || i10 != this.f11006d) {
            return false;
        }
        if (i11 == -1) {
            if (intent != null) {
                try {
                    fromIntent = PaymentData.getFromIntent(intent);
                } catch (Throwable th2) {
                    th2.printStackTrace();
                    fromIntent = null;
                }
            } else {
                fromIntent = null;
            }
            a aVar = this.f11005c;
            if (aVar != null) {
                if (fromIntent != null) {
                    aVar.c(fromIntent);
                } else {
                    aVar.b(null);
                }
            }
        } else if (i11 == 0) {
            a aVar2 = this.f11005c;
            if (aVar2 != null) {
                aVar2.a();
            }
        } else if (i11 == 1) {
            if (intent != null) {
                try {
                    int i12 = c.c;
                    parcelableExtra = intent.getParcelableExtra("com.google.android.gms.common.api.AutoResolveHelper.status");
                } catch (Throwable th3) {
                    th3.printStackTrace();
                    parcelableExtra = null;
                }
            } else {
                parcelableExtra = null;
            }
            a aVar3 = this.f11005c;
            if (aVar3 != null) {
                aVar3.b(new GooglePayException(parcelableExtra));
            }
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "479179460")) {
            iSurgeon2.surgeon$dispatch("479179460", new Object[]{this});
        } else {
            this.f11005c = null;
            this.f11006d = -1;
        }
        return true;
    }

    public final void c(String str, a aVar) {
        PaymentDataRequest paymentDataRequestFromJson;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2123376350")) {
            iSurgeon.surgeon$dispatch("2123376350", new Object[]{this, str, 10086, aVar});
            return;
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            paymentDataRequestFromJson = PaymentDataRequest.fromJson(str);
        } catch (Throwable unused) {
            paymentDataRequestFromJson = null;
        }
        Activity activity = this.f11003a;
        if (paymentDataRequestFromJson == null) {
            aVar.b(new Exception(activity.getResources().getString(2131890293)));
            return;
        }
        this.f11005c = aVar;
        this.f11006d = 10086;
        d dVar = this.f11004b;
        dVar.getClass();
        o.a aVarA = o.a();
        aVarA.a = new com.google.android.gms.wallet.g(paymentDataRequestFromJson);
        aVarA.c = new Feature[]{p.a};
        aVarA.b = true;
        b0 b0VarB = dVar.b(1, aVarA.a());
        int i10 = this.f11006d;
        int i11 = c.c;
        Runnable bVar = new c.b();
        int iIncrementAndGet = c.b.f.incrementAndGet();
        ((c.b) bVar).a = iIncrementAndGet;
        c.b.e.put(iIncrementAndGet, bVar);
        c.b.d.postDelayed(bVar, c.a);
        b0VarB.c(bVar);
        FragmentTransaction fragmentTransactionBeginTransaction = activity.getFragmentManager().beginTransaction();
        int i12 = ((c.b) bVar).a;
        int i13 = c.a.d;
        Bundle bundle = new Bundle();
        bundle.putInt("resolveCallId", i12);
        bundle.putInt("requestCode", i10);
        bundle.putLong("initializationElapsedRealtime", c.b);
        c.a aVar2 = new c.a();
        aVar2.setArguments(bundle);
        int i14 = ((c.b) bVar).a;
        StringBuilder sb2 = new StringBuilder(58);
        sb2.append("com.google.android.gms.wallet.AutoResolveHelper");
        sb2.append(i14);
        fragmentTransactionBeginTransaction.add((Fragment) aVar2, sb2.toString()).commit();
    }
}
