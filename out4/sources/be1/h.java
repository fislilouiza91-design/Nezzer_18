package be1;

import android.content.Context;
import androidx.lifecycle.e0;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.nav.Nav;
import com.aliexpress.w.library.page.home.bean.HomeHeaderBean;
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
@SourceDebugExtension({"SMAP\nPADBillViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PADBillViewModel.kt\ncom/aliexpress/w/library/page/home/component/pad2/PADBillViewModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,55:1\n1#2:56\n*E\n"})
public class h extends zd1.a implements com.aliexpress.w.library.page.home.component.action.e, com.aliexpress.w.library.page.home.component.action.b, com.aliexpress.w.library.page.home.component.action.c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public PADBillBean d;

    @NotNull
    public final e0<com.alibaba.arch.lifecycle.b<HomeHeaderBean>> e;

    @NotNull
    public final e0<com.alibaba.arch.lifecycle.b<yd1.c>> f;

    @NotNull
    public final e0<com.alibaba.arch.lifecycle.b<yd1.b>> g;

    public static final class a extends zd1.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // zd1.b
        public final zd1.a c(IDMComponent iDMComponent) {
            Object obj;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "316375683")) {
                return (h) iSurgeon.surgeon$dispatch("316375683", new Object[]{this, iDMComponent});
            }
            kotlin.jvm.internal.i.f(iDMComponent, "component");
            try {
                h hVar = new h(iDMComponent);
                JSONObject fields = iDMComponent.getFields();
                hVar.W0((PADBillBean) JSON.parseObject(fields != null ? fields.toJSONString() : null, PADBillBean.class));
                obj = Result.constructor-impl(hVar);
            } catch (Throwable th) {
                obj = Result.constructor-impl(kotlin.g.a(th));
            }
            return (h) (Result.isFailure-impl(obj) ? null : obj);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(@NotNull IDMComponent iDMComponent) {
        super(iDMComponent);
        kotlin.jvm.internal.i.f(iDMComponent, "data");
        this.e = new e0<>();
        this.f = new e0<>();
        this.g = new e0<>();
    }

    @Override // com.aliexpress.w.library.page.home.component.action.c
    public final e0 S() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1473910819") ? (e0) iSurgeon.surgeon$dispatch("-1473910819", new Object[]{this}) : this.f;
    }

    @Nullable
    public final PADBillBean T0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-611560167") ? (PADBillBean) iSurgeon.surgeon$dispatch("-611560167", new Object[]{this}) : this.d;
    }

    public boolean U0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "805620790")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("805620790", new Object[]{this})).booleanValue();
        }
        return false;
    }

    public void V0(@NotNull Context context, @NotNull com.aliexpress.w.library.page.base.d dVar, @NotNull PADBillLink pADBillLink, @Nullable Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "781765088")) {
            iSurgeon.surgeon$dispatch("781765088", new Object[]{this, context, dVar, pADBillLink, map});
            return;
        }
        kotlin.jvm.internal.i.f(dVar, "openContext");
        String page = dVar.b().getPage();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (map != null) {
            linkedHashMap.putAll(map);
        }
        kotlin.l lVar = kotlin.l.a;
        ke.i.F(page, "PaymentDue_ViewAll_click", linkedHashMap);
        Nav.d(context).z(pADBillLink.getLink());
    }

    public final void W0(@Nullable PADBillBean pADBillBean) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1454720063")) {
            iSurgeon.surgeon$dispatch("1454720063", new Object[]{this, pADBillBean});
        } else {
            this.d = pADBillBean;
        }
    }

    @Override // com.aliexpress.w.library.page.home.component.action.b
    public final e0 d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1638145618") ? (e0) iSurgeon.surgeon$dispatch("1638145618", new Object[]{this}) : this.g;
    }

    @Override // com.aliexpress.w.library.page.home.component.action.e
    public final e0 s() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-852558418") ? (e0) iSurgeon.surgeon$dispatch("-852558418", new Object[]{this}) : this.e;
    }
}
