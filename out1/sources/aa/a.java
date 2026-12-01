package aa;

import ca.h;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.component.monitor.requestmonitor.AERequestPerformanceModel;
import ec.l;
import gd0.e;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public final h f93a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final ea.a f94b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f95c = System.currentTimeMillis();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f96d = System.currentTimeMillis();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f97e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    public final String f98f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    public final String f99g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @Nullable
    public AERequestPerformanceModel f100h;

    public a(@Nullable h hVar, @Nullable ea.a aVar) {
        HashMap map;
        h.a aVar2;
        HashMap map2;
        this.f93a = hVar;
        this.f94b = aVar;
        this.f97e = true;
        ISurgeon iSurgeon = $surgeonFlag;
        String str = null;
        if (InstrumentAPI.support(iSurgeon, "-929296492")) {
        } else {
            if (i.a((hVar == null || (aVar2 = hVar.f4505a) == null) ? null : aVar2.f4694a, "mtop.relationrecommend.aliexpressrecommend.recommend")) {
                String str2 = (hVar == null || (map = hVar.f4506b) == null) ? null : (String) map.get("appId");
                if (str2 != null) {
                    this.f98f = str2;
                }
            }
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "826066766")) {
            iSurgeon2.surgeon$dispatch("826066766", new Object[]{this});
        } else {
            if (hVar != null && (map2 = hVar.f4506b) != null) {
                str = (String) map2.get("params");
            }
            String string = JSON.parseObject(str).getString("page");
            this.f99g = string;
            this.f97e = "1".equals(string);
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-400266039")) {
            iSurgeon3.surgeon$dispatch("-400266039", new Object[]{this});
        } else if (this.f97e && i.a(this.f98f, "999")) {
            e.a.a().p("ProductList", false);
        }
    }

    public final void a(@NotNull l lVar) {
        Object obj;
        HashMap map;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1344105686")) {
            iSurgeon.surgeon$dispatch("-1344105686", new Object[]{this, lVar});
            return;
        }
        i.f(lVar, "statisticData");
        try {
            h hVar = this.f93a;
            JSONObject object = JSON.parseObject((hVar == null || (map = hVar.f4506b) == null) ? null : (String) map.get("params"));
            if (object.containsKey("scenario")) {
                String string = object.getString("scenario");
                String str = lVar.f13161n;
                i.e(str, "statisticData.eagleEyeTraceId");
                AERequestPerformanceModel aERequestPerformanceModel = new AERequestPerformanceModel("AEXRecommend", str, System.currentTimeMillis() - this.f95c);
                aERequestPerformanceModel.setSubBiz(string);
                aERequestPerformanceModel.setCustomBizParams(e());
                e.a.a().f(aERequestPerformanceModel);
            }
            obj = Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th2) {
            obj = Result.constructor-impl(g.a(th2));
        }
        Throwable th3 = Result.exceptionOrNull-impl(obj);
        if (th3 != null) {
            th3.printStackTrace();
        }
    }

    public final void b(@NotNull l lVar) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-533788")) {
            iSurgeon.surgeon$dispatch("-533788", new Object[]{this, lVar});
            return;
        }
        i.f(lVar, "statisticData");
        try {
            boolean z10 = this.f97e;
            e eVar = e.a;
            if (z10) {
                eVar.a().a("ProductList", lVar);
                gd0.a aVarA = eVar.a();
                String str = lVar.f13161n;
                i.e(str, "statisticData.eagleEyeTraceId");
                aVarA.l("ProductList", str, e());
                this.f96d = System.currentTimeMillis();
            } else {
                String str2 = lVar.f13161n;
                i.e(str2, "statisticData.eagleEyeTraceId");
                AERequestPerformanceModel aERequestPerformanceModel = new AERequestPerformanceModel("ProductList", str2, System.currentTimeMillis() - this.f95c);
                aERequestPerformanceModel.setCustomBizParams(e());
                eVar.a().f(aERequestPerformanceModel);
            }
            obj = Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th2) {
            obj = Result.constructor-impl(g.a(th2));
        }
        Throwable th3 = Result.exceptionOrNull-impl(obj);
        if (th3 != null) {
            th3.printStackTrace();
        }
    }

    public final void c(@Nullable l lVar) {
        Object obj;
        kotlin.l lVarValueOf;
        List requestToChunkTimeList;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "205478076")) {
            iSurgeon.surgeon$dispatch("205478076", new Object[]{this, lVar});
            return;
        }
        if (lVar == null) {
            return;
        }
        try {
            boolean z10 = this.f97e;
            long j10 = this.f95c;
            if (z10) {
                e eVar = e.a;
                eVar.a().h("ProductList", System.currentTimeMillis() - j10, lVar);
                gd0.a aVarA = eVar.a();
                String str = lVar.f13161n;
                i.e(str, "statisticData.eagleEyeTraceId");
                aVarA.l("ProductList", str, e());
                this.f96d = System.currentTimeMillis();
                lVarValueOf = kotlin.l.a;
            } else {
                if (this.f100h == null) {
                    String str2 = lVar.f13161n;
                    i.e(str2, "statisticData.eagleEyeTraceId");
                    AERequestPerformanceModel aERequestPerformanceModel = new AERequestPerformanceModel("ProductList", str2, System.currentTimeMillis() - j10);
                    this.f100h = aERequestPerformanceModel;
                    aERequestPerformanceModel.setRequestToChunkTimeList(new ArrayList());
                }
                AERequestPerformanceModel aERequestPerformanceModel2 = this.f100h;
                lVarValueOf = (aERequestPerformanceModel2 == null || (requestToChunkTimeList = aERequestPerformanceModel2.getRequestToChunkTimeList()) == null) ? null : Boolean.valueOf(requestToChunkTimeList.add(Long.valueOf(System.currentTimeMillis() - j10)));
            }
            obj = Result.constructor-impl(lVarValueOf);
        } catch (Throwable th2) {
            obj = Result.constructor-impl(g.a(th2));
        }
        Throwable th3 = Result.exceptionOrNull-impl(obj);
        if (th3 != null) {
            th3.printStackTrace();
        }
    }

    @Nullable
    public final String d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "740945707") ? (String) iSurgeon.surgeon$dispatch("740945707", new Object[]{this}) : this.f99g;
    }

    public final Map<String, String> e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1290473160")) {
            return (Map) iSurgeon.surgeon$dispatch("-1290473160", new Object[]{this});
        }
        HashMap map = new HashMap();
        String str = this.f99g;
        if (str == null) {
            str = CodeInputView.EMPTY_TEXT;
        }
        map.put("page", str);
        return map;
    }

    @Nullable
    public final ea.a f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1126230009") ? (ea.a) iSurgeon.surgeon$dispatch("1126230009", new Object[]{this}) : this.f94b;
    }

    public final long g() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1790999686") ? ((Long) iSurgeon.surgeon$dispatch("-1790999686", new Object[]{this})).longValue() : this.f96d;
    }

    public final long h() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "110370771") ? ((Long) iSurgeon.surgeon$dispatch("110370771", new Object[]{this})).longValue() : this.f95c;
    }

    public final void i() {
        AERequestPerformanceModel aERequestPerformanceModel;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "872332899")) {
            iSurgeon.surgeon$dispatch("872332899", new Object[]{this});
        } else {
            if (this.f97e || (aERequestPerformanceModel = this.f100h) == null) {
                return;
            }
            aERequestPerformanceModel.setCustomBizParams(e());
            e.a.a().f(aERequestPerformanceModel);
        }
    }
}
