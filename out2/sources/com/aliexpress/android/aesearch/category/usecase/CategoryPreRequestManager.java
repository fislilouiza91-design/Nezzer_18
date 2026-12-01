package com.aliexpress.android.aesearch.category.usecase;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class CategoryPreRequestManager {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a h = new a();

    @NotNull
    public static final kotlin.e<CategoryPreRequestManager> i = kotlin.f.b(new kv1.a<CategoryPreRequestManager>() { // from class: com.aliexpress.android.aesearch.category.usecase.CategoryPreRequestManager$Companion$INSTANCE$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final CategoryPreRequestManager m363invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1283874362") ? (CategoryPreRequestManager) iSurgeon.surgeon$dispatch("1283874362", new Object[]{this}) : new CategoryPreRequestManager(0);
        }
    });

    @NotNull
    public final gx.a a;

    @NotNull
    public final b1 b;

    @NotNull
    public final j c;
    public volatile boolean d;

    @NotNull
    public final ConcurrentHashMap<String, n0> e;

    @NotNull
    public final ConcurrentHashMap<String, n0> f;
    public final ConcurrentHashMap.KeySetView<String, Boolean> g;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final CategoryPreRequestManager a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "958461156") ? (CategoryPreRequestManager) iSurgeon.surgeon$dispatch("958461156", new Object[]{this}) : (CategoryPreRequestManager) CategoryPreRequestManager.i.getValue();
        }
    }

    public CategoryPreRequestManager() {
        this(0);
    }

    public static final void a(CategoryPreRequestManager categoryPreRequestManager, String str, JSONObject jSONObject, JSONObject jSONObject2) {
        categoryPreRequestManager.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1718582123")) {
            iSurgeon.surgeon$dispatch("-1718582123", new Object[]{categoryPreRequestManager, str, jSONObject, jSONObject2, 4});
        } else {
            categoryPreRequestManager.e.put(str, new n0(jSONObject, jSONObject2, 4));
        }
    }

    public static final void b(CategoryPreRequestManager categoryPreRequestManager, String str, String str2, JSONObject jSONObject, JSONObject jSONObject2) {
        categoryPreRequestManager.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1986888141")) {
            iSurgeon.surgeon$dispatch("-1986888141", new Object[]{categoryPreRequestManager, str, str2, jSONObject, jSONObject2});
            return;
        }
        j jVar = categoryPreRequestManager.c;
        String strA = jVar.a(jSONObject);
        gx.a aVar = categoryPreRequestManager.a;
        if (strA != null && strA.length() != 0) {
            aVar.f(str, str2, strA);
        }
        String strB = jVar.b(jSONObject2);
        if (strB == null || strB.length() == 0) {
            return;
        }
        aVar.g(str2, strB);
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00a6  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [com.aliexpress.android.aesearch.category.usecase.CategoryPreRequestManager$startPreloadRequest$1] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void c() {
        boolean zBooleanValue;
        boolean zBooleanValue2;
        Object obj;
        Object obj2;
        ISurgeon iSurgeon = $surgeonFlag;
        boolean zSupport = InstrumentAPI.support(iSurgeon, "-762376354");
        final String str = "Page_Category";
        final String str2 = InitSecurityBridge.BLANK_STRING;
        if (zSupport) {
            iSurgeon.surgeon$dispatch("-762376354", new Object[]{this, "Page_Category", InitSecurityBridge.BLANK_STRING});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "401680973")) {
            zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("401680973", new Object[]{this, "Page_Category"})).booleanValue();
        } else {
            zBooleanValue = this.d || (this.e.containsKey("Page_Category") || this.g.contains("Page_Category"));
        }
        if (zBooleanValue) {
            return;
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-590925912")) {
            zBooleanValue2 = ((Boolean) iSurgeon3.surgeon$dispatch("-590925912", new Object[]{this, "Page_Category", InitSecurityBridge.BLANK_STRING})).booleanValue();
        } else {
            gx.a aVar = this.a;
            String strD = aVar.d("Page_Category", InitSecurityBridge.BLANK_STRING);
            if (strD == null || strD.length() == 0) {
                zBooleanValue2 = false;
            } else {
                try {
                    obj = Result.constructor-impl(JSON.parseObject(strD));
                } catch (Throwable th) {
                    obj = Result.constructor-impl(kotlin.g.a(th));
                }
                JSONObject jSONObject = null;
                if (Result.isFailure-impl(obj)) {
                    obj = null;
                }
                JSONObject jSONObject2 = (JSONObject) obj;
                if (jSONObject2 == null) {
                    zBooleanValue2 = false;
                } else {
                    String strE = aVar.e(InitSecurityBridge.BLANK_STRING);
                    if (strE != null) {
                        try {
                            obj2 = Result.constructor-impl(JSON.parseObject(strE));
                        } catch (Throwable th2) {
                            obj2 = Result.constructor-impl(kotlin.g.a(th2));
                        }
                        jSONObject = (JSONObject) (Result.isFailure-impl(obj2) ? null : obj2);
                    }
                    this.f.put("Page_Category", new n0(jSONObject2, jSONObject, 2));
                    zBooleanValue2 = true;
                }
            }
        }
        if (zBooleanValue2) {
            return;
        }
        ISurgeon iSurgeon4 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon4, "1343993090")) {
            iSurgeon4.surgeon$dispatch("1343993090", new Object[]{this, "Page_Category", InitSecurityBridge.BLANK_STRING});
        } else {
            this.g.add("Page_Category");
            this.b.c(new kv1.p<JSONObject, JSONObject, kotlin.l>() { // from class: com.aliexpress.android.aesearch.category.usecase.CategoryPreRequestManager$startPreloadRequest$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj3, Object obj4) {
                    invoke((JSONObject) obj3, (JSONObject) obj4);
                    return kotlin.l.a;
                }

                public final void invoke(@Nullable JSONObject jSONObject3, @Nullable JSONObject jSONObject4) {
                    ISurgeon iSurgeon5 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon5, "-1977127669")) {
                        iSurgeon5.surgeon$dispatch("-1977127669", new Object[]{this, jSONObject3, jSONObject4});
                        return;
                    }
                    this.this$0.g.remove(str);
                    if (jSONObject3 == null) {
                        return;
                    }
                    CategoryPreRequestManager.b(this.this$0, str, str2, jSONObject3, jSONObject4);
                    if (this.this$0.d) {
                        return;
                    }
                    CategoryPreRequestManager.a(this.this$0, str, jSONObject3, jSONObject4);
                }
            });
        }
    }

    public final void d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1058377148")) {
            iSurgeon.surgeon$dispatch("1058377148", new Object[]{this});
        } else {
            this.d = true;
        }
    }

    @Nullable
    public final n0 e(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1545870754")) {
            return (n0) iSurgeon.surgeon$dispatch("-1545870754", new Object[]{this, str});
        }
        kotlin.jvm.internal.i.f(str, "pageKey");
        return this.e.get(str);
    }

    @Nullable
    public final n0 f(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-540052160")) {
            return (n0) iSurgeon.surgeon$dispatch("-540052160", new Object[]{this, str});
        }
        kotlin.jvm.internal.i.f(str, "pageKey");
        return this.f.remove(str);
    }

    @Nullable
    public final n0 g(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "861317514")) {
            return (n0) iSurgeon.surgeon$dispatch("861317514", new Object[]{this, str});
        }
        kotlin.jvm.internal.i.f(str, "pageKey");
        return this.e.remove(str);
    }

    public CategoryPreRequestManager(int i2) {
        gx.a aVar = new gx.a(0);
        b1 b1Var = new b1();
        j jVar = new j();
        this.a = aVar;
        this.b = b1Var;
        this.c = jVar;
        this.e = new ConcurrentHashMap<>();
        this.f = new ConcurrentHashMap<>();
        this.g = ConcurrentHashMap.newKeySet();
    }
}
