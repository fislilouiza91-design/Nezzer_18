package com.alibaba.aliexpress.android.search.core.refine.v2;

import androidx.fragment.app.FragmentActivity;
import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@SourceDebugExtension({"SMAP\nFilterViewManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FilterViewManager.kt\ncom/alibaba/aliexpress/android/search/core/refine/v2/FilterViewManager\n+ 2 SearchFlowLog.kt\ncom/alibaba/aliexpress/android/search/util/log/SearchFlowLog\n*L\n1#1,347:1\n23#2,5:348\n*S KotlinDebug\n*F\n+ 1 FilterViewManager.kt\ncom/alibaba/aliexpress/android/search/core/refine/v2/FilterViewManager\n*L\n233#1:348,5\n*E\n"})
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public a() {
        throw null;
    }

    public static final void a(a aVar, AHETemplateItem aHETemplateItem, JSONObject jSONObject, int i10) {
        aVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1852230302")) {
            iSurgeon.surgeon$dispatch("1852230302", new Object[]{aVar, aHETemplateItem, jSONObject, Integer.valueOf(i10)});
            return;
        }
        JSONArray jSONArray = jSONObject.getJSONArray("content");
        if ((jSONArray != null ? jSONArray.getJSONObject(i10) : null) != null) {
            throw null;
        }
        aVar.d();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1752518664")) {
            iSurgeon2.surgeon$dispatch("-1752518664", new Object[]{aVar, "template is empty"});
        } else {
            tb.a.f16105a.a();
        }
    }

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1249600342")) {
            iSurgeon.surgeon$dispatch("1249600342", new Object[]{this});
        } else {
            d();
        }
    }

    @Nullable
    public final FragmentActivity c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-726053938")) {
            return (FragmentActivity) iSurgeon.surgeon$dispatch("-726053938", new Object[]{this});
        }
        throw null;
    }

    public final void d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1258790156")) {
            iSurgeon.surgeon$dispatch("1258790156", new Object[]{this});
        }
    }
}
