package com.aliexpress.android.order.ui;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.vh.ANCHolder;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import dt.a;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.Result;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003¨\u0006\u0004"}, d2 = {"Lcom/aliexpress/android/order/ui/OrderBaseFloorHolder;", "Ldt/a;", "T", "Lcom/aliexpress/anc/core/container/vh/ANCHolder;", "harness-order_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public abstract class OrderBaseFloorHolder<T extends dt.a> extends ANCHolder<T> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public abstract void S(@Nullable T t);

    @Override // com.aliexpress.anc.core.container.vh.ANCHolder
    public final void onBind(@Nullable T t) {
        Object obj;
        IGalaxyComponent data;
        String string;
        IGalaxyComponent data2;
        JSONObject fields;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-851763935")) {
            iSurgeon.surgeon$dispatch("-851763935", new Object[]{this, t});
            return;
        }
        String compName = null;
        try {
            m mVar = m.a;
            View view = ((RecyclerView.ViewHolder) this).itemView;
            kotlin.jvm.internal.i.e(view, "itemView");
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "426442738")) {
                string = (String) iSurgeon2.surgeon$dispatch("426442738", new Object[]{this, t});
            } else {
                jt.b bVar = t instanceof jt.b ? (jt.b) t : null;
                string = (bVar == null || (data2 = bVar.getData()) == null || (fields = data2.getFields()) == null) ? null : fields.getString("cornerMode");
            }
            mVar.a(view, string);
            S(t);
            obj = Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            obj = Result.constructor-impl(kotlin.g.a(th));
        }
        Throwable th2 = Result.exceptionOrNull-impl(obj);
        if (th2 != null) {
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "2059272837")) {
                iSurgeon3.surgeon$dispatch("2059272837", new Object[]{this, t, th2});
                return;
            }
            try {
                String simpleName = getClass().getSimpleName();
                jt.b bVar2 = t instanceof jt.b ? (jt.b) t : null;
                if (bVar2 != null && (data = bVar2.getData()) != null) {
                    compName = data.getCompName();
                }
                if (compName == null) {
                    compName = "unknown";
                }
                com.aliexpress.service.utils.l.c("OrderBaseFloorHolder", "bind floor failed: holder=" + simpleName + ", comp=" + compName + ", err=" + th2.getMessage(), new Object[0]);
                HashMap map = new HashMap();
                map.put("print", th2.toString());
                map.put("tag", simpleName + "_onBind_" + compName);
                ke.i.u("OrderJSONParseError", map);
                Result.constructor-impl(kotlin.l.a);
            } catch (Throwable th3) {
                Result.constructor-impl(kotlin.g.a(th3));
            }
        }
    }
}
