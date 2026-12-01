package com.alibaba.global.payment.sdk.front.repo;

import android.content.Context;
import androidx.p002lifecycle.C0250e0;
import androidx.p002lifecycle.LiveData;
import androidx.p002lifecycle.d0;
import androidx.p002lifecycle.f0;
import com.alibaba.arch.h;
import com.alibaba.arch.i;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.payment.sdk.model.e;
import com.alibaba.global.payment.sdk.repo.PaymentRepository;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.global.payment.AEPaymentBaseFragment2;
import java.util.Map;
import kotlin.c;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.f;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@SourceDebugExtension({"SMAP\nPaymentFrontRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PaymentFrontRepository.kt\ncom/alibaba/global/payment/sdk/front/repo/PaymentFrontRepository\n+ 2 KTX.kt\ncom/alibaba/kotlin/utils/KTXKt\n*L\n1#1,39:1\n28#2:40\n*S KotlinDebug\n*F\n+ 1 PaymentFrontRepository.kt\ncom/alibaba/global/payment/sdk/front/repo/PaymentFrontRepository\n*L\n35#1:40\n*E\n"})
public final class b extends PaymentRepository {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final C0250e0<i<e>> f11127e;

    public static final /* synthetic */ class a implements f0, f {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ PaymentFrontRepository$render$1$1 f11128a;

        public a(PaymentFrontRepository$render$1$1 paymentFrontRepository$render$1$1) {
            this.f11128a = paymentFrontRepository$render$1$1;
        }

        @NotNull
        public final c<?> b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1264448418") ? (c) iSurgeon.surgeon$dispatch("-1264448418", new Object[]{this}) : this.f11128a;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "190734149")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("190734149", new Object[]{this, obj})).booleanValue();
            }
            if ((obj instanceof f0) && (obj instanceof f)) {
                return kotlin.jvm.internal.i.a(b(), ((f) obj).b());
            }
            return false;
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1616084220") ? ((Integer) iSurgeon.surgeon$dispatch("1616084220", new Object[]{this})).intValue() : b().hashCode();
        }

        @Override // androidx.p002lifecycle.f0
        public final /* synthetic */ void onChanged(Object obj) {
            invoke(obj);
        }
    }

    public b(@Nullable Context context, @NotNull AEPaymentBaseFragment2.a aVar) {
        super(context, aVar, null);
        this.f11127e = new C0250e0<>();
    }

    public static l i(b bVar, JSONObject jSONObject, ek.f.d dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-405845548")) {
            return (l) iSurgeon.surgeon$dispatch("-405845548", new Object[]{bVar, jSONObject, dVar});
        }
        kotlin.jvm.internal.i.f(bVar, "this$0");
        bVar.f11127e.j(new i<>(h.f9324d, bVar.c().d(jSONObject)));
        return l.a;
    }

    /* JADX WARN: Type inference failed for: r5v1, types: [com.alibaba.global.payment.sdk.front.repo.PaymentFrontRepository$render$1$1] */
    @Override // com.alibaba.global.payment.sdk.repo.PaymentRepository
    public final LiveData d(Map map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1804091088")) {
            return (d0) iSurgeon.surgeon$dispatch("1804091088", new Object[]{this, map});
        }
        final d0 d0Var = new d0();
        C0250e0 c0250e0 = new C0250e0();
        c0250e0.m(map);
        d0Var.n(c0250e0, new a(new kv1.l<Map<String, ? extends String>, l>() { // from class: com.alibaba.global.payment.sdk.front.repo.PaymentFrontRepository$render$1$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Map<String, String>) obj);
                return l.a;
            }

            public final void invoke(Map<String, String> map2) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "1051630193")) {
                    iSurgeon2.surgeon$dispatch("1051630193", new Object[]{this, map2});
                } else {
                    d0Var.m(this.f11127e.d());
                }
            }
        }));
        return d0Var;
    }

    @NotNull
    public final LiveData<i<e>> j(@NotNull JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1608783279")) {
            return (LiveData) iSurgeon.surgeon$dispatch("-1608783279", new Object[]{this, jSONObject});
        }
        ek.e.a().c(new com.alibaba.global.payment.sdk.front.repo.a(this, jSONObject));
        return this.f11127e;
    }

    @NotNull
    public final i<e> k(@NotNull JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "503620775")) {
            return (i) iSurgeon.surgeon$dispatch("503620775", new Object[]{this, jSONObject});
        }
        i<e> iVar = new i<>(h.f9324d, c().d(jSONObject));
        this.f11127e.m(iVar);
        return iVar;
    }
}
