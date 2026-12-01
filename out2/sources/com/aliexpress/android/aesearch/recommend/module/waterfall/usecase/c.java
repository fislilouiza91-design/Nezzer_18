package com.aliexpress.android.aesearch.recommend.module.waterfall.usecase;

import bz.h;
import bz.j;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.payment.cards.d;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.SecExceptionCode;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.EmptyList;
import kotlin.collections.i0;
import kotlin.collections.y;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a i = new a();

    @NotNull
    public final az.a a;

    @NotNull
    public final h b;

    @Nullable
    public final kx.b c;

    @NotNull
    public final vx.a d;

    @NotNull
    public final sx.a e;

    @NotNull
    public final String f;

    @NotNull
    public final String g;
    public boolean h;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final c a(@NotNull String str, @Nullable kx.b bVar, @NotNull String str2, @NotNull String str3) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "231394662")) {
                return (c) iSurgeon.surgeon$dispatch("231394662", new Object[]{this, str, "recommendThemeTab", bVar, str2, str3});
            }
            i.f(str2, "pageName");
            i.f(str3, "scenario");
            return new c(new h(str.equals("recommendThemeTab") ? new j() : new bz.b()), bVar, str2, str3, 25);
        }
    }

    public interface b {
        void a(@NotNull hz.c cVar);
    }

    public c() {
        this(null, null, null, null, SecExceptionCode.SEC_ERROR_INIT_PLUGIN_UPDATED_ERROR);
    }

    /* JADX WARN: Code duplicated, block: B:29:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:31:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:34:0x012b  */
    /* JADX WARN: Code duplicated, block: B:35:0x012c A[Catch: Exception -> 0x0137, TryCatch #0 {Exception -> 0x0137, blocks: (B:32:0x011f, B:36:0x012f, B:35:0x012c), top: B:58:0x011f }] */
    /* JADX WARN: Code duplicated, block: B:46:0x016f  */
    /* JADX WARN: Code duplicated, block: B:48:0x0177  */
    /* JADX WARN: Code duplicated, block: B:52:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:54:0x01db  */
    /* JADX WARN: Instruction removed from duplicated block: B:31:0x00fd, please report this as an issue */
    public static void a(c cVar, b bVar, JSONObject jSONObject, String str, int i2, String str2) {
        qx.a aVar;
        JSONArray jSONArray;
        String str3;
        hz.c cVar2;
        fy.a aVarF;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1834442032")) {
            iSurgeon.surgeon$dispatch("1834442032", new Object[]{cVar, bVar, jSONObject, str, Integer.valueOf(i2), str2});
            return;
        }
        i.f(cVar, "this$0");
        i.f(str, "traceId");
        ISurgeon iSurgeon2 = $surgeonFlag;
        boolean zSupport = InstrumentAPI.support(iSurgeon2, "1645093461");
        qx.a aVar2 = qx.a.a;
        String str4 = cVar.g;
        String str5 = cVar.f;
        if (!zSupport) {
            if (jSONObject == null) {
                if (str2.length() > 0) {
                    str3 = "code = " + i2 + " , msg = " + str2;
                } else {
                    str3 = "originData is null";
                }
                aVar2.a(str5, "10000", str3, i0.i(new Pair[]{new Pair("traceId", str), new Pair("scenario", str4)}));
            } else {
                JSONObject jSONObject2 = jSONObject.getJSONObject("mods");
                JSONObject jSONObject3 = jSONObject.getJSONObject("pageInfo");
                JSONArray jSONArray2 = jSONObject.getJSONArray("templates");
                aVar = aVar2;
                aVar.d(str5, cVar.e.e(jSONObject, jSONObject2, jSONObject3, jSONArray2 != null ? y.i0(jSONArray2) : null, (jSONObject2 == null || (jSONArray = jSONObject2.getJSONArray("listItems")) == null) ? null : y.i0(jSONArray), str, cVar.g));
            }
            if (jSONObject != null) {
                if (ky.b.a.b()) {
                    System.out.println((Object) (ky.b.a("RcmdUseCase") + ": " + "networkCallback success: traceId=".concat(str)));
                }
                try {
                    hz.c cVarC = cVar.a.c(jSONObject);
                    aVarF = cVarC.f();
                    if (aVarF == null) {
                        aVarF.l(str);
                    }
                    cVar.e(cVarC);
                    cVar2 = cVar.b(cVarC);
                } catch (Exception e) {
                    String message = e.getMessage();
                    if (message == null) {
                        message = "unknown parse error";
                    }
                    aVar.a(str5, "30001", message, d.a("scenario", str4));
                    EmptyList emptyList = EmptyList.INSTANCE;
                    String message2 = e.getMessage();
                    if (message2 == null) {
                        message2 = "parse exception";
                    }
                    cVar2 = new hz.c((List) emptyList, (List) emptyList, (fy.a) null, new hz.b(-1, message2), false, false, SecExceptionCode.SEC_ERROR_INIT_LOAD_INTERFACE_NOT_EXISTED);
                }
            } else {
                if (ky.b.a.b()) {
                    ky.b.a("RcmdUseCase");
                }
                EmptyList emptyList2 = EmptyList.INSTANCE;
                cVar2 = new hz.c((List) emptyList2, (List) emptyList2, (fy.a) null, new hz.b(-3, "network error: code=" + i2 + ", msg=" + str2), false, false, SecExceptionCode.SEC_ERROR_INIT_LOAD_INTERFACE_NOT_EXISTED);
            }
            if (ky.b.a.b()) {
                StringBuilder sb = new StringBuilder();
                StringBuilder sbA = com.aliexpress.android.aesearch.category.module.categorynav.d.a("RcmdUseCase", ": ", "networkCallback result: cells=", sb);
                sbA.append(cVar2.b().size());
                sbA.append(", success=");
                sbA.append(cVar2.h());
                sbA.append(", hasMore=");
                fy.a aVarF2 = cVar2.f();
                sbA.append(aVarF2 != null ? Boolean.valueOf(aVarF2.c()) : null);
                sb.append(sbA.toString());
                System.out.println((Object) sb.toString());
            }
            bVar.a(cVar2);
        }
        iSurgeon2.surgeon$dispatch("1645093461", new Object[]{cVar, jSONObject, str, Integer.valueOf(i2), str2});
        aVar = aVar2;
        if (jSONObject != null) {
            if (ky.b.a.b()) {
                System.out.println((Object) (ky.b.a("RcmdUseCase") + ": " + "networkCallback success: traceId=".concat(str)));
            }
            hz.c cVarC2 = cVar.a.c(jSONObject);
            aVarF = cVarC2.f();
            if (aVarF == null) {
                aVarF.l(str);
            }
            cVar.e(cVarC2);
            cVar2 = cVar.b(cVarC2);
        } else {
            if (ky.b.a.b()) {
                ky.b.a("RcmdUseCase");
            }
            EmptyList emptyList3 = EmptyList.INSTANCE;
            cVar2 = new hz.c((List) emptyList3, (List) emptyList3, (fy.a) null, new hz.b(-3, "network error: code=" + i2 + ", msg=" + str2), false, false, SecExceptionCode.SEC_ERROR_INIT_LOAD_INTERFACE_NOT_EXISTED);
        }
        if (ky.b.a.b()) {
            StringBuilder sb2 = new StringBuilder();
            StringBuilder sbA2 = com.aliexpress.android.aesearch.category.module.categorynav.d.a("RcmdUseCase", ": ", "networkCallback result: cells=", sb2);
            sbA2.append(cVar2.b().size());
            sbA2.append(", success=");
            sbA2.append(cVar2.h());
            sbA2.append(", hasMore=");
            fy.a aVarF3 = cVar2.f();
            sbA2.append(aVarF3 != null ? Boolean.valueOf(aVarF3.c()) : null);
            sb2.append(sbA2.toString());
            System.out.println((Object) sb2.toString());
        }
        bVar.a(cVar2);
    }

    public final hz.c b(hz.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-262738053")) {
            return (hz.c) iSurgeon.surgeon$dispatch("-262738053", new Object[]{this, cVar});
        }
        fy.a aVarF = cVar.f();
        if (aVarF == null) {
            return cVar;
        }
        vx.a.C0224a c0224aA = null;
        if (this.h || !cVar.h()) {
            aVarF = null;
        }
        if (aVarF == null) {
            return cVar;
        }
        JSONObject jSONObjectE = aVarF.e();
        Integer integer = jSONObjectE != null ? jSONObjectE.getInteger("page") : null;
        if (integer != null) {
            c0224aA = this.d.a(cVar.b(), ux.b.a(aVarF), integer.intValue(), aVarF.c());
        }
        return (c0224aA == null || !c0224aA.b()) ? cVar : hz.c.a(cVar, c0224aA.a());
    }

    public final void c(@NotNull Map map, @NotNull com.aliexpress.android.aesearch.recommend.module.waterfall.h hVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "693002287")) {
            iSurgeon.surgeon$dispatch("693002287", new Object[]{this, map, hVar});
            return;
        }
        i.f(map, "params");
        if (ky.b.a.b()) {
            StringBuilder sb = new StringBuilder();
            StringBuilder sbA = com.aliexpress.android.aesearch.category.module.categorynav.d.a("RcmdUseCase", ": ", "loadMore: paramsSize=", sb);
            sbA.append(map.size());
            sbA.append(", page=");
            sbA.append((String) map.get("page"));
            sb.append(sbA.toString());
            System.out.println((Object) sb.toString());
        }
        hz.a aVarH = h(map);
        ISurgeon iSurgeon2 = $surgeonFlag;
        this.b.a(aVarH, InstrumentAPI.support(iSurgeon2, "1584253725") ? (bz.i) iSurgeon2.surgeon$dispatch("1584253725", new Object[]{this, hVar}) : new com.aliexpress.android.aesearch.recommend.module.waterfall.usecase.b(this, hVar));
    }

    /* JADX WARN: Code duplicated, block: B:29:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:32:0x00ae A[PHI: r2
      0x00ae: PHI (r2v12 com.alibaba.fastjson.JSONObject) = (r2v7 com.alibaba.fastjson.JSONObject), (r2v15 com.alibaba.fastjson.JSONObject) binds: [B:38:0x00c5, B:30:0x00ab] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:39:0x00c7  */
    @NotNull
    public final hz.c d(@Nullable JSONObject jSONObject) {
        JSONObject jSONObject2;
        JSONObject jSONObject3;
        JSONArray jSONArray;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-850339226")) {
            return (hz.c) iSurgeon.surgeon$dispatch("-850339226", new Object[]{this, jSONObject});
        }
        ky.b bVar = ky.b.a;
        if (bVar.b()) {
            StringBuilder sb = new StringBuilder();
            System.out.println((Object) a8.a.b(com.aliexpress.android.aesearch.category.module.categorynav.d.a("RcmdUseCase", ": ", "parsePage: pageIsNull=", sb), jSONObject == null, sb));
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "2081949890")) {
            iSurgeon2.surgeon$dispatch("2081949890", new Object[]{this, jSONObject});
        } else {
            qx.a aVar = qx.a.a;
            String str = this.f;
            if (jSONObject == null) {
                aVar.a(str, "10000", "external data is null", i0.i(new Pair[]{new Pair("traceId", InitSecurityBridge.BLANK_STRING), new Pair("scenario", this.g)}));
            } else {
                if (jSONObject.getJSONObject("categoryNav") != null) {
                    JSONArray jSONArray2 = jSONObject.getJSONArray("justForYou");
                    if (jSONArray2 == null) {
                        jSONObject2 = null;
                    } else {
                        if (jSONArray2.isEmpty()) {
                            jSONArray2 = null;
                        }
                        if (jSONArray2 != null) {
                            jSONObject2 = jSONArray2.getJSONObject(0);
                        } else {
                            jSONObject2 = null;
                        }
                    }
                    if (jSONObject2 == null) {
                        jSONObject3 = jSONObject;
                    } else {
                        jSONObject3 = jSONObject2;
                    }
                } else {
                    JSONArray jSONArray3 = jSONObject.getJSONArray("justForYou");
                    if (jSONArray3 == null || !(!jSONArray3.isEmpty()) || (jSONObject2 = jSONObject.getJSONArray("justForYou").getJSONObject(0)) == null) {
                        jSONObject3 = jSONObject;
                    } else {
                        jSONObject3 = jSONObject2;
                    }
                }
                JSONObject jSONObject4 = jSONObject3.getJSONObject("mods");
                JSONObject jSONObject5 = jSONObject3.getJSONObject("pageInfo");
                JSONArray jSONArray4 = jSONObject3.getJSONArray("templates");
                List listI0 = jSONArray4 != null ? y.i0(jSONArray4) : null;
                List listI1 = (jSONObject4 == null || (jSONArray = jSONObject4.getJSONArray("listItems")) == null) ? null : y.i0(jSONArray);
                String string = jSONObject5 != null ? jSONObject5.getString("tppTrace") : null;
                aVar.d(str, this.e.e(jSONObject3, jSONObject4, jSONObject5, listI0, listI1, string == null ? InitSecurityBridge.BLANK_STRING : string, this.g));
            }
        }
        hz.c cVarC = this.a.c(jSONObject);
        e(cVarC);
        hz.c cVarB = b(cVarC);
        if (bVar.b()) {
            StringBuilder sb2 = new StringBuilder();
            StringBuilder sbA = com.aliexpress.android.aesearch.category.module.categorynav.d.a("RcmdUseCase", ": ", "parsePage done: cells=", sb2);
            sbA.append(cVarB.b().size());
            sbA.append(", listHeader=");
            sbA.append(cVarB.e().size());
            sbA.append(", success=");
            sbA.append(cVarB.h());
            sbA.append(", antiAddiction=");
            sbA.append(cVarB.g());
            sb2.append(sbA.toString());
            System.out.println((Object) sb2.toString());
        }
        return cVarB;
    }

    public final void e(hz.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1506470377")) {
            iSurgeon.surgeon$dispatch("-1506470377", new Object[]{this, cVar});
            return;
        }
        fy.a aVarF = cVar.f();
        if (aVarF == null) {
            return;
        }
        kx.a aVar = kx.a.a;
        JSONArray jSONArray = aVarF.f().getJSONArray("templates");
        kx.b bVar = this.c;
        kx.a.C0156a c0156aC = aVar.c(jSONArray, bVar);
        aVarF.i(c0156aC.a());
        if (bVar != null) {
            bVar.a(c0156aC.b(), c0156aC.a());
        }
    }

    public final void f(@NotNull Map map, @NotNull com.aliexpress.android.aesearch.recommend.module.waterfall.i iVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1528871739")) {
            iSurgeon.surgeon$dispatch("-1528871739", new Object[]{this, map, iVar});
            return;
        }
        i.f(map, "params");
        if (ky.b.a.b()) {
            StringBuilder sb = new StringBuilder();
            StringBuilder sbA = com.aliexpress.android.aesearch.category.module.categorynav.d.a("RcmdUseCase", ": ", "refresh: paramsSize=", sb);
            sbA.append(map.size());
            sbA.append(", page=");
            sbA.append((String) map.get("page"));
            sb.append(sbA.toString());
            System.out.println((Object) sb.toString());
        }
        hz.a aVarH = h(map);
        ISurgeon iSurgeon2 = $surgeonFlag;
        this.b.b(aVarH, InstrumentAPI.support(iSurgeon2, "1584253725") ? (bz.i) iSurgeon2.surgeon$dispatch("1584253725", new Object[]{this, iVar}) : new com.aliexpress.android.aesearch.recommend.module.waterfall.usecase.b(this, iVar));
    }

    public final void g() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "336781409")) {
            iSurgeon.surgeon$dispatch("336781409", new Object[]{this, Boolean.TRUE});
        } else {
            this.h = true;
        }
    }

    public final hz.a h(Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-366885923") ? (hz.a) iSurgeon.surgeon$dispatch("-366885923", new Object[]{this, map}) : new hz.a(7, map);
    }

    public c(h hVar, kx.b bVar, String str, String str2, int i2) {
        az.a aVar = new az.a();
        hVar = (i2 & 2) != 0 ? new h(new bz.b()) : hVar;
        bVar = (i2 & 4) != 0 ? null : bVar;
        vx.a aVar2 = new vx.a();
        sx.a aVar3 = new sx.a();
        str = (i2 & 32) != 0 ? InitSecurityBridge.BLANK_STRING : str;
        str2 = (i2 & 64) != 0 ? InitSecurityBridge.BLANK_STRING : str2;
        i.f(str, "pageName");
        i.f(str2, "scenario");
        this.a = aVar;
        this.b = hVar;
        this.c = bVar;
        this.d = aVar2;
        this.e = aVar3;
        this.f = str;
        this.g = str2;
    }
}
