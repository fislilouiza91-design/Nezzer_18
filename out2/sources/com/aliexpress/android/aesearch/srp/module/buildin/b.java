package com.aliexpress.android.aesearch.srp.module.buildin;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.srp.module.buildin.repo.BuildInFilterRepo;
import com.aliexpress.android.aesearch.srp.module.buildin.types.BuildInFilterRefreshType;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import kv1.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a g = new a();

    @Nullable
    public static volatile b h;

    @NotNull
    public final BuildInFilterRepo a;

    @NotNull
    public final BuildInFilterModule$onCreate$jsBridge$1 b;

    @NotNull
    public final BuildInFilterModule$onCreate$jsBridge$2 c;

    @NotNull
    public final BuildInFilterModule$onCreate$jsBridge$3 d;

    @NotNull
    public final BuildInFilterModule$onCreate$jsBridge$4 e;

    @NotNull
    public final BuildInFilterModule$onCreate$jsBridge$5 f;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public final void a(@NotNull String str, @Nullable JSONObject jSONObject, @NotNull AESearchFilterPlugin.AnonymousClass1 anonymousClass1) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-245982437")) {
                iSurgeon.surgeon$dispatch("-245982437", new Object[]{this, str, jSONObject, anonymousClass1});
                return;
            }
            b bVar = b.h;
            if (bVar != null) {
                bVar.c(str, jSONObject, anonymousClass1);
            }
        }
    }

    public b(@NotNull BuildInFilterRepo buildInFilterRepo, @NotNull BuildInFilterModule$onCreate$jsBridge$1 buildInFilterModule$onCreate$jsBridge$1, @NotNull BuildInFilterModule$onCreate$jsBridge$2 buildInFilterModule$onCreate$jsBridge$2, @NotNull BuildInFilterModule$onCreate$jsBridge$3 buildInFilterModule$onCreate$jsBridge$3, @NotNull BuildInFilterModule$onCreate$jsBridge$4 buildInFilterModule$onCreate$jsBridge$4, @NotNull BuildInFilterModule$onCreate$jsBridge$5 buildInFilterModule$onCreate$jsBridge$5) {
        kotlin.jvm.internal.i.f(buildInFilterRepo, "filterRepo");
        this.a = buildInFilterRepo;
        this.b = buildInFilterModule$onCreate$jsBridge$1;
        this.c = buildInFilterModule$onCreate$jsBridge$2;
        this.d = buildInFilterModule$onCreate$jsBridge$3;
        this.e = buildInFilterModule$onCreate$jsBridge$4;
        this.f = buildInFilterModule$onCreate$jsBridge$5;
    }

    public static final n00.b a(b bVar, n00.b bVar2, String str) {
        JSONObject jSONObject;
        JSONObject jSONObject2;
        bVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "225821025")) {
            return (n00.b) iSurgeon.surgeon$dispatch("225821025", new Object[]{bVar, bVar2, str});
        }
        JSONObject jSONObjectA = bVar2.a();
        if (jSONObjectA == null) {
            return bVar2;
        }
        JSONObject object = JSON.parseObject(jSONObjectA.toJSONString());
        if (str != null && str.length() != 0) {
            try {
                kotlin.jvm.internal.i.e(object, AHEWrapperView.DATA);
                object.put("attrId", str);
                JSONObject jSONObject3 = object.getJSONObject("searchRefineFilters");
                Object obj = null;
                JSONArray jSONArray = jSONObject3 != null ? jSONObject3.getJSONArray("content") : null;
                if (jSONArray != null) {
                    for (Object obj2 : jSONArray) {
                        JSONObject jSONObject4 = obj2 instanceof JSONObject ? (JSONObject) obj2 : null;
                        if (kotlin.jvm.internal.i.a((jSONObject4 == null || (jSONObject = jSONObject4.getJSONObject("trace")) == null || (jSONObject2 = jSONObject.getJSONObject("utLogMap")) == null) ? null : jSONObject2.getString("attr_id"), str)) {
                            obj = obj2;
                            break;
                        }
                    }
                }
                if (jSONArray != null) {
                    jSONArray.remove(obj);
                }
            } catch (Exception unused) {
            }
        }
        return new n00.b(object);
    }

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1050581290")) {
            iSurgeon.surgeon$dispatch("-1050581290", new Object[]{this});
        } else {
            h = this;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void c(@NotNull String str, @Nullable JSONObject jSONObject, @NotNull final AESearchFilterPlugin.AnonymousClass1 anonymousClass1) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "588937705")) {
            iSurgeon.surgeon$dispatch("588937705", new Object[]{this, str, jSONObject, anonymousClass1});
        }
        int iHashCode = str.hashCode();
        BuildInFilterModule$onCreate$jsBridge$3 buildInFilterModule$onCreate$jsBridge$3 = this.d;
        switch (iHashCode) {
            case -1851299016:
                if (str.equals("getFilterData")) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (!InstrumentAPI.support(iSurgeon2, "-9793331")) {
                        l<n00.b, kotlin.l> lVar = new l<n00.b, kotlin.l>() { // from class: com.aliexpress.android.aesearch.srp.module.buildin.BuildInFilterJsBridge$handleGetFilterData$transform$1
                            private static transient /* synthetic */ ISurgeon $surgeonFlag;

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(1);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((n00.b) obj);
                                return kotlin.l.a;
                            }

                            public final void invoke(@NotNull n00.b bVar) {
                                ISurgeon iSurgeon3 = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon3, "85337861")) {
                                    iSurgeon3.surgeon$dispatch("85337861", new Object[]{this, bVar});
                                    return;
                                }
                                kotlin.jvm.internal.i.f(bVar, "raw");
                                l<n00.b, kotlin.l> lVar2 = anonymousClass1;
                                b bVar2 = this;
                                lVar2.invoke(b.a(bVar2, bVar, (String) bVar2.b.invoke()));
                                this.f.invoke();
                            }
                        };
                        n00.b bVarI = this.a.i();
                        if (bVarI != null) {
                            lVar.invoke(bVarI);
                        }
                        this.e.invoke(lVar);
                    } else {
                        iSurgeon2.surgeon$dispatch("-9793331", new Object[]{this, anonymousClass1});
                    }
                    break;
                }
                break;
            case 277236744:
                if (str.equals("closeWindow")) {
                    ISurgeon iSurgeon3 = $surgeonFlag;
                    if (!InstrumentAPI.support(iSurgeon3, "1286485687")) {
                        buildInFilterModule$onCreate$jsBridge$3.invoke(BuildInFilterRefreshType.FILTER_ONLY);
                    } else {
                        iSurgeon3.surgeon$dispatch("1286485687", new Object[]{this});
                    }
                    break;
                }
                break;
            case 532294240:
                if (str.equals("registerFilterRefresh")) {
                    ISurgeon iSurgeon4 = $surgeonFlag;
                    if (!InstrumentAPI.support(iSurgeon4, "-1794224655")) {
                        this.c.invoke(jSONObject);
                    } else {
                        iSurgeon4.surgeon$dispatch("-1794224655", new Object[]{this, jSONObject});
                    }
                    break;
                }
                break;
            case 618856556:
                if (str.equals("refreshWhenNextPageAppear")) {
                    ISurgeon iSurgeon5 = $surgeonFlag;
                    if (!InstrumentAPI.support(iSurgeon5, "-363319725")) {
                        buildInFilterModule$onCreate$jsBridge$3.invoke(BuildInFilterRefreshType.FULL_PAGE);
                    } else {
                        iSurgeon5.surgeon$dispatch("-363319725", new Object[]{this});
                    }
                    break;
                }
                break;
        }
    }

    public final void d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1999687011")) {
            iSurgeon.surgeon$dispatch("-1999687011", new Object[]{this});
        } else if (h == this) {
            h = null;
        }
    }
}
