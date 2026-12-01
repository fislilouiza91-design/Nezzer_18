package dd1;

import android.content.Context;
import android.os.Bundle;
import androidx.lifecycle.e0;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.payment.sdk.pojo.RadioItem;
import com.alibaba.global.payment.sdk.util.q;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.w.counter.CounterActivity;
import com.aliexpress.w.counter.signup.model.AsyncRequestEvent;
import com.taobao.android.ultron.common.model.IDMComponent;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import dp0.h;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.i0;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlin.text.w;
import lt.d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b extends zd1.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final IDMComponent d;

    @Nullable
    public final RadioItem e;

    @Nullable
    public final String f;

    @NotNull
    public final e0<com.alibaba.arch.lifecycle.b<d>> g;

    public static final class a extends zd1.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // zd1.b
        public final zd1.a c(IDMComponent iDMComponent) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1241008881")) {
                return (b) iSurgeon.surgeon$dispatch("1241008881", new Object[]{this, iDMComponent});
            }
            i.f(iDMComponent, "component");
            return new b(iDMComponent);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(@NotNull IDMComponent iDMComponent) {
        Object obj;
        super(iDMComponent);
        i.f(iDMComponent, "component");
        this.d = iDMComponent;
        try {
            obj = Result.constructor-impl((RadioItem) JSON.parseObject(iDMComponent.getFields().toString(), RadioItem.class));
        } catch (Throwable th) {
            obj = Result.constructor-impl(g.a(th));
        }
        RadioItem radioItem = (RadioItem) (Result.isFailure-impl(obj) ? null : obj);
        if (radioItem != null && radioItem.getSelected()) {
            radioItem.setSelectedId(getData().getFields().getString(ProtocolConst.KEY_ID));
        }
        this.e = radioItem;
        JSONObject fields = this.d.getFields();
        this.f = fields != null ? fields.getString("redirectUrl") : null;
        this.g = new e0<>();
    }

    @Nullable
    public final RadioItem T0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-845278828") ? (RadioItem) iSurgeon.surgeon$dispatch("-845278828", new Object[]{this}) : this.e;
    }

    public final void U0(@NotNull Context context) {
        String str;
        Map<String, Object> mapC;
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1681162044")) {
            iSurgeon.surgeon$dispatch("-1681162044", new Object[]{this, context});
            return;
        }
        RadioItem radioItem = this.e;
        if (radioItem == null) {
            return;
        }
        JSONObject ut = radioItem.getUt();
        com.aliexpress.w.library.page.base.d dVarN0 = N0();
        q.c(ut, (String) null, i0.k(new Pair[]{new Pair(CounterActivity.KEY_PURCHASE_MODE, (dVarN0 == null || (mapC = dVarN0.c()) == null || (obj = mapC.get(CounterActivity.KEY_PURCHASE_MODE)) == null) ? null : obj.toString())}));
        if (!i.a(radioItem.getActionType(), "redirect") || (str = this.f) == null || !(!w.E(str))) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-958373053")) {
                iSurgeon2.surgeon$dispatch("-958373053", new Object[]{this});
                return;
            }
            IDMComponent iDMComponent = this.d;
            iDMComponent.record();
            iDMComponent.writeFields("selected", Boolean.TRUE);
            this.g.m(new com.alibaba.arch.lifecycle.b(this));
            dispatch(new AsyncRequestEvent("radio_item", this));
            return;
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        boolean zSupport = InstrumentAPI.support(iSurgeon3, "-1501362385");
        String str2 = this.f;
        if (zSupport) {
            iSurgeon3.surgeon$dispatch("-1501362385", new Object[]{this, context, str2});
            return;
        }
        h hVar = yj.a.e;
        if (hVar != null) {
            rh.g.a(hVar, context, str2, (Integer) null, (Bundle) null, 16);
        }
    }

    public final void V0(@Nullable Context context) {
        String helpIconUrl;
        h hVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1126016627")) {
            iSurgeon.surgeon$dispatch("-1126016627", new Object[]{this, context});
            return;
        }
        RadioItem radioItem = this.e;
        if (radioItem == null || (helpIconUrl = radioItem.getHelpIconUrl()) == null || context == null || (hVar = yj.a.e) == null) {
            return;
        }
        rh.g.a(hVar, context, helpIconUrl, (Integer) null, (Bundle) null, 16);
    }
}
