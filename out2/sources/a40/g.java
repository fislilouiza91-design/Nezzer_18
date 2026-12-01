package a40;

import aj1.j;
import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.os.SystemClock;
import android.text.TextUtils;
import com.ahe.android.hybridengine.AHERenderOptions;
import com.ahe.android.hybridengine.AHERootView;
import com.ahe.android.hybridengine.AHEngine;
import com.ahe.android.hybridengine.f0;
import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.ahe.android.hybridengine.x0;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.globalhouyi.PopLayer;
import com.aliexpress.android.globalhouyi.trigger.BaseConfigItem;
import com.aliexpress.android.globalhouyiadapter.AEHouyiProcessor;
import com.aliexpress.android.globalhouyiadapter.service.IGlobalHouyiService;
import com.aliexpress.android.globalhouyiadapter.service.res.IAEResourceViewProvider;
import com.aliexpress.android.globalhouyiadapter.service.res.IFetchResourceCallback;
import com.aliexpress.android.globalhouyiadapter.service.track.TrackConst;
import com.aliexpress.android.placeorder.types.DialogData;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import com.aliexpress.service.task.task.BusinessResult;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.Result;
import kotlin.collections.o;
import kotlin.collections.q;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class g implements IAEResourceViewProvider {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public WeakReference<Context> a;

    @Nullable
    public IFetchResourceCallback b;

    @Nullable
    public BaseConfigItem c;
    public boolean d;

    @NotNull
    public Handler e;

    @Nullable
    public x0 f;

    @Nullable
    public AHEngine g;

    public static void a(AHETemplateItem aHETemplateItem, g gVar, ArrayList arrayList) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1250507905")) {
            iSurgeon.surgeon$dispatch("1250507905", new Object[]{aHETemplateItem, gVar, arrayList});
            return;
        }
        i.f(gVar, "this$0");
        i.e(arrayList, "it");
        Iterator it = arrayList.iterator();
        while (true) {
            obj = null;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (i.a(((AHETemplateItem) next).name, aHETemplateItem != null ? aHETemplateItem.name : null)) {
                obj = next;
                break;
            }
        }
        AHETemplateItem aHETemplateItem2 = (AHETemplateItem) obj;
        if (aHETemplateItem2 == null) {
            return;
        }
        gVar.k(aHETemplateItem2);
    }

    public static void b(g gVar, String str, BusinessResult businessResult) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "746891181")) {
            iSurgeon.surgeon$dispatch("746891181", new Object[]{gVar, str, businessResult});
        } else {
            gVar.e.post(new d(0, str, gVar));
        }
    }

    public static void c(g gVar, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1707112090")) {
            iSurgeon.surgeon$dispatch("1707112090", new Object[]{gVar, str});
        } else {
            gVar.f(str);
        }
    }

    public static void d(g gVar, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1572140499")) {
            iSurgeon.surgeon$dispatch("-1572140499", new Object[]{gVar, str});
        } else {
            gVar.f(str);
        }
    }

    public static void e(AHETemplateItem aHETemplateItem, g gVar, d5.c cVar) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-660024902")) {
            iSurgeon.surgeon$dispatch("-660024902", new Object[]{aHETemplateItem, gVar, cVar});
            return;
        }
        i.f(gVar, "this$0");
        ArrayList arrayList = cVar.a;
        i.e(arrayList, "result.finishedTemplateItems");
        Iterator it = arrayList.iterator();
        while (true) {
            obj = null;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (i.a(((AHETemplateItem) next).name, aHETemplateItem != null ? aHETemplateItem.name : null)) {
                obj = next;
                break;
            }
        }
        AHETemplateItem aHETemplateItem2 = (AHETemplateItem) obj;
        if (aHETemplateItem2 == null) {
            return;
        }
        gVar.k(aHETemplateItem2);
    }

    public final void f(String str) {
        String[] strArr;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1209127003")) {
            iSurgeon.surgeon$dispatch("-1209127003", new Object[]{this, str});
            return;
        }
        try {
            Map<String, String> mapA = AEHouyiProcessor.s().A();
            if (mapA == null) {
                IFetchResourceCallback iFetchResourceCallback = this.b;
                if (iFetchResourceCallback == null) {
                    return;
                }
                iFetchResourceCallback.fetchFail();
                return;
            }
            Iterator<Map.Entry<String, String>> it = mapA.entrySet().iterator();
            while (it.hasNext()) {
                String value = it.next().getValue();
                int i = ie.a.a;
                BaseConfigItem baseConfigItem = (BaseConfigItem) JSON.parseObject(value, BaseConfigItem.class);
                if (baseConfigItem != null && (strArr = baseConfigItem.uris) != null && o.k(str, strArr)) {
                    this.c = baseConfigItem;
                    break;
                }
            }
            BaseConfigItem baseConfigItem2 = this.c;
            if (baseConfigItem2 == null) {
                IFetchResourceCallback iFetchResourceCallback2 = this.b;
                if (iFetchResourceCallback2 == null) {
                    return;
                }
                iFetchResourceCallback2.fetchFail();
                return;
            }
            if (!a.a.a(baseConfigItem2)) {
                IFetchResourceCallback iFetchResourceCallback3 = this.b;
                if (iFetchResourceCallback3 == null) {
                    return;
                }
                iFetchResourceCallback3.fetchFail();
                return;
            }
            BaseConfigItem baseConfigItem3 = this.c;
            i.c(baseConfigItem3);
            String str2 = baseConfigItem3.params;
            i.e(str2, "configItem!!.params");
            final AHETemplateItem aHETemplateItemI = i(str2);
            AHEngine aHEngineG = c40.a.a().b() ? g() : AEHouyiProcessor.s().o();
            l lVar = null;
            AHETemplateItem aHETemplateItemM = aHEngineG == null ? null : aHEngineG.m(aHETemplateItemI);
            if (aHETemplateItemM == null) {
                if (c40.a.a().b()) {
                    x0 x0VarH = h();
                    if (x0VarH != null) {
                        x0VarH.o(new d5.g() { // from class: a40.e
                            public final void onNotificationListener(d5.c cVar) {
                                g.e(aHETemplateItemI, this, cVar);
                            }
                        });
                    }
                } else {
                    AEHouyiProcessor.s().g(new d40.c() { // from class: a40.f
                        @Override // d40.c
                        public final void a(ArrayList arrayList) {
                            g.a(aHETemplateItemI, this, arrayList);
                        }
                    });
                }
                if (aHEngineG != null) {
                    aHEngineG.k(q.b(aHETemplateItemI));
                    lVar = l.a;
                }
            } else {
                k(aHETemplateItemM);
                lVar = l.a;
            }
            Result.constructor-impl(lVar);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    @Override // com.aliexpress.android.globalhouyiadapter.service.res.IAEResourceViewProvider
    public final void fetchResourcePositionViewForClass(@NotNull Activity activity, boolean z, @Nullable IFetchResourceCallback iFetchResourceCallback) {
        final String strConcat;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2041302517")) {
            iSurgeon.surgeon$dispatch("2041302517", new Object[]{this, activity, Boolean.valueOf(z), iFetchResourceCallback});
            return;
        }
        i.f(activity, "activity");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1891478059")) {
            iSurgeon2.surgeon$dispatch("1891478059", new Object[]{this, activity, null, Boolean.valueOf(z), iFetchResourceCallback});
            return;
        }
        this.a = new WeakReference<>(activity);
        this.b = iFetchResourceCallback;
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-344233175")) {
            strConcat = (String) iSurgeon3.surgeon$dispatch("-344233175", new Object[]{this, activity, null});
        } else {
            boolean zIsEmpty = TextUtils.isEmpty(null);
            String strGenerateUri = PopLayer.m().o() != null ? PopLayer.m().o().generateUri(activity, null) : null;
            if (TextUtils.isEmpty(strGenerateUri)) {
                strConcat = !zIsEmpty ? activity.getClass().getName().concat(".null") : activity.getClass().getName();
            } else {
                strConcat = strGenerateUri;
            }
        }
        if (!z) {
            this.e.post(new c(this, strConcat, 0));
            return;
        }
        IGlobalHouyiService iGlobalHouyiService = (IGlobalHouyiService) com.alibaba.droid.ripper.c.getServiceInstance(IGlobalHouyiService.class);
        if (iGlobalHouyiService == null) {
            return;
        }
        iGlobalHouyiService.syncPopLayerRule(new b61.b() { // from class: a40.b
            public final void onBusinessResult(BusinessResult businessResult) {
                g.b(this.a, strConcat, businessResult);
            }
        });
    }

    public final AHEngine g() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1568772575")) {
            return (AHEngine) iSurgeon.surgeon$dispatch("1568772575", new Object[]{this});
        }
        if (this.g == null) {
            synchronized (this) {
                try {
                    if (this.g == null || this.f == null) {
                        x0 x0VarJ = j();
                        this.f = x0VarJ;
                        this.g = x0VarJ == null ? null : x0VarJ.h();
                    }
                    l lVar = l.a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.g;
    }

    public final x0 h() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-136185075")) {
            return (x0) iSurgeon.surgeon$dispatch("-136185075", new Object[]{this});
        }
        if (this.f == null) {
            synchronized (this) {
                try {
                    if (this.f == null) {
                        x0 x0VarJ = j();
                        this.f = x0VarJ;
                        this.g = x0VarJ == null ? null : x0VarJ.h();
                    }
                    l lVar = l.a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f;
    }

    public final AHETemplateItem i(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2048348625")) {
            return (AHETemplateItem) iSurgeon.surgeon$dispatch("-2048348625", new Object[]{this, str});
        }
        JSONObject object = JSON.parseObject(str);
        String string = object.getString("name");
        Long l = object.getLong("version");
        String string2 = object.getString(DialogData.ActionBtn.ACTION_URL);
        JSONObject jSONObject = object.getJSONObject(AHEWrapperView.DATA);
        if (TextUtils.isEmpty(string) || l == null || TextUtils.isEmpty(string2) || jSONObject == null) {
            return null;
        }
        AHETemplateItem aHETemplateItem = new AHETemplateItem();
        aHETemplateItem.name = string;
        aHETemplateItem.version = l.longValue();
        aHETemplateItem.templateUrl = string2;
        return aHETemplateItem;
    }

    @Override // com.aliexpress.android.globalhouyiadapter.service.res.IAEResourceViewProvider
    public final boolean isSameResourcePositionView(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1584667070")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1584667070", new Object[]{this, jSONObject})).booleanValue();
        }
        if (jSONObject == null) {
            return false;
        }
        String string = jSONObject.getString("activityUuid");
        if (TextUtils.isEmpty(string)) {
            return false;
        }
        BaseConfigItem baseConfigItem = this.c;
        return string.equals(baseConfigItem == null ? null : baseConfigItem.activityUuid);
    }

    public final x0 j() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-810551146")) {
            return (x0) iSurgeon.surgeon$dispatch("-810551146", new Object[]{this});
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        x0 x0Var = new x0(com.lazada.msg.ui.component.translationpanel.i.a("AEPoplayer", true));
        t30.f.a("initAHEEngine, costTime: %sms", Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime));
        return x0Var;
    }

    public final void k(AHETemplateItem aHETemplateItem) {
        f0 f0VarM;
        f0 f0VarJ;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "437175732")) {
            iSurgeon.surgeon$dispatch("437175732", new Object[]{this, aHETemplateItem});
            return;
        }
        try {
            AHEngine aHEngineG = c40.a.a().b() ? g() : AEHouyiProcessor.s().o();
            WeakReference<Context> weakReference = this.a;
            f0 f0VarX = null;
            Context context = weakReference == null ? null : weakReference.get();
            if (context == null) {
                IFetchResourceCallback iFetchResourceCallback = this.b;
                if (iFetchResourceCallback == null) {
                    return;
                }
                iFetchResourceCallback.fetchFail();
                return;
            }
            AHERootView aHERootView = (aHEngineG == null || (f0VarM = aHEngineG.M(context, aHETemplateItem)) == null) ? null : (AHERootView) f0VarM.a;
            if (aHERootView == null) {
                aHERootView = (aHEngineG == null || (f0VarJ = aHEngineG.j(context, aHETemplateItem)) == null) ? null : (AHERootView) f0VarJ.a;
            }
            if (aHERootView == null) {
                IFetchResourceCallback iFetchResourceCallback2 = this.b;
                if (iFetchResourceCallback2 == null) {
                    return;
                }
                iFetchResourceCallback2.fetchFail();
                return;
            }
            BaseConfigItem baseConfigItem = this.c;
            JSONObject jSONObject = JSON.parseObject(baseConfigItem == null ? null : baseConfigItem.params).getJSONObject(AHEWrapperView.DATA);
            i.e(jSONObject, AHEWrapperView.DATA);
            BaseConfigItem baseConfigItem2 = this.c;
            jSONObject.put("activityUuid", baseConfigItem2 == null ? null : baseConfigItem2.activityUuid);
            BaseConfigItem baseConfigItem3 = this.c;
            jSONObject.put("uuid", baseConfigItem3 == null ? null : baseConfigItem3.uuid);
            if (aHEngineG != null) {
                f0VarX = aHEngineG.X(context, aHERootView, aHETemplateItem, jSONObject, 0, new AHERenderOptions.a().k(o6.d.f()).c(o6.d.e()).a());
            }
            if (f0VarX != null && f0VarX.c()) {
                IFetchResourceCallback iFetchResourceCallback3 = this.b;
                if (iFetchResourceCallback3 != null) {
                    iFetchResourceCallback3.fetchFail();
                }
            } else {
                IFetchResourceCallback iFetchResourceCallback4 = this.b;
                if (iFetchResourceCallback4 != null) {
                    iFetchResourceCallback4.fetchSuccess(aHERootView);
                }
            }
            Result.constructor-impl(f0VarX);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    @Override // com.aliexpress.android.globalhouyiadapter.service.res.IAEResourceViewProvider
    public final void toggleResourcePositionViewStatus(boolean z) {
        String page;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1739657492")) {
            iSurgeon.surgeon$dispatch("1739657492", new Object[]{this, Boolean.valueOf(z)});
            return;
        }
        if (!z || this.d) {
            return;
        }
        this.d = true;
        HashMap map = new HashMap();
        StringBuilder sb = new StringBuilder("a1z65.");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "504189312")) {
            page = (String) iSurgeon2.surgeon$dispatch("504189312", new Object[]{this});
        } else {
            try {
                ke.e eVarF = kb0.a.c().f();
                if (eVarF == null || !(eVarF instanceof ke.e)) {
                    Result.constructor-impl(l.a);
                    page = "spmb";
                } else {
                    page = eVarF.getPage();
                    if (page == null) {
                        page = InitSecurityBridge.BLANK_STRING;
                    }
                }
            } catch (Throwable th) {
                Result.constructor-impl(kotlin.g.a(th));
            }
        }
        sb.append(page);
        sb.append(".snackbar.0");
        map.put("spm-cnt", sb.toString());
        BaseConfigItem baseConfigItem = this.c;
        JSONObject object = JSON.parseObject(baseConfigItem == null ? null : baseConfigItem.params);
        map.put(TrackConst.HOUYI_TRACK, object != null ? object.getString(TrackConst.TRACK) : null);
        map.put("popTrackTag", "true");
        j.i("Houyi", "Event_SnackBar_Exposure", map);
    }
}
