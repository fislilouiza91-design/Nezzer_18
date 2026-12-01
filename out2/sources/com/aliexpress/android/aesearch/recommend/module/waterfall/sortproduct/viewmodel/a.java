package com.aliexpress.android.aesearch.recommend.module.waterfall.sortproduct.viewmodel;

import androidx.credentials.d1;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.recommend.module.waterfall.sortproduct.SortProductModule$onResume$2;
import com.aliexpress.android.aesearch.recommend.module.waterfall.sortproduct.SortProductModule$onResume$3;
import com.aliexpress.android.aesearch.recommend.module.waterfall.sortproduct.repo.DaiCacheDataSource;
import com.aliexpress.android.aesearch.recommend.module.waterfall.sortproduct.types.SortProductState;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import fz.c;
import fz.d;
import fz.e;
import fz.f;
import gz.b;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.i;
import kv1.l;
import kv1.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final b a;

    @NotNull
    public final gz.a b;

    @Nullable
    public c c;
    public int e;
    public boolean f;
    public long g;
    public boolean h;

    @Nullable
    public JSONObject i;

    @NotNull
    public SortProductState d = SortProductState.IDLE;

    @NotNull
    public d j = new d(false, false, false);

    /* JADX INFO: renamed from: com.aliexpress.android.aesearch.recommend.module.waterfall.sortproduct.viewmodel.a$a, reason: collision with other inner class name */
    public static final class C0045a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final a a() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1802244436")) {
                return (a) iSurgeon.surgeon$dispatch("-1802244436", new Object[]{this});
            }
            DaiCacheDataSource daiCacheDataSource = new DaiCacheDataSource();
            return new a(new b(new com.aliexpress.android.aesearch.recommend.module.waterfall.sortproduct.repo.a(), daiCacheDataSource), new gz.a(daiCacheDataSource));
        }
    }

    public a(@NotNull b bVar, @NotNull gz.a aVar) {
        this.a = bVar;
        this.b = aVar;
    }

    public static final void a(a aVar, f fVar, List list, List list2, p pVar) {
        aVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2086584821")) {
            iSurgeon.surgeon$dispatch("-2086584821", new Object[]{aVar, fVar, list, list2, pVar});
            return;
        }
        aVar.d = SortProductState.IDLE;
        if (aVar.f) {
            return;
        }
        List<com.aliexpress.android.aesearch.common.floor.product.d> listA = aVar.a.a(fVar, list, list2, aVar.h);
        if (listA != null) {
            aVar.j(fVar.e(), fVar.b());
            pVar.invoke(listA, Boolean.FALSE);
            return;
        }
        if (fVar.d()) {
            aVar.j(fVar.e(), fVar.b());
        } else {
            aVar.h("result_not_success_" + fVar.b());
        }
        pVar.invoke(list, Boolean.FALSE);
    }

    public final boolean b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-395402882")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-395402882", new Object[]{this})).booleanValue();
        }
        return this.c != null;
    }

    public final void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1093590647")) {
            iSurgeon.surgeon$dispatch("-1093590647", new Object[]{this});
            return;
        }
        this.c = null;
        this.d = SortProductState.IDLE;
        this.e = 0;
        this.f = false;
        this.h = false;
        this.i = null;
        this.j = new d(false, false, false);
        this.b.a();
    }

    public final void d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-217185937")) {
            iSurgeon.surgeon$dispatch("-217185937", new Object[]{this});
        } else {
            this.c = null;
        }
    }

    public final void e(int i, @NotNull String str, @NotNull String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1851343469")) {
            iSurgeon.surgeon$dispatch("1851343469", new Object[]{this, str, str2, Integer.valueOf(i)});
            return;
        }
        i.f(str, "walleData");
        i.f(str2, "productId");
        this.c = new c(str, str2, i);
    }

    public final void f(@NotNull List list, int i, @NotNull String str, @NotNull String str2, @Nullable String str3, @NotNull String str4, @Nullable String str5, @NotNull SortProductModule$onResume$2 sortProductModule$onResume$2, @NotNull final SortProductModule$onResume$3 sortProductModule$onResume$3) {
        JSONObject jSONObject;
        boolean zBooleanValue = true;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-22609080")) {
            iSurgeon.surgeon$dispatch("-22609080", new Object[]{this, list, Integer.valueOf(i), str, str2, str3, str4, str5, sortProductModule$onResume$2, sortProductModule$onResume$3});
            return;
        }
        i.f(list, "floors");
        i.f(str4, "appVersion");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1478667472")) {
            zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("-1478667472", new Object[]{this})).booleanValue();
        } else {
            if (this.e > 3) {
                i("timeout limit exceeded");
            } else if (this.d == SortProductState.RUNNING) {
                i("already running");
            } else if (!b()) {
                i("no click data");
            }
            zBooleanValue = false;
        }
        if (zBooleanValue && (jSONObject = this.i) != null) {
            d dVar = this.j;
            if (!dVar.a()) {
                i("edgeConfig not enabled");
                d();
                return;
            }
            b bVar = this.a;
            if (!bVar.g()) {
                i("DAI not available");
                d();
                return;
            }
            final List listE = bVar.e(i, list, dVar.b());
            if (listE.size() < 2) {
                i("unexposed count < 2");
                d();
                return;
            }
            this.d = SortProductState.RUNNING;
            this.f = false;
            this.g = System.currentTimeMillis();
            if (dVar.c()) {
                sortProductModule$onResume$2.invoke(Integer.valueOf(listE.size()));
            }
            final List<fz.b> listB = this.h ? this.b.b() : EmptyList.INSTANCE;
            e eVarB = bVar.b(jSONObject, bVar.d(listE, listB), str, str2, str3, str4, str5);
            if (dVar.c()) {
                bVar.c(eVarB, new l<f, kotlin.l>() { // from class: com.aliexpress.android.aesearch.recommend.module.waterfall.sortproduct.viewmodel.SortProductViewModel$sortProduct$1
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(1);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((f) obj);
                        return kotlin.l.a;
                    }

                    public final void invoke(@NotNull f fVar) {
                        ISurgeon iSurgeon3 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon3, "2081644277")) {
                            iSurgeon3.surgeon$dispatch("2081644277", new Object[]{this, fVar});
                        } else {
                            i.f(fVar, "result");
                            a.a(this.this$0, fVar, listE, listB, sortProductModule$onResume$3);
                        }
                    }
                }, new l<String, kotlin.l>() { // from class: com.aliexpress.android.aesearch.recommend.module.waterfall.sortproduct.viewmodel.SortProductViewModel$sortProduct$2
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(1);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((String) obj);
                        return kotlin.l.a;
                    }

                    public final void invoke(@NotNull String str6) {
                        ISurgeon iSurgeon3 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon3, "1953596201")) {
                            iSurgeon3.surgeon$dispatch("1953596201", new Object[]{this, str6});
                            return;
                        }
                        i.f(str6, "msg");
                        this.this$0.h("compute_error_".concat(str6));
                        sortProductModule$onResume$3.invoke(listE, Boolean.FALSE);
                        this.this$0.d = SortProductState.IDLE;
                    }
                });
            } else {
                bVar.c(eVarB, new l<f, kotlin.l>() { // from class: com.aliexpress.android.aesearch.recommend.module.waterfall.sortproduct.viewmodel.SortProductViewModel$sortProduct$3
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    {
                        super(1);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((f) obj);
                        return kotlin.l.a;
                    }

                    public final void invoke(@NotNull f fVar) {
                        ISurgeon iSurgeon3 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon3, "-824029005")) {
                            iSurgeon3.surgeon$dispatch("-824029005", new Object[]{this, fVar});
                            return;
                        }
                        i.f(fVar, "result");
                        this.this$0.j(fVar.e(), fVar.b());
                        this.this$0.d = SortProductState.IDLE;
                    }
                }, new l<String, kotlin.l>() { // from class: com.aliexpress.android.aesearch.recommend.module.waterfall.sortproduct.viewmodel.SortProductViewModel$sortProduct$4
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    {
                        super(1);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((String) obj);
                        return kotlin.l.a;
                    }

                    public final void invoke(@NotNull String str6) {
                        ISurgeon iSurgeon3 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon3, "1976228455")) {
                            iSurgeon3.surgeon$dispatch("1976228455", new Object[]{this, str6});
                            return;
                        }
                        i.f(str6, "msg");
                        this.this$0.h("collect_error_".concat(str6));
                        this.this$0.d = SortProductState.IDLE;
                    }
                });
            }
            d();
        }
    }

    public final void g() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "654224425")) {
            iSurgeon.surgeon$dispatch("654224425", new Object[]{this});
        }
    }

    public final void h(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-784464513")) {
            iSurgeon.surgeon$dispatch("-784464513", new Object[]{this, str});
            return;
        }
        LinkedHashMap linkedHashMapD = ag0.i.d("msg", str, "costTime", String.valueOf(System.currentTimeMillis() - this.g));
        linkedHashMapD.put("deviceLevel", this.a.f());
        ke.i.t("Page_Home", "DaiCalculateError", linkedHashMapD);
    }

    public final void i(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1401453303")) {
            iSurgeon.surgeon$dispatch("-1401453303", new Object[]{this, str});
            return;
        }
        LinkedHashMap linkedHashMapC = d1.c("msg", str);
        linkedHashMapC.put("deviceLevel", this.a.f());
        ke.i.t("Page_Home", "DaiCalculateJump", linkedHashMapC);
    }

    public final void j(JSONObject jSONObject, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1982670604")) {
            iSurgeon.surgeon$dispatch("1982670604", new Object[]{this, str, jSONObject});
            return;
        }
        String strValueOf = String.valueOf(System.currentTimeMillis() - this.g);
        LinkedHashMap linkedHashMapC = d1.c("msg", str);
        String jSONString = jSONObject != null ? jSONObject.toJSONString() : null;
        if (jSONString == null) {
            jSONString = InitSecurityBridge.BLANK_STRING;
        }
        linkedHashMapC.put("trace", jSONString);
        linkedHashMapC.put("costTime", strValueOf);
        linkedHashMapC.put("deviceLevel", this.a.f());
        ke.i.t("Page_Home", "DaiCalculateSuccess", linkedHashMapC);
    }

    public final void k(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1481251591")) {
            iSurgeon.surgeon$dispatch("-1481251591", new Object[]{this, jSONObject});
            return;
        }
        JSONObject jSONObject2 = jSONObject != null ? jSONObject.getJSONObject("jarvisContext") : null;
        this.i = jSONObject2;
        d dVarH = this.a.h(jSONObject2);
        this.j = dVarH;
        this.h = dVarH.a();
    }
}
