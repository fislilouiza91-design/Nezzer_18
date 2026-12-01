package com.aliexpress.android.aeflash.ability.wrapper;

import com.alibaba.fastjson.JSON;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aeflash.monitor.d;
import com.aliexpress.android.aeflash.utils.e;
import com.aliexpress.android.aeflash.utils.h;
import cv.b;
import java.util.HashMap;
import java.util.Map;
import ke.i;
import kotlin.collections.y;
import kotlin.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a a = new a();

    public final void a(@NotNull String str, @NotNull HashMap map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-247469732")) {
            iSurgeon.surgeon$dispatch("-247469732", new Object[]{this, str, map});
        } else {
            i.v(str, "AESreFlash", map);
        }
    }

    public final void b(@NotNull b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "597028978")) {
            iSurgeon.surgeon$dispatch("597028978", new Object[]{this, bVar});
            return;
        }
        cv.a aVar = (cv.a) y.Q(bVar.c());
        HashMap<String, String> mapA = aVar == null ? null : aVar.a();
        if (mapA == null) {
            mapA = new HashMap<>();
        }
        c(bVar, mapA, aVar != null ? aVar.e() : false);
    }

    public final void c(@NotNull final b bVar, @NotNull final HashMap map, final boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1464144993")) {
            iSurgeon.surgeon$dispatch("1464144993", new Object[]{this, bVar, map, Boolean.valueOf(z)});
        } else {
            h.a.d(new kv1.a<l>() { // from class: com.aliexpress.android.aeflash.ability.wrapper.UT$reportError$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m151invoke();
                    return l.a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m151invoke() {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "89036129")) {
                        iSurgeon2.surgeon$dispatch("89036129", new Object[]{this});
                        return;
                    }
                    final b bVar2 = bVar;
                    com.aliexpress.android.aeflash.utils.b.c(new kv1.a<l>() { // from class: com.aliexpress.android.aeflash.ability.wrapper.UT$reportError$1.1
                        private static transient /* synthetic */ ISurgeon $surgeonFlag;

                        {
                            super(0);
                        }

                        public /* bridge */ /* synthetic */ Object invoke() {
                            m152invoke();
                            return l.a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m152invoke() {
                            ISurgeon iSurgeon3 = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon3, "-580649612")) {
                                iSurgeon3.surgeon$dispatch("-580649612", new Object[]{this});
                            } else {
                                e.a.b("UT", kotlin.jvm.internal.i.l(bVar2.d().name(), "reportError UT "));
                            }
                        }
                    });
                    HashMap map2 = new HashMap();
                    map2.put("sreErrorType", bVar.d().name());
                    Map<String, String> map3 = map;
                    if (map3 != null && !map3.isEmpty()) {
                        String jSONString = JSON.toJSONString(map);
                        kotlin.jvm.internal.i.e(jSONString, "toJSONString(customMsg)");
                        map2.put("sreErrorCustomMsg", jSONString);
                    }
                    if (z) {
                        HashMap map4 = new HashMap();
                        map4.putAll(d.a.a());
                        String jSONString2 = JSON.toJSONString(map4);
                        kotlin.jvm.internal.i.e(jSONString2, "toJSONString(envRet)");
                        map2.put("sreErrorEnvInfo", jSONString2);
                    }
                    a.a.a("AESreAppUiMonitor", map2);
                }
            });
        }
    }
}
