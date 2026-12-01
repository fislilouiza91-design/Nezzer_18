package com.ahe.android.hybridengine;

import android.content.Context;
import android.text.TextUtils;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.ahe.android.hybridengine.monitor.AHEAppMonitor;
import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.snsauth.user.bean.internal.SnsAuthErrorInfo;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class x0 extends a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AHEngine f8268d;

    public x0(@NonNull AHEEngineConfig aHEEngineConfig) {
        if (aHEEngineConfig == null) {
            AHEEngineConfig aHEEngineConfig2 = new AHEEngineConfig("default_bizType");
            this.f7015a = aHEEngineConfig2;
            this.f7016b = aHEEngineConfig2.f6873a;
        } else {
            this.f7015a = aHEEngineConfig;
            this.f7016b = aHEEngineConfig.f6873a;
        }
        AHEngine aHEngine = new AHEngine(aHEEngineConfig);
        this.f8268d = aHEngine;
        this.f7017c = aHEngine.f7017c;
    }

    public static Context g() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-735816785") ? (Context) iSurgeon.surgeon$dispatch("-735816785", new Object[0]) : AHEngine.p();
    }

    public final f0<AHERootView> d(Context context, ViewGroup viewGroup, @NonNull AHETemplateItem aHETemplateItem) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-653771830")) {
            return (f0) iSurgeon.surgeon$dispatch("-653771830", new Object[]{this, context, viewGroup, aHETemplateItem});
        }
        try {
            if (j(aHETemplateItem)) {
                return i(aHETemplateItem) ? this.f8268d.j(context, aHETemplateItem) : new f0<>(new AHERootView(context));
            }
            return new f0<>(v(20012, aHETemplateItem, "Router_Create_view", "template is null "));
        } catch (Throwable th2) {
            if (AHEngine.y()) {
                th2.printStackTrace();
            }
            return new f0<>(v(SnsAuthErrorInfo.FACEBOOK_AUTH_FAILED_GET_USER_INFO_FAILED, aHETemplateItem, "Router_Create_view", n4.a.a(th2)));
        }
    }

    public final void e(List<AHETemplateItem> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2084280172")) {
            iSurgeon.surgeon$dispatch("2084280172", new Object[]{this, list});
            return;
        }
        try {
            ArrayList arrayList = new ArrayList();
            for (int i12 = 0; i12 < list.size(); i12++) {
                arrayList.add(list.get(i12));
            }
            AHEngine aHEngine = this.f8268d;
            if (aHEngine == null || arrayList.size() <= 0) {
                return;
            }
            aHEngine.k(arrayList);
        } catch (Throwable th2) {
            v(20008, null, "Router_Download", n4.a.a(th2));
        }
    }

    public final AHETemplateItem f(AHETemplateItem aHETemplateItem) {
        AHEngine aHEngine;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1634491870")) {
            return (AHETemplateItem) iSurgeon.surgeon$dispatch("1634491870", new Object[]{this, aHETemplateItem});
        }
        try {
            if (j(aHETemplateItem) && i(aHETemplateItem) && (aHEngine = this.f8268d) != null) {
                AHETemplateItem aHETemplateItemM = aHEngine.m(aHETemplateItem);
                if (aHETemplateItemM == null) {
                    return aHETemplateItemM;
                }
                aHETemplateItemM.setFileVersion(30000);
                return aHETemplateItemM;
            }
            return null;
        } catch (Throwable th2) {
            if (AHEngine.y()) {
                th2.printStackTrace();
            }
            v(20007, aHETemplateItem, "Router_Fetch", n4.a.a(th2));
            return null;
        }
    }

    public final AHEngine h() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-58445494") ? (AHEngine) iSurgeon.surgeon$dispatch("-58445494", new Object[]{this}) : this.f8268d;
    }

    public final boolean i(AHETemplateItem aHETemplateItem) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1431062487")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1431062487", new Object[]{this, aHETemplateItem})).booleanValue();
        }
        if (aHETemplateItem == null) {
            return false;
        }
        if (aHETemplateItem.getFileVersion() == 30000) {
            return true;
        }
        if (aHETemplateItem.getFileVersion() == 20000) {
            return false;
        }
        if (!TextUtils.isEmpty(aHETemplateItem.templateUrl) && (aHETemplateItem.templateUrl.endsWith(".zip") || aHETemplateItem.templateUrl.contains(".zip"))) {
            return true;
        }
        TextUtils.isEmpty(aHETemplateItem.templateUrl);
        return true;
    }

    public final boolean j(AHETemplateItem aHETemplateItem) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "284610113")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("284610113", new Object[]{this, aHETemplateItem})).booleanValue();
        }
        return aHETemplateItem != null;
    }

    public final f0<AHERootView> k(Context context, AHETemplateItem aHETemplateItem) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "433037780")) {
            return (f0) iSurgeon.surgeon$dispatch("433037780", new Object[]{this, context, aHETemplateItem});
        }
        if (!j(aHETemplateItem)) {
            return new f0<>(v(20012, aHETemplateItem, "Router_Create_view", "preCreateView template is null "));
        }
        boolean zI = i(aHETemplateItem);
        AHEngine aHEngine = this.f8268d;
        return zI ? aHEngine.M(context, aHETemplateItem) : aHEngine.j(context, aHETemplateItem);
    }

    public final void l(Context context, AHETemplateItem aHETemplateItem, JSONObject jSONObject, AHERenderOptions aHERenderOptions) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "808582843")) {
            iSurgeon.surgeon$dispatch("808582843", new Object[]{this, context, aHETemplateItem, jSONObject, -1, aHERenderOptions});
        } else if (i(aHETemplateItem)) {
            this.f8268d.N(context, aHETemplateItem, jSONObject, aHERenderOptions);
        }
    }

    public final boolean m(long j12, v4.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1274667638")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1274667638", new Object[]{this, Long.valueOf(j12), aVar})).booleanValue();
        }
        AHEngine aHEngine = this.f8268d;
        if (aHEngine != null) {
            return aHEngine.S(j12, aVar);
        }
        return false;
    }

    public final boolean n(long j12, a1 a1Var) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "557854485")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("557854485", new Object[]{this, Long.valueOf(j12), a1Var})).booleanValue();
        }
        AHEngine aHEngine = this.f8268d;
        if (aHEngine != null) {
            return aHEngine.T(j12, a1Var);
        }
        return false;
    }

    public final void o(d5.g gVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "633776293")) {
            iSurgeon.surgeon$dispatch("633776293", new Object[]{this, gVar});
            return;
        }
        AHEngine aHEngine = this.f8268d;
        if (aHEngine != null) {
            aHEngine.U(gVar);
        }
    }

    public final void p(RecyclerView recyclerView) {
        com.ahe.android.hybridengine.animation.a aVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1224232134")) {
            iSurgeon.surgeon$dispatch("1224232134", new Object[]{this, recyclerView, "out_scroll"});
            return;
        }
        AHEngine aHEngine = this.f8268d;
        if (aHEngine == null || (aVar = aHEngine.f6998t) == null) {
            return;
        }
        aVar.l(recyclerView);
    }

    public final boolean q(long j12, com.ahe.android.hybridengine.widget.u uVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1399863195")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1399863195", new Object[]{this, Long.valueOf(j12), uVar})).booleanValue();
        }
        AHEngine aHEngine = this.f8268d;
        if (aHEngine != null) {
            return aHEngine.W(j12, uVar);
        }
        return false;
    }

    public final f0<AHERootView> r(Context context, JSONObject jSONObject, AHERootView aHERootView, int i12, int i13, Object obj) {
        Throwable th2;
        AHETemplateItem aHETemplateItem;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-107555218")) {
            return (f0) iSurgeon.surgeon$dispatch("-107555218", new Object[]{this, context, jSONObject, aHERootView, Integer.valueOf(i12), Integer.valueOf(i13), obj});
        }
        try {
            aHETemplateItem = aHERootView.mTemplateItem;
            try {
                if (j(aHETemplateItem)) {
                    return i(aHETemplateItem) ? this.f8268d.Y(context, jSONObject, aHERootView, i12, i13, obj) : new f0<>(aHERootView);
                }
                return new f0<>(v(20006, aHETemplateItem, "Router_Render", "template is null "));
            } catch (Throwable th3) {
                th2 = th3;
                if (AHEngine.y()) {
                    th2.printStackTrace();
                }
                return new f0<>(v(200014, aHETemplateItem, "Router_Render", n4.a.a(th2)));
            }
        } catch (Throwable th4) {
            th2 = th4;
            aHETemplateItem = null;
        }
    }

    public final f0<AHERootView> s(Context context, JSONObject jSONObject, AHERootView aHERootView, int i12, AHERenderOptions aHERenderOptions) {
        Throwable th2;
        AHETemplateItem aHETemplateItem;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1969208680")) {
            return (f0) iSurgeon.surgeon$dispatch("1969208680", new Object[]{this, context, jSONObject, aHERootView, Integer.valueOf(i12), aHERenderOptions});
        }
        try {
            aHETemplateItem = aHERootView.mTemplateItem;
            try {
                if (j(aHETemplateItem)) {
                    return i(aHETemplateItem) ? this.f8268d.X(context, aHERootView, aHETemplateItem, jSONObject, i12, aHERenderOptions) : new f0<>(aHERootView);
                }
                return new f0<>(v(20006, aHETemplateItem, "Router_Render", "template is null "));
            } catch (Throwable th3) {
                th2 = th3;
                if (AHEngine.y()) {
                    th2.printStackTrace();
                }
                return new f0<>(v(200014, aHETemplateItem, "Router_Render", n4.a.a(th2)));
            }
        } catch (Throwable th4) {
            th2 = th4;
            aHETemplateItem = null;
        }
    }

    public final f0<AHERootView> t(AHERootView aHERootView, JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-175117834")) {
            return (f0) iSurgeon.surgeon$dispatch("-175117834", new Object[]{this, aHERootView, jSONObject});
        }
        try {
            if (aHERootView != null) {
                try {
                    if (aHERootView.getContext() != null && aHERootView.mTemplateItem != null) {
                        return r(aHERootView.getContext(), jSONObject, aHERootView, o6.d.f(), o6.d.e(), null);
                    }
                } catch (Throwable th2) {
                    th = th2;
                    Throwable th3 = th;
                    if (AHEngine.y()) {
                        th3.printStackTrace();
                    }
                    return new f0<>(v(30004, aHERootView != null ? aHERootView.mTemplateItem : null, "Engine_Render", n4.a.a(th3)));
                }
            }
            return new f0<>(v(30008, null, "Engine_Render", "AHERootView == null || AHERootView.getContext() == null || AHERootView.AHETemplateItem == null"));
        } catch (Throwable th4) {
            th = th4;
        }
    }

    public final List<AHETemplateItem> u(List<AHETemplateItem> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-898730400")) {
            return (List) iSurgeon.surgeon$dispatch("-898730400", new Object[]{this, list});
        }
        AHEngine aHEngine = this.f8268d;
        if (aHEngine != null) {
            try {
                if (list.size() > 0) {
                    aHEngine.e0(list);
                }
            } catch (Throwable th2) {
                v(20008, null, "Router_Download", n4.a.a(th2));
            }
        }
        return null;
    }

    public final h v(int i12, AHETemplateItem aHETemplateItem, String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1459027251")) {
            return (h) iSurgeon.surgeon$dispatch("-1459027251", new Object[]{this, str, aHETemplateItem, Integer.valueOf(i12), str2, null});
        }
        h hVar = new h(this.f7016b);
        hVar.f7258b = aHETemplateItem;
        h.a aVar = new h.a("Router", str, i12);
        aVar.f7266e = str2;
        hVar.f7259c.add(aVar);
        AHEAppMonitor.h(hVar);
        return hVar;
    }

    public final void w(d5.g gVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1710703348")) {
            iSurgeon.surgeon$dispatch("-1710703348", new Object[]{this, gVar});
            return;
        }
        AHEngine aHEngine = this.f8268d;
        if (aHEngine != null) {
            aHEngine.h0(gVar);
        }
    }
}
