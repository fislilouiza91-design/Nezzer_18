package be1;

import android.content.Context;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.nav.Nav;
import com.aliexpress.w.library.page.home.bean.PADBillBean;
import com.aliexpress.w.library.page.home.bean.PADBillLink;
import com.taobao.android.ultron.common.model.IDMComponent;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@SourceDebugExtension({"SMAP\nPendingBillViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PendingBillViewModel.kt\ncom/aliexpress/w/library/page/home/component/pad2/PendingBillViewModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,38:1\n1#2:39\n*E\n"})
public final class r extends h {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public boolean h;

    public static final class a extends zd1.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // zd1.b
        public final zd1.a c(IDMComponent iDMComponent) {
            Object obj;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "884049992")) {
                return (r) iSurgeon.surgeon$dispatch("884049992", new Object[]{this, iDMComponent});
            }
            kotlin.jvm.internal.i.f(iDMComponent, "component");
            try {
                r rVar = new r(iDMComponent);
                rVar.h = true;
                JSONObject fields = iDMComponent.getFields();
                rVar.W0((PADBillBean) JSON.parseObject(fields != null ? fields.toJSONString() : null, PADBillBean.class));
                obj = Result.constructor-impl(rVar);
            } catch (Throwable th) {
                obj = Result.constructor-impl(kotlin.g.a(th));
            }
            return (r) (Result.isFailure-impl(obj) ? null : obj);
        }
    }

    @Override // be1.h
    public final boolean U0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1728044338") ? ((Boolean) iSurgeon.surgeon$dispatch("1728044338", new Object[]{this})).booleanValue() : this.h;
    }

    @Override // be1.h
    public final void V0(@NotNull Context context, @NotNull com.aliexpress.w.library.page.base.d dVar, @NotNull PADBillLink pADBillLink, @Nullable Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2126778332")) {
            iSurgeon.surgeon$dispatch("2126778332", new Object[]{this, context, dVar, pADBillLink, map});
            return;
        }
        kotlin.jvm.internal.i.f(dVar, "openContext");
        String page = dVar.b().getPage();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (map != null) {
            linkedHashMap.putAll(map);
        }
        kotlin.l lVar = kotlin.l.a;
        ke.i.F(page, "Pending_ViewAll_click", linkedHashMap);
        Nav.d(context).z(pADBillLink.getLink());
    }
}
