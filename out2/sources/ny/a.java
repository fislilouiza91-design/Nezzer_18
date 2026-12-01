package ny;

import android.content.Context;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.recommend.module.commonwaterfall.repo.CommonRecommendCacheKey;
import kotlin.Result;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final C0170a b = new C0170a();

    @NotNull
    public final e a;

    /* JADX INFO: renamed from: ny.a$a, reason: collision with other inner class name */
    public static final class C0170a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final a a(@NotNull Context context) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-88563567") ? (a) iSurgeon.surgeon$dispatch("-88563567", new Object[]{this, context}) : new a(new e(context));
        }
    }

    public a(@NotNull e eVar) {
        this.a = eVar;
    }

    public final String a(oy.g gVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1403746545") ? (String) iSurgeon.surgeon$dispatch("-1403746545", new Object[]{this, gVar}) : CommonRecommendCacheKey.a.b(gVar.b(), gVar.d());
    }

    @Nullable
    public final JSONObject b(@NotNull oy.g gVar) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "172717226")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("172717226", new Object[]{this, gVar});
        }
        i.f(gVar, "request");
        String strB = this.a.b(a(gVar));
        if (strB == null) {
            return null;
        }
        if (strB.length() <= 0) {
            strB = null;
        }
        if (strB == null) {
            return null;
        }
        try {
            obj = Result.constructor-impl(JSON.parseObject(strB));
        } catch (Throwable th) {
            obj = Result.constructor-impl(kotlin.g.a(th));
        }
        return (JSONObject) (Result.isFailure-impl(obj) ? null : obj);
    }

    public final void c(@NotNull oy.g gVar, @NotNull JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1223143555")) {
            iSurgeon.surgeon$dispatch("-1223143555", new Object[]{this, gVar, jSONObject});
            return;
        }
        i.f(gVar, "request");
        String jSONString = JSON.toJSONString(jSONObject);
        if (jSONString.length() <= 3145728) {
            this.a.c(a(gVar), jSONString);
        }
    }
}
