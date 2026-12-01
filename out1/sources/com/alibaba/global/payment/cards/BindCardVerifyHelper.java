package com.alibaba.global.payment.cards;

import android.os.Handler;
import android.os.Looper;
import com.alibaba.global.payment.ui.viewmodel.j;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.ktx.arch.AppKtKt;
import kotlin.Pair;
import kotlin.collections.i0;
import kotlin.e;
import kotlin.f;
import kotlin.jvm.internal.i;
import kv1.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class BindCardVerifyHelper {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public j f10990a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final e f10991b = AppKtKt.a(new kv1.a<Handler>() { // from class: com.alibaba.global.payment.cards.BindCardVerifyHelper$mainHandler$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final Handler m208invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1200671432") ? (Handler) iSurgeon.surgeon$dispatch("1200671432", new Object[]{this}) : new Handler(Looper.getMainLooper());
        }
    });

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final e f10992c = f.b(new kv1.a<BindCardVerifyViewModel>() { // from class: com.alibaba.global.payment.cards.BindCardVerifyHelper$resultViewModel$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        {
            super(0);
        }

        @NotNull
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final BindCardVerifyViewModel m209invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "734113887") ? (BindCardVerifyViewModel) iSurgeon.surgeon$dispatch("734113887", new Object[]{this}) : BindCardVerifyHelper.b(this.this$0);
        }
    });

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public String f10993d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public String f10994e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    public String f10995f;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [com.alibaba.global.payment.cards.BindCardVerifyHelper$inquiryBindResult$queryPayResultRunnable$1$1] */
    public static void a(BindCardVerifyHelper bindCardVerifyHelper, DTOBindCard dTOBindCard) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1178271755")) {
            iSurgeon.surgeon$dispatch("-1178271755", new Object[]{bindCardVerifyHelper, dTOBindCard});
            return;
        }
        i.f(bindCardVerifyHelper, "this$0");
        i.f(dTOBindCard, "$model");
        ISurgeon iSurgeon2 = $surgeonFlag;
        (InstrumentAPI.support(iSurgeon2, "-2030997433") ? (BindCardVerifyViewModel) iSurgeon2.surgeon$dispatch("-2030997433", new Object[]{bindCardVerifyHelper}) : (BindCardVerifyViewModel) bindCardVerifyHelper.f10992c.getValue()).c(i0.i(new Pair[]{new Pair("tempToken", bindCardVerifyHelper.f10993d), new Pair("bizScene", bindCardVerifyHelper.f10994e), new Pair("sessionId", bindCardVerifyHelper.f10995f), new Pair("transactionId", dTOBindCard.transactionId), new Pair("counter", dTOBindCard.counter)}), new l<com.alibaba.arch.i<? extends DTOBindCard>, kotlin.l>() { // from class: com.alibaba.global.payment.cards.BindCardVerifyHelper$inquiryBindResult$queryPayResultRunnable$1$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((com.alibaba.arch.i<? extends DTOBindCard>) obj);
                return kotlin.l.a;
            }

            public final void invoke(@NotNull com.alibaba.arch.i<? extends DTOBindCard> iVar) {
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "-1955235689")) {
                    iSurgeon3.surgeon$dispatch("-1955235689", new Object[]{this, iVar});
                } else {
                    i.f(iVar, "it");
                    BindCardVerifyHelper.c(this.this$0, iVar);
                }
            }
        });
    }

    public static final BindCardVerifyViewModel b(BindCardVerifyHelper bindCardVerifyHelper) {
        bindCardVerifyHelper.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1819290192") ? (BindCardVerifyViewModel) iSurgeon.surgeon$dispatch("1819290192", new Object[]{bindCardVerifyHelper}) : new BindCardVerifyViewModel();
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x00b5, code lost:
    
        if (r6.equals("DONE_SUCCESS") == false) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00be, code lost:
    
        if (r6.equals("DONE_FAILED_NOT_BLOCK") == false) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00c1, code lost:
    
        r0 = com.alibaba.global.payment.cards.BindCardVerifyHelper.$surgeonFlag;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00c9, code lost:
    
        if (com.alibaba.surgeon.instrument.InstrumentAPI.support(r0, "-927734891") == false) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00cb, code lost:
    
        r0.surgeon$dispatch("-927734891", new java.lang.Object[]{r13, r14});
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00d4, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00d5, code lost:
    
        r0 = r13.f10990a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00d7, code lost:
    
        if (r0 == null) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00d9, code lost:
    
        r0.b(r14.cardToken);
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00de, code lost:
    
        r13.f10990a = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00e0, code lost:
    
        return;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void c(com.alibaba.global.payment.cards.BindCardVerifyHelper r13, com.alibaba.arch.i r14) {
        /*
            Method dump skipped, instruction units count: 313
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.global.payment.cards.BindCardVerifyHelper.c(com.alibaba.global.payment.cards.BindCardVerifyHelper, com.alibaba.arch.i):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v3, types: [com.alibaba.global.payment.cards.BindCardVerifyHelper$startQueryBindResult$1] */
    public final void d(@Nullable String str, @Nullable String str2, @Nullable String str3, @NotNull j jVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "121272716")) {
            iSurgeon.surgeon$dispatch("121272716", new Object[]{this, str, str2, str3, jVar});
            return;
        }
        this.f10993d = str;
        this.f10994e = str2;
        this.f10995f = str3;
        this.f10990a = jVar;
        ISurgeon iSurgeon2 = $surgeonFlag;
        (InstrumentAPI.support(iSurgeon2, "-2030997433") ? (BindCardVerifyViewModel) iSurgeon2.surgeon$dispatch("-2030997433", new Object[]{this}) : (BindCardVerifyViewModel) this.f10992c.getValue()).a(i0.i(new Pair[]{new Pair("tempToken", this.f10993d), new Pair("bizScene", this.f10994e), new Pair("sessionId", this.f10995f)}), new l<com.alibaba.arch.i<? extends DTOBindCard>, kotlin.l>() { // from class: com.alibaba.global.payment.cards.BindCardVerifyHelper$startQueryBindResult$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((com.alibaba.arch.i<? extends DTOBindCard>) obj);
                return kotlin.l.a;
            }

            public final void invoke(@NotNull com.alibaba.arch.i<? extends DTOBindCard> iVar) {
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "-1615226995")) {
                    iSurgeon3.surgeon$dispatch("-1615226995", new Object[]{this, iVar});
                } else {
                    i.f(iVar, "it");
                    BindCardVerifyHelper.c(this.this$0, iVar);
                }
            }
        });
    }
}
