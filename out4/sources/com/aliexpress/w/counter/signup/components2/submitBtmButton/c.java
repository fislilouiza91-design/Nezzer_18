package com.aliexpress.w.counter.signup.components2.submitBtmButton;

import android.content.Context;
import android.content.Intent;
import androidx.lifecycle.e0;
import com.alibaba.fastjson.JSON;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.taffy.bus.EventStatus;
import com.aliexpress.service.nav.Nav;
import com.aliexpress.w.counter.signup.components.submitBtmButton.DTO4SubmitBtmButton;
import com.aliexpress.w.counter.signup.model.SubmitEvent;
import com.taobao.android.ultron.common.model.IDMComponent;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import vm.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@SourceDebugExtension({"SMAP\nSubmitButtonWithCheckVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SubmitButtonWithCheckVM.kt\ncom/aliexpress/w/counter/signup/components2/submitBtmButton/SubmitButtonWithCheckVM\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,99:1\n1855#2,2:100\n1855#2,2:102\n*S KotlinDebug\n*F\n+ 1 SubmitButtonWithCheckVM.kt\ncom/aliexpress/w/counter/signup/components2/submitBtmButton/SubmitButtonWithCheckVM\n*L\n74#1:100,2\n78#1:102,2\n*E\n"})
public final class c extends zd1.a implements ym.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public final DTO4SubmitBtmButton d;
    public boolean e;

    @NotNull
    public final ArrayList f;

    @NotNull
    public final e0<Intent> g;

    public static final class a extends zd1.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
            super("submit_btm_button");
        }

        @Override // zd1.b
        public final zd1.a c(IDMComponent iDMComponent) {
            Object obj;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1633060463")) {
                return (c) iSurgeon.surgeon$dispatch("-1633060463", new Object[]{this, iDMComponent});
            }
            i.f(iDMComponent, "component");
            try {
                obj = Result.constructor-impl((DTO4SubmitBtmButton) JSON.toJavaObject(iDMComponent.getFields(), DTO4SubmitBtmButton.class));
            } catch (Throwable th) {
                obj = Result.constructor-impl(g.a(th));
            }
            if (Result.isFailure-impl(obj)) {
                obj = null;
            }
            return new c(iDMComponent, (DTO4SubmitBtmButton) obj);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(@NotNull IDMComponent iDMComponent, @Nullable DTO4SubmitBtmButton dTO4SubmitBtmButton) {
        Boolean agreementChecked;
        super(iDMComponent);
        i.f(iDMComponent, "component");
        this.d = dTO4SubmitBtmButton;
        this.e = (dTO4SubmitBtmButton == null || (agreementChecked = dTO4SubmitBtmButton.getAgreementChecked()) == null) ? false : agreementChecked.booleanValue();
        this.f = new ArrayList();
        this.g = new e0<>();
    }

    public final boolean T0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1019144867") ? ((Boolean) iSurgeon.surgeon$dispatch("-1019144867", new Object[]{this})).booleanValue() : this.e;
    }

    @NotNull
    public final EventStatus U(@Nullable xm.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-469300874")) {
            return (EventStatus) iSurgeon.surgeon$dispatch("-469300874", new Object[]{this, aVar});
        }
        if (aVar != null) {
            if ("AuthCardPollingResultSuccess".equals(aVar.a)) {
                dispatch(new SubmitEvent("submit_btm_button", this));
            } else if ("AuthCardPollingResultFailed".equals(aVar.a)) {
                Object objA = aVar.a();
                Intent intent = objA instanceof Intent ? (Intent) objA : null;
                if (intent != null) {
                    this.g.m(intent);
                }
            }
        }
        return EventStatus.SUCCESS;
    }

    @NotNull
    public final e0<Intent> U0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-323379863") ? (e0) iSurgeon.surgeon$dispatch("-323379863", new Object[]{this}) : this.g;
    }

    @Nullable
    public final DTO4SubmitBtmButton V0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "182364824") ? (DTO4SubmitBtmButton) iSurgeon.surgeon$dispatch("182364824", new Object[]{this}) : this.d;
    }

    public final void W0(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "523597735")) {
            iSurgeon.surgeon$dispatch("523597735", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.e = z;
        }
    }

    public final void X0(@NotNull Context context, @NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1985291238")) {
            iSurgeon.surgeon$dispatch("-1985291238", new Object[]{this, context, str});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1924079167")) {
            iSurgeon2.surgeon$dispatch("1924079167", new Object[]{this});
        } else {
            ArrayList arrayList = this.f;
            arrayList.add(new vm.b("AuthCardPollingResultSuccess", this));
            arrayList.add(new vm.b("AuthCardPollingResultFailed", this));
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "1754739718")) {
                iSurgeon3.surgeon$dispatch("1754739718", new Object[]{this});
            } else {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    e.a().b((vm.b) it.next());
                }
            }
        }
        Nav.d(context).z(str);
    }
}
