package com.ahe.android.hybridengine.monitor;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.ahe.android.hybridengine.feature.snapshot.model.AHESnapshotModel;
import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import ub0.l;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class f {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static l f5272a;

    public class a extends s5.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f5273a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f5274b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ String f5275c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ AHETemplateItem f5276d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ Map f5277e;

        public a(String str, String str2, String str3, AHETemplateItem aHETemplateItem, Map map) {
            this.f5273a = str;
            this.f5274b = str2;
            this.f5275c = str3;
            this.f5276d = aHETemplateItem;
            this.f5277e = map;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1049162108")) {
                iSurgeon.surgeon$dispatch("-1049162108", new Object[]{this});
                return;
            }
            String str = this.f5273a;
            try {
                String strC = f.c(str);
                String str2 = this.f5274b;
                String strH = f.h();
                String str3 = this.f5275c;
                f.f5272a.c(str, str2, strH, str3, f.g(str3, strC, str2, this.f5276d, this.f5277e));
            } catch (Throwable th2) {
                n4.a.b(th2);
            }
        }
    }

    public class b extends s5.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.ahe.android.hybridengine.h f5278a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ boolean f5279b;

        public b(com.ahe.android.hybridengine.h hVar, boolean z10) {
            this.f5278a = hVar;
            this.f5279b = z10;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1438350725")) {
                iSurgeon.surgeon$dispatch("1438350725", new Object[]{this});
                return;
            }
            com.ahe.android.hybridengine.h hVar = this.f5278a;
            if (hVar != null) {
                try {
                    ArrayList arrayList = hVar.f5156c;
                    if (arrayList != null && !arrayList.isEmpty()) {
                        int size = hVar.f5156c.size();
                        int i10 = size - 1;
                        for (int i11 = 0; i11 < size; i11++) {
                            com.ahe.android.hybridengine.h.a aVar = (com.ahe.android.hybridengine.h.a) hVar.f5156c.get(i11);
                            if (aVar != null) {
                                if (this.f5279b) {
                                    aVar.f5161c = "SimplePipeline" + aVar.f5161c;
                                }
                                if (i11 == i10) {
                                    f.a(hVar.f5154a, hVar.f5155b, aVar, hVar.f5158e);
                                    f.b(hVar.f5154a, hVar.f5155b, aVar);
                                    return;
                                }
                                f.a(hVar.f5154a, hVar.f5155b, aVar, hVar.f5158e);
                            }
                        }
                    }
                } catch (Throwable th2) {
                    n4.a.b(th2);
                }
            }
        }
    }

    public static void a(String str, AHETemplateItem aHETemplateItem, com.ahe.android.hybridengine.h.a aVar, boolean z10) {
        String str2;
        Map map;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1394459503")) {
            iSurgeon.surgeon$dispatch("1394459503", new Object[]{str, aHETemplateItem, aVar, Boolean.valueOf(z10)});
            return;
        }
        String strC = c(aVar.f5161c);
        String str3 = CodeInputView.EMPTY_TEXT + aVar.f5162d;
        if (z10) {
            str2 = aVar.f5163e + " isOptimizePipeline " + z10;
        } else {
            str2 = aVar.f5163e;
        }
        String str4 = str2;
        ISurgeon iSurgeon2 = $surgeonFlag;
        boolean zSupport = InstrumentAPI.support(iSurgeon2, "710832148");
        String str5 = aVar.f5160b;
        if (zSupport) {
            map = (Map) iSurgeon2.surgeon$dispatch("710832148", new Object[]{aHETemplateItem, aVar});
        } else {
            HashMap map2 = new HashMap();
            if (aHETemplateItem != null) {
                map2.put("umb21", aHETemplateItem.name);
                map2.put("umb22", Long.valueOf(aHETemplateItem.version));
                map2.put("umb23", aHETemplateItem.templateUrl);
            }
            map2.put("umb24", str5);
            map = map2;
        }
        Map map3 = map;
        HashMap map4 = new HashMap();
        Map<String, String> mapG = g(str, strC, str5, aHETemplateItem, null);
        if (mapG != null) {
            mapG.put(AHESnapshotModel.KEY_ERROR_MSG, str4);
            mapG.put("errorCode", str3);
        }
        map4.put("args", mapG);
        f5272a.d(str, strC, str3, str4, map3, map4);
    }

    public static void b(String str, AHETemplateItem aHETemplateItem, com.ahe.android.hybridengine.h.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "506688148")) {
            iSurgeon.surgeon$dispatch("506688148", new Object[]{str, aHETemplateItem, aVar});
            return;
        }
        String strC = c(aVar.f5161c);
        String strH = h();
        Map<String, String> mapG = g(str, strC, aVar.f5160b, aHETemplateItem, null);
        String str2 = CodeInputView.EMPTY_TEXT + aVar.f5162d;
        String str3 = aVar.f5163e;
        if (mapG != null) {
            mapG.put(AHESnapshotModel.KEY_ERROR_MSG, str3);
            mapG.put("errorCode", str2);
        }
        f5272a.b(strC, aVar.f5160b, strH, str, mapG, str2, str3);
    }

    public static String c(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "957647344") ? (String) iSurgeon.surgeon$dispatch("957647344", new Object[]{str}) : android.taobao.windvane.jsbridge.api.d.b(str, "_umbrella2");
    }

    public static void d(HashMap map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1536259025")) {
            iSurgeon.surgeon$dispatch("-1536259025", new Object[]{map});
            return;
        }
        l lVar = f5272a;
        if (lVar == null) {
            return;
        }
        lVar.a(map);
    }

    public static void e(com.ahe.android.hybridengine.h hVar, boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1209983200")) {
            iSurgeon.surgeon$dispatch("-1209983200", new Object[]{hVar, Boolean.valueOf(z10)});
        } else {
            if (f5272a == null) {
                return;
            }
            s5.c.h(new b(hVar, z10));
        }
    }

    public static void f(int i10, @NonNull String str, String str2, @NonNull String str3, AHETemplateItem aHETemplateItem, Map<String, String> map, double d10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-281955060")) {
            iSurgeon.surgeon$dispatch("-281955060", new Object[]{Integer.valueOf(i10), str, str2, str3, aHETemplateItem, map, Double.valueOf(d10)});
        } else {
            if (f5272a == null) {
                return;
            }
            s5.c.h(new a(str2, str3, str, aHETemplateItem, map));
        }
    }

    public static Map<String, String> g(String str, String str2, @NonNull String str3, AHETemplateItem aHETemplateItem, Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1494258572")) {
            return (Map) iSurgeon.surgeon$dispatch("1494258572", new Object[]{str, str2, str3, aHETemplateItem, map});
        }
        HashMap mapB = androidx.appcompat.widget.k.b("bizName", "AHE");
        if (!TextUtils.isEmpty(str)) {
            mapB.put("sceneName", str);
        }
        if (TextUtils.isEmpty(str3)) {
            mapB.put("serviceId", "AHE_Default_Service_Id");
        } else {
            mapB.put("serviceId", str3);
        }
        if (!TextUtils.isEmpty(str2)) {
            mapB.put("featureType", str2);
        }
        mapB.put("version", h());
        mapB.put("samplingRate", "1.0");
        if (aHETemplateItem != null) {
            if (!TextUtils.isEmpty(aHETemplateItem.name)) {
                mapB.put("templateName", aHETemplateItem.name);
            }
            mapB.put("templateVersion", a50.a.d(new StringBuilder(), aHETemplateItem.version, CodeInputView.EMPTY_TEXT));
            if (!TextUtils.isEmpty(aHETemplateItem.templateUrl)) {
                mapB.put("templateUrl", aHETemplateItem.templateUrl);
            }
        }
        if (map != null && map.size() > 0) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                if (entry != null && entry.getKey() != null && entry.getValue() != null) {
                    mapB.put(entry.getKey(), entry.getValue());
                }
            }
        }
        return mapB;
    }

    public static String h() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "600060762") ? (String) iSurgeon.surgeon$dispatch("600060762", new Object[0]) : "3.0";
    }

    public static void i(l lVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-541461850")) {
            iSurgeon.surgeon$dispatch("-541461850", new Object[]{lVar});
        } else {
            f5272a = lVar;
        }
    }
}
