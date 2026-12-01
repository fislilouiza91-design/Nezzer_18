package com.aliexpress.android.moduleaidetail.ui.event;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import androidx.lifecycle.x;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.moduleaidetail.ui.AIProductDetailFragment$initCartDataRefreshHandler$2;
import com.aliexpress.android.moduleaidetail.ui.AIProductDetailFragment$initCartDataRefreshHandler$3;
import com.aliexpress.android.moduleaidetail.ui.AIProductDetailFragment$initCartDataRefreshHandler$4;
import com.aliexpress.android.moduleaidetail.ui.c1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class f {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final c1 a;

    public f(@NotNull c1 c1Var) {
        this.a = c1Var;
    }

    public static void a(AIProductDetailFragment$initCartDataRefreshHandler$2 aIProductDetailFragment$initCartDataRefreshHandler$2, AIProductDetailFragment$initCartDataRefreshHandler$3 aIProductDetailFragment$initCartDataRefreshHandler$3, AIProductDetailFragment$initCartDataRefreshHandler$4 aIProductDetailFragment$initCartDataRefreshHandler$4, f fVar, JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1940981832")) {
            iSurgeon.surgeon$dispatch("-1940981832", new Object[]{aIProductDetailFragment$initCartDataRefreshHandler$2, aIProductDetailFragment$initCartDataRefreshHandler$3, aIProductDetailFragment$initCartDataRefreshHandler$4, fVar, jSONObject});
        } else {
            kotlin.jvm.internal.i.f(fVar, "this$0");
            fVar.a.a(r70.a.a.b((String) aIProductDetailFragment$initCartDataRefreshHandler$3.invoke(), jSONObject, (JSONObject) aIProductDetailFragment$initCartDataRefreshHandler$2.invoke(), ((Boolean) aIProductDetailFragment$initCartDataRefreshHandler$4.invoke()).booleanValue()));
        }
    }

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1890534584")) {
            iSurgeon.surgeon$dispatch("1890534584", new Object[]{this});
        }
    }

    public final void c(@NotNull x xVar, @NotNull LiveData liveData, @NotNull final AIProductDetailFragment$initCartDataRefreshHandler$2 aIProductDetailFragment$initCartDataRefreshHandler$2, @NotNull final AIProductDetailFragment$initCartDataRefreshHandler$3 aIProductDetailFragment$initCartDataRefreshHandler$3, @NotNull final AIProductDetailFragment$initCartDataRefreshHandler$4 aIProductDetailFragment$initCartDataRefreshHandler$4) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-248142402")) {
            iSurgeon.surgeon$dispatch("-248142402", new Object[]{this, xVar, liveData, aIProductDetailFragment$initCartDataRefreshHandler$2, aIProductDetailFragment$initCartDataRefreshHandler$3, aIProductDetailFragment$initCartDataRefreshHandler$4});
        } else {
            kotlin.jvm.internal.i.f(liveData, "cartDataLiveData");
            liveData.f(xVar, new f0() { // from class: com.aliexpress.android.moduleaidetail.ui.event.e
                public final void onChanged(Object obj) {
                    f.a(aIProductDetailFragment$initCartDataRefreshHandler$2, aIProductDetailFragment$initCartDataRefreshHandler$3, aIProductDetailFragment$initCartDataRefreshHandler$4, this, (JSONObject) obj);
                }
            });
        }
    }
}
