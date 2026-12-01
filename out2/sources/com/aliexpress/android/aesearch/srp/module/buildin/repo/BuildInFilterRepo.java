package com.aliexpress.android.aesearch.srp.module.buildin.repo;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.WorkerThread;
import com.alibaba.aliexpress.gundam.ocean.exception.GdmBaseException;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.adapter.multitype.g;
import com.aliexpress.android.aesearch.srp.module.buildin.BuildInFilterModule$openWebView$1;
import com.aliexpress.android.aesearch.srp.module.buildin.repo.BuildInFilterRepo;
import com.aliexpress.module.cart.anc.biz.n;
import com.aliexpress.module.settings.x;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.i0;
import kotlin.collections.o;
import kotlin.collections.y;
import kotlin.e;
import kotlin.f;
import kotlin.jvm.internal.i;
import kotlin.text.d;
import kv1.a;
import kv1.l;
import m00.c;
import n00.b;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import z10.j;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class BuildInFilterRepo {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final Companion e = new Companion();
    public final ExecutorService a = Executors.newSingleThreadExecutor();

    @NotNull
    public final e b = f.b(new a<Handler>() { // from class: com.aliexpress.android.aesearch.srp.module.buildin.repo.BuildInFilterRepo$mainHandler$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final Handler m526invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "290342594") ? (Handler) iSurgeon.surgeon$dispatch("290342594", new Object[]{this}) : new Handler(Looper.getMainLooper());
        }
    });

    @Nullable
    public volatile String c;

    @Nullable
    public volatile b d;

    public static final class Companion {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final String a(@NotNull String str) throws NoSuchAlgorithmException {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1651054417")) {
                return (String) iSurgeon.surgeon$dispatch("1651054417", new Object[]{this, str});
            }
            i.f(str, "input");
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            byte[] bytes = str.getBytes(d.b);
            i.e(bytes, "this as java.lang.String).getBytes(charset)");
            byte[] bArrDigest = messageDigest.digest(bytes);
            i.e(bArrDigest, "bytes");
            return o.s(bArrDigest, new l<Byte, CharSequence>() { // from class: com.aliexpress.android.aesearch.srp.module.buildin.repo.BuildInFilterRepo$Companion$md5$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                @NotNull
                public final CharSequence invoke(byte b) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    return InstrumentAPI.support(iSurgeon2, "1662155662") ? (CharSequence) iSurgeon2.surgeon$dispatch("1662155662", new Object[]{this, Byte.valueOf(b)}) : String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(b)}, 1));
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    return invoke(((Number) obj).byteValue());
                }
            });
        }
    }

    public static void a(BuildInFilterModule$openWebView$1 buildInFilterModule$openWebView$1, b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-900267758")) {
            iSurgeon.surgeon$dispatch("-900267758", new Object[]{buildInFilterModule$openWebView$1, bVar});
        } else {
            buildInFilterModule$openWebView$1.invoke(bVar);
        }
    }

    public static void b(Map map, BuildInFilterRepo buildInFilterRepo, BuildInFilterModule$openWebView$1 buildInFilterModule$openWebView$1) throws NoSuchAlgorithmException {
        b bVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "154454264")) {
            iSurgeon.surgeon$dispatch("154454264", new Object[]{map, buildInFilterRepo, buildInFilterModule$openWebView$1});
            return;
        }
        i.f(map, "$params");
        i.f(buildInFilterRepo, "this$0");
        String strA = e.a(y.N(y.e0(map.entrySet(), new c()), "&", (String) null, (String) null, new l<Map.Entry<? extends String, ? extends String>, CharSequence>() { // from class: com.aliexpress.android.aesearch.srp.module.buildin.repo.BuildInFilterRepo$fetchFilterData$1$cacheKey$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @NotNull
            public final CharSequence invoke(@NotNull Map.Entry<String, String> entry) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "313553298")) {
                    return (CharSequence) iSurgeon2.surgeon$dispatch("313553298", new Object[]{this, entry});
                }
                i.f(entry, "it");
                return entry.getKey() + '=' + entry.getValue();
            }
        }, 30));
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1936675776")) {
            bVar = (b) iSurgeon2.surgeon$dispatch("-1936675776", new Object[]{buildInFilterRepo, strA});
        } else {
            bVar = i.a(buildInFilterRepo.c, strA) ? buildInFilterRepo.d : null;
        }
        if (bVar == null) {
            buildInFilterRepo.g(map, strA, false, buildInFilterModule$openWebView$1);
        } else {
            buildInFilterRepo.j().post(new g(buildInFilterModule$openWebView$1, bVar, 2));
            buildInFilterRepo.g(map, strA, true, buildInFilterModule$openWebView$1);
        }
    }

    public static void c(BuildInFilterModule$openWebView$1 buildInFilterModule$openWebView$1, b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "127621537")) {
            iSurgeon.surgeon$dispatch("127621537", new Object[]{buildInFilterModule$openWebView$1, bVar});
        } else {
            buildInFilterModule$openWebView$1.invoke(bVar);
        }
    }

    public static void d(BuildInFilterModule$openWebView$1 buildInFilterModule$openWebView$1, b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1747336596")) {
            iSurgeon.surgeon$dispatch("1747336596", new Object[]{buildInFilterModule$openWebView$1, bVar});
        } else {
            buildInFilterModule$openWebView$1.invoke(bVar);
        }
    }

    public static void e(BuildInFilterModule$openWebView$1 buildInFilterModule$openWebView$1, b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1723949229")) {
            iSurgeon.surgeon$dispatch("-1723949229", new Object[]{buildInFilterModule$openWebView$1, bVar});
        } else {
            buildInFilterModule$openWebView$1.invoke(bVar);
        }
    }

    public final JSONObject f(JSONObject jSONObject) {
        JSONObject jSONObject2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "85834498")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("85834498", new Object[]{this, jSONObject});
        }
        if (jSONObject == null) {
            return null;
        }
        JSONObject jSONObject3 = jSONObject.getJSONObject("body");
        if (jSONObject3 != null) {
            jSONObject = jSONObject3;
        }
        JSONObject jSONObject4 = new JSONObject();
        JSONObject jSONObject5 = jSONObject.getJSONObject("pageInfo");
        if (jSONObject5 != null) {
            jSONObject4.put("pageInfo", jSONObject5);
        }
        JSONObject jSONObject6 = jSONObject.getJSONObject("mods");
        if (jSONObject6 != null && (jSONObject2 = jSONObject6.getJSONObject("searchRefineFilters")) != null) {
            jSONObject4.put("searchRefineFilters", jSONObject2);
        }
        if (jSONObject4.isEmpty()) {
            return null;
        }
        return jSONObject4;
    }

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
    @WorkerThread
    public final void g(Map map, String str, boolean z, final BuildInFilterModule$openWebView$1 buildInFilterModule$openWebView$1) {
        Map mapI;
        Object obj;
        JSONObject jSONObject;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1995399994")) {
            iSurgeon.surgeon$dispatch("1995399994", new Object[]{this, map, str, Boolean.valueOf(z), buildInFilterModule$openWebView$1});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1213930704")) {
            mapI = (Map) iSurgeon2.surgeon$dispatch("-1213930704", new Object[]{this, map});
        } else {
            i.f(map, "params");
            j jVar = j.a;
            String strC = jVar.c(map);
            String strB = jVar.b(map);
            HashMap map2 = new HashMap();
            map2.putAll(jVar.a(strC));
            map2.putAll(map);
            map2.put("refine_conf", "1");
            map2.put("loadFilter", "true");
            map2.put("page", "0");
            String str2 = (String) map2.remove("n");
            if (str2 != null) {
                map2.put("pageSize", str2);
            }
            mapI = i0.i(new Pair[]{new Pair("appId", strB), new Pair("params", JSON.toJSONString(map2))});
        }
        try {
            m00.b bVar = new m00.b();
            for (Map.Entry entry : mapI.entrySet()) {
                bVar.putRequest((String) entry.getKey(), (String) entry.getValue());
            }
            Object objB = oc.b.a.a().b(bVar);
            if (objB instanceof JSONObject) {
                jSONObject = (JSONObject) objB;
            } else if (objB instanceof String) {
                try {
                    obj = Result.constructor-impl(JSON.parseObject((String) objB));
                } catch (Throwable th) {
                    obj = Result.constructor-impl(kotlin.g.a(th));
                }
                if (Result.isFailure-impl(obj)) {
                    obj = null;
                }
                jSONObject = (JSONObject) obj;
            } else {
                jSONObject = null;
            }
            final b bVar2 = new b(f(jSONObject));
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "-1899112863")) {
                iSurgeon3.surgeon$dispatch("-1899112863", new Object[]{this, str, bVar2});
            } else {
                this.c = str;
                this.d = bVar2;
            }
            j().post(new Runnable() { // from class: m00.a
                @Override // java.lang.Runnable
                public final void run() {
                    BuildInFilterRepo.a(buildInFilterModule$openWebView$1, bVar2);
                }
            });
        } catch (GdmBaseException unused) {
            if (z) {
                return;
            }
            b bVar3 = this.d;
            if (bVar3 == null) {
                bVar3 = new b(null);
            }
            j().post(new com.aliexpress.component.ahe.event.c(1, buildInFilterModule$openWebView$1, bVar3));
        } catch (Exception unused2) {
            if (z) {
                return;
            }
            b bVar4 = this.d;
            if (bVar4 == null) {
                bVar4 = new b(null);
            }
            j().post(new n(buildInFilterModule$openWebView$1, bVar4, 1));
        }
    }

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
    public final void h(@NotNull Map map, @NotNull BuildInFilterModule$openWebView$1 buildInFilterModule$openWebView$1) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1655725708")) {
            iSurgeon.surgeon$dispatch("-1655725708", new Object[]{this, map, buildInFilterModule$openWebView$1});
        } else {
            i.f(map, "params");
            this.a.execute(new x(1, buildInFilterModule$openWebView$1, map, this));
        }
    }

    @Nullable
    public final b i() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "76181280") ? (b) iSurgeon.surgeon$dispatch("76181280", new Object[]{this}) : this.d;
    }

    public final Handler j() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1380262870") ? (Handler) iSurgeon.surgeon$dispatch("-1380262870", new Object[]{this}) : (Handler) this.b.getValue();
    }
}
