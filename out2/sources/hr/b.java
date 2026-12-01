package hr;

import android.net.Uri;
import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.config.AdcConfigManager;
import com.aliexpress.adc.utils.j;
import dr.g;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.q;
import kotlin.collections.r;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@SourceDebugExtension({"SMAP\nDefaultQueryTransformer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DefaultQueryTransformer.kt\ncom/aliexpress/adc/router/process/transfromer/DefaultQueryTransformer\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,168:1\n1726#2,3:169\n1726#2,3:172\n819#2:176\n847#2,2:177\n1855#2,2:179\n819#2:181\n847#2,2:182\n1855#2,2:184\n1#3:175\n*S KotlinDebug\n*F\n+ 1 DefaultQueryTransformer.kt\ncom/aliexpress/adc/router/process/transfromer/DefaultQueryTransformer\n*L\n73#1:169,3\n74#1:172,3\n117#1:176\n117#1:177,2\n119#1:179,2\n142#1:181\n142#1:182,2\n145#1:184,2\n*E\n"})
public final class b extends dr.e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a a = new a();

    @NotNull
    public static final ArrayList b = r.i(new String[]{"disableNav", "_immersiveMode", "wh_pid"});

    @NotNull
    public static final ArrayList c = r.i(new String[]{"noUC", "wh_ttid"});

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public final void a(boolean z) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "651150554")) {
                iSurgeon.surgeon$dispatch("651150554", new Object[]{this, Boolean.valueOf(z)});
                return;
            }
            if (j.a.f()) {
                return;
            }
            if (!z) {
                b.b.remove("debug");
                return;
            }
            ArrayList arrayList = b.b;
            if (arrayList.contains("debug")) {
                return;
            }
            arrayList.add("debug");
        }
    }

    @Override // dr.e
    public final boolean a(@NotNull g gVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-449949396")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-449949396", new Object[]{this, gVar})).booleanValue();
        }
        return true;
    }

    @Override // dr.e
    @NotNull
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "646484668") ? (String) iSurgeon.surgeon$dispatch("646484668", new Object[]{this}) : "defaultQuery";
    }

    /* JADX WARN: Code duplicated, block: B:65:0x0141  */
    @Override // dr.e
    @Nullable
    public final Uri c(@NotNull g gVar) {
        boolean z;
        boolean z2;
        boolean z3;
        Uri uriBuild;
        String strA;
        String strJ;
        boolean zContains;
        Object next;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1923502484")) {
            return (Uri) iSurgeon.surgeon$dispatch("-1923502484", new Object[]{this, gVar});
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1035740337")) {
            uriBuild = (Uri) iSurgeon2.surgeon$dispatch("-1035740337", new Object[]{this, gVar});
        } else {
            Uri uriE = gVar.e();
            ArrayList arrayList = b;
            if (!(arrayList != null) || !arrayList.isEmpty()) {
                Iterator it = arrayList.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z = true;
                        break;
                    }
                    if (uriE.getQueryParameter((String) it.next()) == null) {
                        z = false;
                        break;
                    }
                }
            } else {
                z = true;
                break;
            }
            ArrayList arrayList2 = c;
            if (arrayList2 != null && arrayList2.isEmpty()) {
                z2 = true;
                break;
            }
            Iterator it2 = arrayList2.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    z2 = true;
                    break;
                }
                if (uriE.getQueryParameter((String) it2.next()) == null) {
                    z2 = false;
                    break;
                }
            }
            boolean zI = gVar.i();
            if (!zI) {
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "-1451998984")) {
                    zI = ((Boolean) iSurgeon3.surgeon$dispatch("-1451998984", new Object[]{this, uriE})).booleanValue();
                } else {
                    List<String> listJ = AdcConfigManager.a.j("router_bottom_match", r.g(new String[]{"www.aliexpress.com/ssr", "www.aliexpress.com/gcp"}));
                    String str = uriE.getHost() + uriE.getPath();
                    Iterator<T> it3 = listJ.iterator();
                    do {
                        if (!it3.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it3.next();
                    } while (!w.u(str, (String) next, false));
                    zI = next != null;
                }
            }
            String queryParameter = uriE.getQueryParameter("_forceUseSystemWebView");
            er.a aVar = er.a.a;
            if (queryParameter == null) {
                ISurgeon iSurgeon4 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon4, "-595091553")) {
                    zContains = ((Boolean) iSurgeon4.surgeon$dispatch("-595091553", new Object[]{this, uriE})).booleanValue();
                } else {
                    List<String> listJ2 = AdcConfigManager.a.j("force_uc_core_biz_list", q.b("didifinance"));
                    zContains = (listJ2.isEmpty() || (strJ = aVar.j(uriE)) == null) ? false : listJ2.contains(strJ);
                }
                if (zContains) {
                    z3 = true;
                } else {
                    z3 = false;
                }
            } else {
                z3 = false;
            }
            if (z && z2 && !z3) {
                uriBuild = null;
            } else {
                Uri.Builder builderBuildUpon = uriE.buildUpon();
                if (zI) {
                    i.e(builderBuildUpon, "uriBuilder");
                    ISurgeon iSurgeon5 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon5, "-2057217428")) {
                        iSurgeon5.surgeon$dispatch("-2057217428", new Object[]{this, uriE, builderBuildUpon});
                    } else {
                        ArrayList<String> arrayList3 = new ArrayList();
                        for (Object obj : arrayList) {
                            if (uriE.getQueryParameter((String) obj) == null) {
                                arrayList3.add(obj);
                            }
                        }
                        if (!arrayList3.isEmpty()) {
                            for (String str2 : arrayList3) {
                                int iHashCode = str2.hashCode();
                                if (iHashCode != -1618918117) {
                                    if (iHashCode != -789111011) {
                                        if (iHashCode == -467184385 && str2.equals("_immersiveMode")) {
                                            builderBuildUpon.appendQueryParameter(str2, "true");
                                        }
                                    } else if (str2.equals("wh_pid") && (strA = er.f.a.a(uriE)) != null && !TextUtils.isEmpty(strA)) {
                                        builderBuildUpon.appendQueryParameter(str2, strA);
                                    }
                                } else if (str2.equals("disableNav")) {
                                    builderBuildUpon.appendQueryParameter(str2, "YES");
                                }
                            }
                        }
                    }
                }
                i.e(builderBuildUpon, "uriBuilder");
                ISurgeon iSurgeon6 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon6, "1382359877")) {
                    iSurgeon6.surgeon$dispatch("1382359877", new Object[]{this, uriE, builderBuildUpon});
                } else {
                    ArrayList<String> arrayList4 = new ArrayList();
                    for (Object obj2 : arrayList2) {
                        if (uriE.getQueryParameter((String) obj2) == null) {
                            arrayList4.add(obj2);
                        }
                    }
                    if (!arrayList4.isEmpty()) {
                        for (String str3 : arrayList4) {
                            if (i.a(str3, "wh_ttid")) {
                                builderBuildUpon.appendQueryParameter("wh_ttid", "adc");
                            } else if (i.a(str3, "noUC")) {
                                if (kq.a.a.d()) {
                                    builderBuildUpon.appendQueryParameter("noUC", "true");
                                } else if (!aVar.P(uriE) && !aVar.z(uriE) && !b0.a.a().c()) {
                                    builderBuildUpon.appendQueryParameter("noUC", "true");
                                }
                            }
                        }
                    }
                }
                if (z3) {
                    builderBuildUpon.appendQueryParameter("_forceUseSystemWebView", "true");
                }
                uriBuild = builderBuildUpon.build();
            }
        }
        return uriBuild == null ? gVar.e() : uriBuild;
    }
}
