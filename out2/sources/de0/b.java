package de0;

import android.util.Log;
import android.widget.FrameLayout;
import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.alibaba.aliexpress.android.search.core.header.mindbar.ahe.AHEViewCreator;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@SourceDebugExtension({"SMAP\nAncDetailRcmdRequester.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AncDetailRcmdRequester.kt\ncom/aliexpress/component/searchframework/rcmd/detail/AncDetailRcmdRequester\n+ 2 SearchFlowLog.kt\ncom/alibaba/aliexpress/android/search/util/log/SearchFlowLog\n*L\n1#1,125:1\n24#2,4:126\n*S KotlinDebug\n*F\n+ 1 AncDetailRcmdRequester.kt\ncom/aliexpress/component/searchframework/rcmd/detail/AncDetailRcmdRequester\n*L\n64#1:126,4\n*E\n"})
public final class b extends u9.a<de0.a, x9.a> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public final ke.f b;

    @NotNull
    public final l8.b c;

    @Nullable
    public d d;

    @SourceDebugExtension({"SMAP\nAncDetailRcmdRequester.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AncDetailRcmdRequester.kt\ncom/aliexpress/component/searchframework/rcmd/detail/AncDetailRcmdRequester$doSearchRequest$1\n+ 2 SearchFlowLog.kt\ncom/alibaba/aliexpress/android/search/util/log/SearchFlowLog\n*L\n1#1,125:1\n24#2,4:126\n*S KotlinDebug\n*F\n+ 1 AncDetailRcmdRequester.kt\ncom/aliexpress/component/searchframework/rcmd/detail/AncDetailRcmdRequester$doSearchRequest$1\n*L\n60#1:126,4\n*E\n"})
    public static final class a implements u9.b<x9.a> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ u9.b<x9.a> b;

        public a(u9.b<x9.a> bVar, boolean z) {
            this.b = bVar;
        }

        public final void b(@Nullable JSONObject jSONObject, boolean z, @Nullable String str, boolean z2) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2134039032")) {
                iSurgeon.surgeon$dispatch("-2134039032", new Object[]{this, jSONObject, Boolean.valueOf(z), str, Boolean.valueOf(z2)});
                return;
            }
            if (!tb.a.a.a()) {
                Log.isLoggable("SearchFlowLog", 2);
            }
            u9.a.h(b.this, jSONObject, this.b, z2, 4);
        }

        public final void c(w9.b bVar) {
            x9.a aVar = (x9.a) bVar;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1911046176")) {
                iSurgeon.surgeon$dispatch("-1911046176", new Object[]{this, aVar});
            } else {
                u9.b.a.c(this, aVar);
            }
        }

        public final void onFinish() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2041823345")) {
                iSurgeon.surgeon$dispatch("2041823345", new Object[]{this});
            } else {
                u9.b.a.b(this);
            }
        }
    }

    public b(@Nullable String str, @Nullable ke.f fVar, @NotNull l8.b bVar) {
        kotlin.jvm.internal.i.f(bVar, "searchViewAdapter");
        this.b = fVar;
        this.c = bVar;
        j(new de0.a(str == null ? "appJustForYouNew" : str));
        WeakReference weakReference = new WeakReference(fVar);
        de0.a aVarE = e();
        if (aVarE != null) {
            aVarE.m0(weakReference);
        }
        de0.a aVarE2 = e();
        if (aVarE2 != null) {
            aVarE2.l0(fVar != null ? fVar.getPage() : null);
        }
        de0.a aVarE3 = e();
        if (aVarE3 == null) {
            return;
        }
        ((ia.c) aVarE3).E = fVar != null ? fVar.getSPM_B() : null;
    }

    public final void c(@NotNull u9.b<x9.a> bVar, boolean z, boolean z2, boolean z3) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-142022308")) {
            iSurgeon.surgeon$dispatch("-142022308", new Object[]{this, bVar, Boolean.valueOf(z), Boolean.valueOf(z2), Boolean.valueOf(z3)});
            return;
        }
        kotlin.jvm.internal.i.f(bVar, "callBack");
        de0.a aVarE = e();
        if (aVarE != null) {
            aVarE.E(new a(bVar, z));
        }
        if (!tb.a.a.a()) {
            Log.isLoggable("SearchFlowLog", 2);
        }
        de0.a aVarE2 = e();
        if (aVarE2 != null) {
            aVarE2.e();
        }
    }

    public final void g(@Nullable JSONObject jSONObject, @NotNull u9.b<x9.a> bVar, boolean z, boolean z2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "134371252")) {
            iSurgeon.surgeon$dispatch("134371252", new Object[]{this, jSONObject, bVar, Boolean.valueOf(z), Boolean.valueOf(z2)});
            return;
        }
        kotlin.jvm.internal.i.f(bVar, "callBack");
        d dVarF = f();
        x9.a aVarH = dVarF != null ? dVarF.h(jSONObject) : null;
        if (aVarH != null) {
            aVarH.isSuccess();
        }
        if (aVarH != null) {
            aVarH.m(z2);
        }
        bVar.c(aVarH);
    }

    public final void i(@Nullable w9.b bVar, @NotNull u9.b<x9.a> bVar2, @Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1312811101")) {
            iSurgeon.surgeon$dispatch("1312811101", new Object[]{this, bVar, bVar2, str});
        } else {
            kotlin.jvm.internal.i.f(bVar2, "callBack");
        }
    }

    @Nullable
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public final d f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1741821379")) {
            return (d) iSurgeon.surgeon$dispatch("1741821379", new Object[]{this});
        }
        if (this.d == null) {
            l8.b bVar = this.c;
            kotlin.jvm.internal.i.f(bVar, "searchAdapter");
            this.d = new d(new fe0.a(bVar), this.b, e());
        }
        return this.d;
    }

    public final void l(@Nullable FrameLayout frameLayout, @Nullable AHETemplateItem aHETemplateItem, @Nullable JSONObject jSONObject, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-347027049")) {
            iSurgeon.surgeon$dispatch("-347027049", new Object[]{this, frameLayout, aHETemplateItem, jSONObject, Boolean.valueOf(z)});
            return;
        }
        if (frameLayout == null || aHETemplateItem == null || jSONObject == null) {
            return;
        }
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put(AHEWrapperView.DATA, jSONObject);
        jSONObject2.put("scenario", "appDetailStoreTopRecommend");
        if (!z) {
            jSONObject2.put("hideDsaMask", Boolean.TRUE);
        }
        AHEViewCreator.h(frameLayout.getContext(), frameLayout, aHETemplateItem, new AHEViewCreator(this.c.c()), jSONObject2);
    }
}
