package com.aliexpress.android.aesearch.category.usecase;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.category.event.PopGravity;
import com.aliexpress.android.aesearch.category.module.content.CategoryEventEffectsImpl;
import com.aliexpress.android.aesearch.common.event.SearchEventBus;
import com.aliexpress.android.aesearch.srp.module.buildin.FilterSearchRapidProperty;
import com.aliexpress.android.placeorder.types.DialogData;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class CategoryEventCoordinator {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final SearchEventBus a;

    @NotNull
    public final kotlinx.coroutines.e0 b;

    @NotNull
    public final t0 c;

    @NotNull
    public final z0 d;

    @NotNull
    public final CategoryEventEffectsImpl e;

    @NotNull
    public final h0 f;

    public CategoryEventCoordinator(@NotNull SearchEventBus searchEventBus, @NotNull kotlinx.coroutines.e0 e0Var, @NotNull t0 t0Var, @NotNull z0 z0Var, @NotNull CategoryEventEffectsImpl categoryEventEffectsImpl) {
        kotlin.jvm.internal.i.f(searchEventBus, "bus");
        this.a = searchEventBus;
        this.b = e0Var;
        this.c = t0Var;
        this.d = z0Var;
        this.e = categoryEventEffectsImpl;
        this.f = new h0();
    }

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "390809118")) {
            iSurgeon.surgeon$dispatch("390809118", new Object[]{this});
        } else if (this.f.b()) {
            this.e.b();
        }
    }

    public final void b(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-940220656")) {
            iSurgeon.surgeon$dispatch("-940220656", new Object[]{this, jSONObject});
        } else {
            this.e.c(jSONObject);
        }
    }

    public final void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1474124055")) {
            iSurgeon.surgeon$dispatch("1474124055", new Object[]{this});
        } else {
            this.e.a();
        }
    }

    public final void d(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1669141388")) {
            iSurgeon.surgeon$dispatch("1669141388", new Object[]{this, jSONObject});
            return;
        }
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        xw.a aVar = InstrumentAPI.support(iSurgeon2, "-814229547") ? (xw.a) iSurgeon2.surgeon$dispatch("-814229547", new Object[]{this, jSONObject}) : new xw.a(jSONObject.getString("filterType"), jSONObject.getJSONObject("appUrlParams"), jSONObject, jSONObject.containsKey("vehicle"));
        CategoryEventEffectsImpl categoryEventEffectsImpl = this.e;
        categoryEventEffectsImpl.a();
        f1 f1VarA = this.c.a(aVar);
        if (f1VarA instanceof f1.b) {
            categoryEventEffectsImpl.d(((f1.b) f1VarA).a());
        } else if (f1VarA instanceof f1.a) {
            f1.a aVar2 = (f1.a) f1VarA;
            categoryEventEffectsImpl.e(aVar2.a(), aVar2.b());
        }
    }

    public final void e(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1950157324")) {
            iSurgeon.surgeon$dispatch("-1950157324", new Object[]{this, jSONObject});
            return;
        }
        String string = jSONObject != null ? jSONObject.getString(DialogData.ActionBtn.ACTION_URL) : null;
        if (string == null || kotlin.text.w.E(string)) {
            return;
        }
        this.e.h(string);
    }

    public final void f(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-124693576")) {
            iSurgeon.surgeon$dispatch("-124693576", new Object[]{this, jSONObject});
        } else {
            this.e.i(jSONObject);
        }
    }

    public final void g(@Nullable JSONObject jSONObject) {
        String string;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "13980597")) {
            iSurgeon.surgeon$dispatch("13980597", new Object[]{this, jSONObject});
            return;
        }
        String str = null;
        if (jSONObject != null && (string = jSONObject.getString(DialogData.ActionBtn.ACTION_URL)) != null && !kotlin.text.w.E(string)) {
            str = string;
        }
        this.e.g(str);
    }

    public final void h(@Nullable JSONObject jSONObject) {
        xw.d dVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "708087405")) {
            iSurgeon.surgeon$dispatch("708087405", new Object[]{this, jSONObject});
            return;
        }
        if (jSONObject == null || !this.f.c()) {
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "682754453")) {
            dVar = (xw.d) iSurgeon2.surgeon$dispatch("682754453", new Object[]{this, jSONObject});
        } else {
            JSONObject jSONObject2 = jSONObject.getJSONObject(AHEWrapperView.TEMPLATE);
            String string = jSONObject2 != null ? jSONObject2.getString("name") : null;
            String str = InitSecurityBridge.BLANK_STRING;
            if (string == null && (string = jSONObject.getString("templateName")) == null) {
                string = InitSecurityBridge.BLANK_STRING;
            }
            String string2 = jSONObject2 != null ? jSONObject2.getString("templateUrl") : null;
            if (string2 == null) {
                string2 = InitSecurityBridge.BLANK_STRING;
            }
            String string3 = jSONObject2 != null ? jSONObject2.getString("version") : null;
            if (string3 != null) {
                str = string3;
            }
            dVar = new xw.d(string, string2, str, jSONObject.getJSONObject(AHEWrapperView.DATA), PopGravity.INSTANCE.a(jSONObject.getString("gravity")));
        }
        this.e.j(dVar);
    }

    public final void i(@NotNull xw.f fVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-640307858")) {
            iSurgeon.surgeon$dispatch("-640307858", new Object[]{this, fVar});
        } else {
            this.e.f(fVar.b(), this.d.a(fVar));
        }
    }

    public final void j() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "495510490")) {
            iSurgeon.surgeon$dispatch("495510490", new Object[]{this});
            return;
        }
        kv1.l<xw.f, kotlin.l> lVar = new kv1.l<xw.f, kotlin.l>() { // from class: com.aliexpress.android.aesearch.category.usecase.CategoryEventCoordinator$register$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((xw.f) obj);
                return kotlin.l.a;
            }

            public final void invoke(@Nullable xw.f fVar) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "1714581241")) {
                    iSurgeon2.surgeon$dispatch("1714581241", new Object[]{this, fVar});
                } else if (fVar != null) {
                    this.this$0.i(fVar);
                }
            }
        };
        SearchEventBus searchEventBus = this.a;
        kotlinx.coroutines.e0 e0Var = this.b;
        searchEventBus.e("category_tab_click", this, e0Var, lVar);
        searchEventBus.e("category_filter_show_panel", this, e0Var, new kv1.l<JSONObject, kotlin.l>() { // from class: com.aliexpress.android.aesearch.category.usecase.CategoryEventCoordinator$register$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((JSONObject) obj);
                return kotlin.l.a;
            }

            public final void invoke(@Nullable JSONObject jSONObject) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "1778771474")) {
                    iSurgeon2.surgeon$dispatch("1778771474", new Object[]{this, jSONObject});
                } else {
                    this.this$0.f(jSONObject);
                }
            }
        });
        searchEventBus.e(FilterSearchRapidProperty.ACTION_REFRESH, this, e0Var, new kv1.l<JSONObject, kotlin.l>() { // from class: com.aliexpress.android.aesearch.category.usecase.CategoryEventCoordinator$register$3
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((JSONObject) obj);
                return kotlin.l.a;
            }

            public final void invoke(@Nullable JSONObject jSONObject) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "78030995")) {
                    iSurgeon2.surgeon$dispatch("78030995", new Object[]{this, jSONObject});
                } else {
                    this.this$0.d(jSONObject);
                }
            }
        });
        searchEventBus.d(FilterSearchRapidProperty.ACTION_CLOSE, this, e0Var, new kv1.a<kotlin.l>() { // from class: com.aliexpress.android.aesearch.category.usecase.CategoryEventCoordinator$register$4
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m359invoke();
                return kotlin.l.a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m359invoke() {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-384652452")) {
                    iSurgeon2.surgeon$dispatch("-384652452", new Object[]{this});
                } else {
                    this.this$0.c();
                }
            }
        });
        searchEventBus.e(FilterSearchRapidProperty.ACTION_JUMP_LINK, this, e0Var, new kv1.l<JSONObject, kotlin.l>() { // from class: com.aliexpress.android.aesearch.category.usecase.CategoryEventCoordinator$register$5
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((JSONObject) obj);
                return kotlin.l.a;
            }

            public final void invoke(@Nullable JSONObject jSONObject) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "971517333")) {
                    iSurgeon2.surgeon$dispatch("971517333", new Object[]{this, jSONObject});
                } else {
                    this.this$0.e(jSONObject);
                }
            }
        });
        searchEventBus.e("refreshWhenNextPageAppear", this, e0Var, new kv1.l<JSONObject, kotlin.l>() { // from class: com.aliexpress.android.aesearch.category.usecase.CategoryEventCoordinator$register$6
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((JSONObject) obj);
                return kotlin.l.a;
            }

            public final void invoke(@Nullable JSONObject jSONObject) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-729223146")) {
                    iSurgeon2.surgeon$dispatch("-729223146", new Object[]{this, jSONObject});
                } else {
                    this.this$0.g(jSONObject);
                }
            }
        });
        searchEventBus.e("search_show_pop_window", this, e0Var, new kv1.l<JSONObject, kotlin.l>() { // from class: com.aliexpress.android.aesearch.category.usecase.CategoryEventCoordinator$register$7
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((JSONObject) obj);
                return kotlin.l.a;
            }

            public final void invoke(@Nullable JSONObject jSONObject) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "1865003671")) {
                    iSurgeon2.surgeon$dispatch("1865003671", new Object[]{this, jSONObject});
                } else {
                    this.this$0.h(jSONObject);
                }
            }
        });
        searchEventBus.d("search_close_pop_window", this, e0Var, new kv1.a<kotlin.l>() { // from class: com.aliexpress.android.aesearch.category.usecase.CategoryEventCoordinator$register$8
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m360invoke();
                return kotlin.l.a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m360invoke() {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "131678424")) {
                    iSurgeon2.surgeon$dispatch("131678424", new Object[]{this});
                } else {
                    this.this$0.a();
                }
            }
        });
        searchEventBus.e("search_dsa_refresh_list", this, e0Var, new kv1.l<JSONObject, kotlin.l>() { // from class: com.aliexpress.android.aesearch.category.usecase.CategoryEventCoordinator$register$9
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((JSONObject) obj);
                return kotlin.l.a;
            }

            public final void invoke(@Nullable JSONObject jSONObject) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-1536477287")) {
                    iSurgeon2.surgeon$dispatch("-1536477287", new Object[]{this, jSONObject});
                } else {
                    this.this$0.b(jSONObject);
                }
            }
        });
    }

    public final void k() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "99619233")) {
            iSurgeon.surgeon$dispatch("99619233", new Object[]{this});
        } else {
            this.a.h(this);
        }
    }
}
