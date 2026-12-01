package com.aliexpress.android.aesearch.srp.module.appbar.smartnav;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.srp.module.appbar.smartnav.types.SmartNavSelectMode;
import com.aliexpress.android.aesearch.srp.module.appbar.smartnav.types.SmartNavSubType;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.v;
import kotlin.collections.y;
import kotlin.text.w;
import kv1.l;
import org.jetbrains.annotations.NotNull;
import z10.i;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class f {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final String[] b = {"prismTagIds"};

    @NotNull
    public static final String[] c = {"attr", "cat", "sortType", "sortOrder", "aiRecWords", "aiRecWordsPosition", "pinPids"};

    @NotNull
    public final e00.c a = new e00.c(new oz.a(0));

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[SmartNavSubType.values().length];
            iArr[SmartNavSubType.RESEARCH_NAV.ordinal()] = 1;
            iArr[SmartNavSubType.SMART_FILTER.ordinal()] = 2;
            a = iArr;
        }
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00fe  */
    @NotNull
    public final i a(@NotNull c cVar, @NotNull f00.a aVar, @NotNull Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "772179310")) {
            return (i) iSurgeon.surgeon$dispatch("772179310", new Object[]{this, cVar, aVar, map});
        }
        kotlin.jvm.internal.i.f(cVar, "floorVm");
        kotlin.jvm.internal.i.f(map, "currentSearchParams");
        SmartNavSubType smartNavSubTypeB1 = cVar.b1();
        int i = smartNavSubTypeB1 == null ? -1 : a.a[smartNavSubTypeB1.ordinal()];
        if (i == -1) {
            return new i();
        }
        if (i == 1) {
            return new i();
        }
        if (i != 2) {
            throw new NoWhenBranchMatchedException();
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "403784539")) {
            return (i) iSurgeon2.surgeon$dispatch("403784539", new Object[]{this, cVar, aVar, map});
        }
        i iVar = new i();
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-1035226176")) {
            iSurgeon3.surgeon$dispatch("-1035226176", new Object[]{this, iVar, map});
        } else {
            String str = b[0];
            String str2 = map.get(str);
            if (str2 != null && !w.E(str2)) {
                iVar.h(str, str2);
            }
        }
        String strZ0 = cVar.Z0();
        if (strZ0 != null) {
            b(strZ0, cVar.T0(), iVar);
            b(strZ0, aVar.g(), iVar);
            String strN = map.get(strZ0);
            final String strF = aVar.f();
            if (strF == null) {
                strF = InitSecurityBridge.BLANK_STRING;
            }
            boolean zE = aVar.e();
            SmartNavSelectMode smartNavSelectModeA1 = cVar.a1();
            String strY0 = cVar.Y0();
            if (strY0 == null) {
                strY0 = ",";
            }
            String str3 = strY0;
            ISurgeon iSurgeon4 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon4, "512692615")) {
                strN = (String) iSurgeon4.surgeon$dispatch("512692615", new Object[]{this, strN, strF, Boolean.valueOf(zE), smartNavSelectModeA1, str3});
            } else if (!w.E(strF)) {
                SmartNavSelectMode smartNavSelectMode = SmartNavSelectMode.SINGLE;
                if (smartNavSelectModeA1 == smartNavSelectMode && zE) {
                    strN = InitSecurityBridge.BLANK_STRING;
                } else if (smartNavSelectModeA1 == smartNavSelectMode) {
                    strN = strF;
                } else {
                    ISurgeon iSurgeon5 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon5, "1230085545")) {
                        strN = (String) iSurgeon5.surgeon$dispatch("1230085545", new Object[]{this, strN, strF, Boolean.valueOf(zE), str3});
                    } else {
                        if (strN == null) {
                            strN = InitSecurityBridge.BLANK_STRING;
                        }
                        List listM = w.M(strN, new String[]{str3}, 0, 6);
                        ArrayList arrayList = new ArrayList();
                        for (Object obj : listM) {
                            if (!w.E((String) obj)) {
                                arrayList.add(obj);
                            }
                        }
                        ArrayList arrayListJ0 = y.j0(arrayList);
                        if (zE) {
                            v.u(arrayListJ0, new l<String, Boolean>() { // from class: com.aliexpress.android.aesearch.srp.module.appbar.smartnav.SmartNavSearchParamsUseCase$buildNextMultiValue$1
                                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                @NotNull
                                public final Boolean invoke(@NotNull String str4) {
                                    ISurgeon iSurgeon6 = $surgeonFlag;
                                    if (InstrumentAPI.support(iSurgeon6, "968179147")) {
                                        return (Boolean) iSurgeon6.surgeon$dispatch("968179147", new Object[]{this, str4});
                                    }
                                    kotlin.jvm.internal.i.f(str4, "it");
                                    return Boolean.valueOf(str4.equals(strF));
                                }
                            });
                        } else if (!arrayListJ0.contains(strF)) {
                            arrayListJ0.add(strF);
                        }
                        strN = y.N(arrayListJ0, str3, (String) null, (String) null, (l) null, 62);
                    }
                }
            } else if (strN == null) {
                strN = InitSecurityBridge.BLANK_STRING;
            }
            if (w.E(strN)) {
                iVar.d(strZ0);
            } else {
                iVar.h(strZ0, strN);
            }
            String[] strArr = c;
            for (int i2 = 0; i2 < 7; i2++) {
                iVar.d(strArr[i2]);
            }
            if (kotlin.jvm.internal.i.a(cVar.Z0(), "sf_attr")) {
                iVar.d("attr");
            }
            if (kotlin.jvm.internal.i.a(cVar.Z0(), "sf_cat")) {
                iVar.d("cat");
            }
            ISurgeon iSurgeon6 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon6, "-1285164739")) {
                iSurgeon6.surgeon$dispatch("-1285164739", new Object[]{this, iVar, cVar, aVar});
                return iVar;
            }
            String str4 = aVar.g().get("guide_trace_template");
            String str5 = cVar.X0().get("mod_name");
            String str6 = aVar.i().get("term_id");
            String strV0 = aVar.i().get("type");
            if (strV0 == null) {
                strV0 = cVar.V0();
            }
            e00.a aVarA = this.a.a(str5, str6, strV0, null, str4 != null ? com.alibaba.global.payment.cards.d.a("guide_trace_template", str4) : null, aVar.e(), true);
            if (!kotlin.jvm.internal.i.a(aVarA, e00.a.c.a())) {
                Iterator<T> it = e00.c.b.a().iterator();
                while (it.hasNext()) {
                    iVar.g((String) it.next());
                }
                for (Map.Entry<String, String> entry : aVarA.a().entrySet()) {
                    iVar.h(entry.getKey(), entry.getValue());
                }
                Iterator<T> it2 = aVarA.b().iterator();
                while (it2.hasNext()) {
                    iVar.d((String) it2.next());
                }
            }
        }
        return iVar;
    }

    public final void b(String str, Map map, i iVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1437485395")) {
            iSurgeon.surgeon$dispatch("-1437485395", new Object[]{this, iVar, map, str});
            return;
        }
        for (Map.Entry entry : map.entrySet()) {
            String str2 = (String) entry.getKey();
            String str3 = (String) entry.getValue();
            if (!kotlin.jvm.internal.i.a(str2, str)) {
                iVar.h(str2, str3);
            }
        }
    }
}
