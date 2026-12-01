package com.aliexpress.w.library.page.open.vm;

import android.content.Context;
import android.widget.Toast;
import androidx.credentials.d1;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.e0;
import androidx.lifecycle.v0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.common.apibase.exception.AeResultException;
import com.aliexpress.w.library.page.open.bean.OpenWalletData;
import com.aliexpress.w.library.page.open.rep.SimpleRepository;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import io.reactivex.internal.functions.Functions;
import java.util.Map;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class SimpleViewModel extends v0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final SimpleRepository a;

    @NotNull
    public final String b;

    @NotNull
    public final e0<Integer> c;

    @NotNull
    public final io.reactivex.disposables.a d;

    @NotNull
    public final e0<OpenWalletData> e;

    @NotNull
    public final e0 f;

    @NotNull
    public final e0<Boolean> g;

    @NotNull
    public final e0 h;

    @NotNull
    public final e0<a> i;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final String a;

        @NotNull
        public final String b;

        @Nullable
        public final Throwable c;

        @Nullable
        public final OpenWalletData.DialogData d;

        public a(@NotNull String str, @NotNull String str2, @Nullable Throwable th, @Nullable OpenWalletData.DialogData dialogData) {
            kotlin.jvm.internal.i.f(str, "code");
            this.a = str;
            this.b = str2;
            this.c = th;
            this.d = dialogData;
        }

        @NotNull
        public final String a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1485924809") ? (String) iSurgeon.surgeon$dispatch("1485924809", new Object[]{this}) : this.a;
        }

        @Nullable
        public final OpenWalletData.DialogData b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "98512889") ? (OpenWalletData.DialogData) iSurgeon.surgeon$dispatch("98512889", new Object[]{this}) : this.d;
        }

        @NotNull
        public final String c() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-2005207525") ? (String) iSurgeon.surgeon$dispatch("-2005207525", new Object[]{this}) : this.b;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-51779887")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-51779887", new Object[]{this, obj})).booleanValue();
            }
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return kotlin.jvm.internal.i.a(this.a, aVar.a) && kotlin.jvm.internal.i.a(this.b, aVar.b) && kotlin.jvm.internal.i.a(this.c, aVar.c) && kotlin.jvm.internal.i.a(this.d, aVar.d);
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1424515960")) {
                return ((Integer) iSurgeon.surgeon$dispatch("-1424515960", new Object[]{this})).intValue();
            }
            int iA = d1.a(this.a.hashCode() * 31, 31, this.b);
            Throwable th = this.c;
            int iHashCode = (iA + (th == null ? 0 : th.hashCode())) * 31;
            OpenWalletData.DialogData dialogData = this.d;
            return iHashCode + (dialogData != null ? dialogData.hashCode() : 0);
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-493500292")) {
                return (String) iSurgeon.surgeon$dispatch("-493500292", new Object[]{this});
            }
            return "ErrorState(code=" + this.a + ", msg=" + this.b + ", exception=" + this.c + ", dialogData=" + this.d + ')';
        }
    }

    public SimpleViewModel(@NotNull SimpleRepository simpleRepository) {
        kotlin.jvm.internal.i.f(simpleRepository, "mRepository");
        this.a = simpleRepository;
        this.b = "SimpleViewModel";
        this.c = new e0<>();
        this.d = new io.reactivex.disposables.a();
        e0<OpenWalletData> e0Var = new e0<>();
        this.e = e0Var;
        this.f = e0Var;
        e0<Boolean> e0Var2 = new e0<>();
        this.g = e0Var2;
        this.h = e0Var2;
        this.i = new e0<>();
    }

    public static void N0(SimpleViewModel$submit$1 simpleViewModel$submit$1, Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1857911678")) {
            iSurgeon.surgeon$dispatch("-1857911678", new Object[]{simpleViewModel$submit$1, obj});
        } else {
            simpleViewModel$submit$1.invoke(obj);
        }
    }

    public static void O0(SimpleViewModel$submit$2 simpleViewModel$submit$2, Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1419902175")) {
            iSurgeon.surgeon$dispatch("-1419902175", new Object[]{simpleViewModel$submit$2, obj});
        } else {
            simpleViewModel$submit$2.invoke(obj);
        }
    }

    public static void U0(SimpleViewModel simpleViewModel, String str, String str2, Throwable th, OpenWalletData.DialogData dialogData, int i) {
        if ((i & 4) != 0) {
            th = null;
        }
        if ((i & 8) != 0) {
            dialogData = null;
        }
        simpleViewModel.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "691602058")) {
            iSurgeon.surgeon$dispatch("691602058", new Object[]{simpleViewModel, str, str2, th, dialogData});
            return;
        }
        if (str2 == null) {
            str2 = com.aidc.immortal.a.a.getString(2131891225);
        }
        e0<a> e0Var = simpleViewModel.i;
        if (!e0Var.e()) {
            Toast.makeText((Context) com.aidc.immortal.a.a, (CharSequence) str2, 0).show();
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "405462305")) {
            str = (String) iSurgeon2.surgeon$dispatch("405462305", new Object[]{simpleViewModel, str, th});
        } else if (str == null || w.E(str)) {
            if (th instanceof AeResultException) {
                str = ((AeResultException) th).serverErrorCode;
                kotlin.jvm.internal.i.e(str, "akException.serverErrorCode");
            } else {
                str = "UNKNOWN_CODE";
            }
        }
        kotlin.jvm.internal.i.e(str2, "msg");
        e0Var.m(new a(str, str2, th, dialogData));
    }

    @NotNull
    public final e0<Integer> H0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1218093301") ? (e0) iSurgeon.surgeon$dispatch("1218093301", new Object[]{this}) : this.c;
    }

    @NotNull
    public final e0<a> P0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1587205156") ? (e0) iSurgeon.surgeon$dispatch("1587205156", new Object[]{this}) : this.i;
    }

    @NotNull
    public final LiveData<Boolean> S0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2116016910") ? (LiveData) iSurgeon.surgeon$dispatch("-2116016910", new Object[]{this}) : this.h;
    }

    @NotNull
    public final LiveData<OpenWalletData> T0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-740491816") ? (LiveData) iSurgeon.surgeon$dispatch("-740491816", new Object[]{this}) : this.f;
    }

    public final void V0(@NotNull Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1605489906")) {
            iSurgeon.surgeon$dispatch("1605489906", new Object[]{this, map});
            return;
        }
        kotlin.jvm.internal.i.f(map, "params");
        com.aliexpress.service.utils.l.a(this.b, ProtocolConst.KEY_SUBMIT, new Object[0]);
        this.g.m(Boolean.TRUE);
        uu1.l<com.alibaba.arch.i<OpenWalletData>> lVarD = this.a.d(map);
        uu1.r rVar = wu1.a.a;
        ar1.e.b(rVar);
        this.d.b(lVarD.g(rVar).i(new com.aliexpress.service.utils.g(new kv1.l<com.alibaba.arch.i<? extends OpenWalletData>, kotlin.l>() { // from class: com.aliexpress.w.library.page.open.vm.SimpleViewModel$submit$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((com.alibaba.arch.i<OpenWalletData>) obj);
                return kotlin.l.a;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public final void invoke(com.alibaba.arch.i<OpenWalletData> iVar) {
                String message;
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-1244434817")) {
                    iSurgeon2.surgeon$dispatch("-1244434817", new Object[]{this, iVar});
                    return;
                }
                this.this$0.g.m(Boolean.FALSE);
                boolean zA = iVar.a.a();
                com.alibaba.arch.h hVar = iVar.a;
                if (zA) {
                    this.this$0.H0().m(3);
                    SimpleViewModel simpleViewModel = this.this$0;
                    String str = hVar.b;
                    if (str == null) {
                        Throwable th = hVar.c;
                        message = th != null ? th.getMessage() : null;
                    } else {
                        message = str;
                    }
                    SimpleViewModel.U0(simpleViewModel, null, message, hVar.c, null, 8);
                    return;
                }
                if (kotlin.jvm.internal.i.a(hVar, com.alibaba.arch.h.d)) {
                    e0<OpenWalletData> e0Var = this.this$0.e;
                    Object obj = iVar.b;
                    e0Var.m(obj);
                    OpenWalletData openWalletData = (OpenWalletData) obj;
                    if (openWalletData == null || 2 != openWalletData.getStatus()) {
                        this.this$0.H0().m(0);
                    } else {
                        SimpleViewModel.U0(this.this$0, openWalletData != null ? openWalletData.getErrorCode() : null, openWalletData != null ? openWalletData.getMessage() : null, null, openWalletData != null ? openWalletData.getDialogData() : null, 4);
                        this.this$0.H0().m(3);
                    }
                }
            }
        }), new com.aliexpress.anc.core.container.a(new kv1.l<Throwable, kotlin.l>() { // from class: com.aliexpress.w.library.page.open.vm.SimpleViewModel$submit$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Throwable) obj);
                return kotlin.l.a;
            }

            public final void invoke(Throwable th) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "1865589498")) {
                    iSurgeon2.surgeon$dispatch("1865589498", new Object[]{this, th});
                } else {
                    this.this$0.H0().m(3);
                    SimpleViewModel.U0(this.this$0, null, th.getMessage(), th, null, 8);
                }
            }
        }), Functions.c));
    }

    public final void onCleared() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-525313550")) {
            iSurgeon.surgeon$dispatch("-525313550", new Object[]{this});
        } else {
            super.onCleared();
            this.d.d();
        }
    }
}
