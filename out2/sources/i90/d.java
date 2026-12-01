package i90;

import android.content.Context;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.payment.ui.widgets.n0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.tracking.ui.floors.rcmd.RcmdProvider;
import com.aliexpress.service.task.task.BusinessResult;
import com.taobao.android.ultron.datamodel.imp.DMContext;
import hc.f;
import io.reactivex.internal.operators.observable.ObservableCreate;
import io.reactivex.internal.operators.observable.r;
import java.util.Map;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import uu1.l;
import uu1.m;
import yu1.h;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d implements a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final k90.b a;

    public d(@NotNull Context context) {
        this.a = new k90.b(new DMContext(true, context));
    }

    public static void b(l90.b bVar, final m mVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1739438939")) {
            iSurgeon.surgeon$dispatch("-1739438939", new Object[]{bVar, mVar});
            return;
        }
        if (bVar == null) {
            com.alibaba.global.verifysdk.base.c.a("miss request params", mVar);
            return;
        }
        j90.b bVar2 = new j90.b();
        for (Map.Entry<String, String> entry : bVar.a().entrySet()) {
            bVar2.putRequest(entry.getKey(), entry.getValue());
        }
        String strB = bVar.b();
        if (strB != null) {
            if (strB.length() <= 0) {
                strB = null;
            }
            if (strB != null) {
                bVar2.putRequest("trackingNumber", strB);
            }
        }
        f.e(1001).k(bVar2).h(new b61.b() { // from class: i90.c
            public final void onBusinessResult(BusinessResult businessResult) {
                d.c(mVar, businessResult);
            }
        }, true).f().u();
    }

    public static void c(m mVar, BusinessResult businessResult) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-547150722")) {
            iSurgeon.surgeon$dispatch("-547150722", new Object[]{mVar, businessResult});
            return;
        }
        if (businessResult == null || !businessResult.isSuccessful()) {
            if ((businessResult != null ? businessResult.getData() : null) instanceof Exception) {
                Object data = businessResult.getData();
                i.d(data, "null cannot be cast to non-null type java.lang.Exception{ kotlin.TypeAliasesKt.Exception }");
                mVar.tryOnError((Exception) data);
            }
        } else {
            JSONObject jSONObjectA = e.a.a(businessResult.getData());
            if (jSONObjectA != null) {
                mVar.onNext(jSONObjectA);
                mVar.onComplete();
                return;
            }
        }
        com.alibaba.global.verifysdk.base.c.a("unknown error", mVar);
    }

    public static l90.a d(d dVar, JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-161403565")) {
            return (l90.a) iSurgeon.surgeon$dispatch("-161403565", new Object[]{dVar, jSONObject});
        }
        i.f(dVar, "this$0");
        i.f(jSONObject, "it");
        return dVar.a.a(jSONObject);
    }

    @Override // i90.a
    public final void a(@NotNull RcmdProvider.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1367421537")) {
            iSurgeon.surgeon$dispatch("-1367421537", new Object[]{this, aVar});
        } else {
            this.a.b(aVar);
        }
    }

    @NotNull
    public final l<l90.a> e(@Nullable l90.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1752227927") ? (l) iSurgeon.surgeon$dispatch("1752227927", new Object[]{this, bVar}) : new r(new ObservableCreate(new n0(bVar)).k(cv1.a.b), new h() { // from class: i90.b
            public final Object apply(Object obj) {
                return d.d(this.a, (JSONObject) obj);
            }
        });
    }
}
