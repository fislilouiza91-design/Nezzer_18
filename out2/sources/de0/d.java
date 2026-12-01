package de0;

import android.util.Log;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@SourceDebugExtension({"SMAP\nAncDetailResultParser.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AncDetailResultParser.kt\ncom/aliexpress/component/searchframework/rcmd/detail/AncDetailResultParser\n+ 2 SearchFlowLog.kt\ncom/alibaba/aliexpress/android/search/util/log/SearchFlowLog\n*L\n1#1,38:1\n23#2,5:39\n*S KotlinDebug\n*F\n+ 1 AncDetailResultParser.kt\ncom/aliexpress/component/searchframework/rcmd/detail/AncDetailResultParser\n*L\n20#1:39,5\n*E\n"})
public final class d extends ga.a<x9.a> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public final ke.f d;

    @Nullable
    public final ia.c e;

    public d(@NotNull fe0.a aVar, @Nullable ke.f fVar, @Nullable ia.c cVar) {
        super(aVar);
        this.d = fVar;
        this.e = cVar;
    }

    public final w9.b e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1054506223")) {
            return (x9.a) iSurgeon.surgeon$dispatch("-1054506223", new Object[]{this});
        }
        x9.a aVar = new x9.a();
        ke.f fVar = this.d;
        aVar.setPageName(fVar != null ? fVar.getPage() : null);
        aVar.setDataSource(this.e);
        return aVar;
    }

    @Nullable
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public final x9.a h(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1135202186")) {
            return (x9.a) iSurgeon.surgeon$dispatch("1135202186", new Object[]{this, jSONObject});
        }
        if (!tb.a.a.a()) {
            Log.isLoggable("SearchFlowLog", 2);
        }
        return i(jSONObject);
    }

    @Nullable
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public final x9.a i(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1684279646")) {
            return (x9.a) iSurgeon.surgeon$dispatch("-1684279646", new Object[]{this, jSONObject});
        }
        x9.a aVarD = d();
        if (aVarD != null) {
            aVarD.setOriginData(jSONObject);
        }
        return d();
    }
}
