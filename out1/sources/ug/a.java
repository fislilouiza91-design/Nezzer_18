package ug;

import aj1.j;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.os.Build;
import android.text.TextUtils;
import android.widget.RemoteViews;
import androidx.annotation.RequiresApi;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.core.app.v;
import androidx.core.app.w;
import c1.m;
import com.ahe.android.hybridengine.feature.snapshot.model.AHESnapshotModel;
import com.ahe.android.hybridengine.widget.AHEScrollableLayout;
import com.alibaba.aliexpresshd.notification.PushMessageExt;
import com.alibaba.aliexpresshd.push.pojo.NotificationCustomResult;
import com.alibaba.fastjson.JSON;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.AEApp;
import com.aliexpress.framework.api.pojo.PushMessage;
import com.taobao.orange.OConfigListener;
import com.taobao.orange.OrangeConfig;
import dh.p;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import vg.f;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile a f16480b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ArrayList<String> f16481c = new ArrayList<>(Arrays.asList("system", "coupon", "promotion", "328static", "328smotion", "618dynamic_crowd", "618shanliang"));

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final ArrayList<String> f16482d = new ArrayList<>(Arrays.asList("zipper", "RedEnvelopeRain", "WaterRipple", "redWaterRipple", "seaWave", "seaWaveMoney", "giftBox", "giftBoxIcon"));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f16483a = true;

    /* JADX INFO: renamed from: ug.a$a, reason: collision with other inner class name */
    public class C0211a implements OConfigListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public C0211a() {
        }

        public final void onConfigUpdate(String str, Map<String, String> map) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1521040341")) {
                iSurgeon.surgeon$dispatch("1521040341", new Object[]{this, str, map});
            } else if ("push_config".equals(str)) {
                a.this.f16483a = "true".equals(OrangeConfig.getInstance().getConfig("push_config", "enable_show_gif", "true"));
            }
        }
    }

    public class b implements vg.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f16485a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ NotificationCustomResult f16486b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ PushMessageExt f16487c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ int f16488d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ v f16489e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ String f16490f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ qg.a f16491g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final /* synthetic */ e f16492h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final /* synthetic */ String f16493i;

        public b(String str, NotificationCustomResult notificationCustomResult, PushMessageExt pushMessageExt, int i10, v vVar, String str2, qg.a aVar, e eVar, String str3) {
            this.f16485a = str;
            this.f16486b = notificationCustomResult;
            this.f16487c = pushMessageExt;
            this.f16488d = i10;
            this.f16489e = vVar;
            this.f16490f = str2;
            this.f16491g = aVar;
            this.f16492h = eVar;
            this.f16493i = str3;
        }

        @Override // vg.b
        @RequiresApi(api = 23)
        public final void a(ConcurrentHashMap<String, Object> concurrentHashMap) {
            String str = this.f16485a;
            a aVar = a.this;
            v vVar = this.f16489e;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "931042727")) {
                iSurgeon.surgeon$dispatch("931042727", new Object[]{this, concurrentHashMap});
                return;
            }
            try {
                sf.a.a("CustomUIManager", "bitmapMap:" + concurrentHashMap);
                NotificationCustomResult notificationCustomResult = this.f16486b;
                PushMessageExt pushMessageExt = this.f16487c;
                RemoteViews remoteViewsD = aVar.d(str, notificationCustomResult, pushMessageExt, this.f16488d);
                vVar.f1759z.contentView = remoteViewsD;
                vVar.f1753t = remoteViewsD;
                if (aVar.l()) {
                    vVar.j(new w());
                    vVar.f1755v = remoteViewsD;
                }
                vVar.f1754u = a.this.e(this.f16485a, notificationCustomResult, pushMessageExt, this.f16488d, concurrentHashMap, this.f16490f);
                vVar.f1752s = 1;
                vVar.f(-1);
                vVar.f1744k = 1;
                this.f16491g.b();
                this.f16492h.onSuccess();
            } catch (Exception e10) {
                sf.a.b("CustomUIManager", "SetPushCustomUI_618_Type_Error:" + e10.getMessage());
                HashMap map = new HashMap();
                map.put(AHESnapshotModel.KEY_ERROR_MSG, e10.getMessage());
                map.put("type", str);
                map.put("jumpUrl", this.f16493i);
                j.f("Page_Push", "SetPushCustomUI_618_Type_Error", map);
            }
        }

        @Override // vg.b
        public final void b(List<String> list, List<Exception> list2) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-694344238")) {
                iSurgeon.surgeon$dispatch("-694344238", new Object[]{this, list, list2});
                return;
            }
            try {
                sf.a.b("CustomUIManager", "errors:" + list2);
                HashMap map = new HashMap();
                if (list2 != null && !list2.isEmpty()) {
                    StringBuilder sb2 = new StringBuilder();
                    Iterator<Exception> it = list2.iterator();
                    while (it.hasNext()) {
                        sb2.append(it.next().getMessage());
                        sb2.append(",");
                    }
                    map.put(AHESnapshotModel.KEY_ERROR_MSG, sb2.toString());
                }
                if (list != null && !list.isEmpty()) {
                    StringBuilder sb3 = new StringBuilder();
                    for (int i10 = 0; i10 < list.size(); i10++) {
                        sb3.append(list.get(i10));
                        sb3.append(",");
                    }
                    map.put("urls", sb3.toString());
                }
                j.f("Page_Push", "ImageDownloader_618_Type_onFailure", map);
                e eVar = this.f16492h;
                if (eVar != null) {
                    eVar.onFailure();
                }
            } catch (Exception e10) {
                HashMap map2 = new HashMap();
                map2.put(AHESnapshotModel.KEY_ERROR_MSG, e10.getMessage());
                j.f("Page_Push", "ImageDownloader_onFailure_Report", map2);
            }
        }
    }

    public class c implements vg.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ v f16495a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ qg.a f16496b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ NotificationCustomResult f16497c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ String f16498d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ int f16499e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ String f16500f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ String f16501g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final /* synthetic */ String f16502h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final /* synthetic */ String f16503i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final /* synthetic */ e f16504j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final /* synthetic */ String f16505k;

        public c(v vVar, qg.a aVar, NotificationCustomResult notificationCustomResult, String str, int i10, String str2, String str3, String str4, String str5, e eVar, String str6) {
            this.f16495a = vVar;
            this.f16496b = aVar;
            this.f16497c = notificationCustomResult;
            this.f16498d = str;
            this.f16499e = i10;
            this.f16500f = str2;
            this.f16501g = str3;
            this.f16502h = str4;
            this.f16503i = str5;
            this.f16504j = eVar;
            this.f16505k = str6;
        }

        @Override // vg.b
        @RequiresApi(api = 23)
        public final void a(ConcurrentHashMap<String, Object> concurrentHashMap) {
            e eVar = this.f16504j;
            v vVar = this.f16495a;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1624435432")) {
                iSurgeon.surgeon$dispatch("1624435432", new Object[]{this, concurrentHashMap});
                return;
            }
            try {
                sf.a.a("CustomUIManager", "bitmapMap:" + concurrentHashMap);
                a aVar = a.this;
                qg.a aVar2 = this.f16496b;
                NotificationCustomResult notificationCustomResult = this.f16497c;
                RemoteViews remoteViewsA = a.a(aVar, vVar, aVar2, notificationCustomResult, this.f16498d, this.f16499e, concurrentHashMap, this.f16500f, this.f16501g);
                vVar.f1759z.contentView = remoteViewsA;
                vVar.f1753t = remoteViewsA;
                if (a.this.l()) {
                    RemoteViews remoteViewsA2 = a.a(a.this, vVar, aVar2, notificationCustomResult, this.f16498d, this.f16499e, concurrentHashMap, this.f16500f, this.f16501g);
                    vVar.j(new w());
                    vVar.f1755v = remoteViewsA2;
                }
                vVar.f1754u = a.b(a.this, vVar, aVar2, notificationCustomResult, this.f16498d, this.f16499e, concurrentHashMap, this.f16502h, this.f16503i, this.f16500f, this.f16501g);
                vVar.f1752s = 1;
                vVar.f(-1);
                vVar.f1744k = 1;
                aVar2.b();
                eVar.onSuccess();
            } catch (Exception e10) {
                sf.a.b("CustomUIManager", "SetPushCustomUI_Error:" + e10.getMessage());
                HashMap map = new HashMap();
                map.put(AHESnapshotModel.KEY_ERROR_MSG, e10.getMessage());
                map.put("type", this.f16498d);
                map.put("jumpUrl", this.f16505k);
                j.f("Page_Push", "SetPushCustomUI_Error", map);
                eVar.onFailure();
            }
        }

        @Override // vg.b
        public final void b(List<String> list, List<Exception> list2) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1276595219")) {
                iSurgeon.surgeon$dispatch("1276595219", new Object[]{this, list, list2});
                return;
            }
            try {
                sf.a.b("CustomUIManager", "errors:" + list2);
                HashMap map = new HashMap();
                if (list2 != null && !list2.isEmpty()) {
                    StringBuilder sb2 = new StringBuilder();
                    Iterator<Exception> it = list2.iterator();
                    while (it.hasNext()) {
                        sb2.append(it.next().getMessage());
                        sb2.append(",");
                    }
                    map.put(AHESnapshotModel.KEY_ERROR_MSG, sb2.toString());
                }
                if (list != null && !list.isEmpty()) {
                    StringBuilder sb3 = new StringBuilder();
                    for (int i10 = 0; i10 < list.size(); i10++) {
                        sb3.append(list.get(i10));
                        sb3.append(",");
                    }
                    map.put("urls", sb3.toString());
                }
                j.f("Page_Push", "ImageDownloader_onFailure", map);
                e eVar = this.f16504j;
                if (eVar != null) {
                    eVar.onFailure();
                }
            } catch (Exception e10) {
                HashMap map2 = new HashMap();
                map2.put(AHESnapshotModel.KEY_ERROR_MSG, e10.getMessage());
                j.f("Page_Push", "ImageDownloader_onFailure_Report", map2);
            }
        }
    }

    public class d implements vg.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f16507a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ NotificationCustomResult f16508b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ PushMessageExt f16509c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ int f16510d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ v f16511e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ String f16512f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ qg.a f16513g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final /* synthetic */ e f16514h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final /* synthetic */ String f16515i;

        public d(String str, NotificationCustomResult notificationCustomResult, PushMessageExt pushMessageExt, int i10, v vVar, String str2, qg.a aVar, e eVar, String str3) {
            this.f16507a = str;
            this.f16508b = notificationCustomResult;
            this.f16509c = pushMessageExt;
            this.f16510d = i10;
            this.f16511e = vVar;
            this.f16512f = str2;
            this.f16513g = aVar;
            this.f16514h = eVar;
            this.f16515i = str3;
        }

        @Override // vg.b
        @RequiresApi(api = 23)
        public final void a(ConcurrentHashMap<String, Object> concurrentHashMap) {
            e eVar = this.f16514h;
            int i10 = this.f16510d;
            PushMessageExt pushMessageExt = this.f16509c;
            NotificationCustomResult notificationCustomResult = this.f16508b;
            String str = this.f16507a;
            v vVar = this.f16511e;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1977139159")) {
                iSurgeon.surgeon$dispatch("-1977139159", new Object[]{this, concurrentHashMap});
                return;
            }
            try {
                sf.a.a("CustomUIManager", "bitmapMap:" + concurrentHashMap);
                boolean zEquals = "328static".equals(str);
                RemoteViews remoteViewsC = f.c(zEquals, notificationCustomResult, pushMessageExt, i10);
                vVar.f1759z.contentView = remoteViewsC;
                vVar.f1753t = remoteViewsC;
                if (a.this.l()) {
                    RemoteViews remoteViewsC2 = f.c(zEquals, notificationCustomResult, pushMessageExt, i10);
                    vVar.j(new w());
                    vVar.f1755v = remoteViewsC2;
                }
                vVar.f1754u = f.d(zEquals, notificationCustomResult, pushMessageExt, this.f16510d, concurrentHashMap, this.f16512f);
                vVar.f1752s = 1;
                vVar.f(-1);
                vVar.f1744k = 1;
                this.f16513g.b();
                eVar.onSuccess();
            } catch (Exception e10) {
                sf.a.b("CustomUIManager", "SetPushCustomUI_328_Type_Error:" + e10.getMessage());
                HashMap map = new HashMap();
                map.put(AHESnapshotModel.KEY_ERROR_MSG, e10.getMessage());
                map.put("type", str);
                map.put("jumpUrl", this.f16515i);
                j.f("Page_Push", "SetPushCustomUI_328_Type_Error", map);
                eVar.onFailure();
            }
        }

        @Override // vg.b
        public final void b(List<String> list, List<Exception> list2) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1047432620")) {
                iSurgeon.surgeon$dispatch("-1047432620", new Object[]{this, list, list2});
                return;
            }
            try {
                sf.a.b("CustomUIManager", "errors:" + list2);
                HashMap map = new HashMap();
                if (list2 != null && !list2.isEmpty()) {
                    StringBuilder sb2 = new StringBuilder();
                    Iterator<Exception> it = list2.iterator();
                    while (it.hasNext()) {
                        sb2.append(it.next().getMessage());
                        sb2.append(",");
                    }
                    map.put(AHESnapshotModel.KEY_ERROR_MSG, sb2.toString());
                }
                if (list != null && !list.isEmpty()) {
                    StringBuilder sb3 = new StringBuilder();
                    for (int i10 = 0; i10 < list.size(); i10++) {
                        sb3.append(list.get(i10));
                        sb3.append(",");
                    }
                    map.put("urls", sb3.toString());
                }
                j.f("Page_Push", "ImageDownloader_328_Type_onFailure", map);
                e eVar = this.f16514h;
                if (eVar != null) {
                    eVar.onFailure();
                }
            } catch (Throwable th2) {
                HashMap map2 = new HashMap();
                map2.put(AHESnapshotModel.KEY_ERROR_MSG, th2.getMessage());
                j.f("Page_Push", "ImageDownloader_onFailure_Report", map2);
            }
        }
    }

    public interface e {
        void onFailure();

        void onSuccess();
    }

    public static RemoteViews a(a aVar, v vVar, qg.a aVar2, NotificationCustomResult notificationCustomResult, String str, int i10, ConcurrentHashMap concurrentHashMap, String str2, String str3) {
        aVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2083263205")) {
            return (RemoteViews) iSurgeon.surgeon$dispatch("2083263205", new Object[]{aVar, vVar, aVar2, notificationCustomResult, str, Integer.valueOf(i10), concurrentHashMap, str2, str3});
        }
        sf.a.a("CustomUIManager", "generateCollapseContentViews,type:" + str);
        if ("coupon".equals(str)) {
            return f.j(notificationCustomResult, i10, concurrentHashMap, str2, str3);
        }
        return "promotion".equals(str) ? f.i(vVar, aVar2, notificationCustomResult, i10, concurrentHashMap, str2, str3) : f.m(notificationCustomResult, 48, i10, concurrentHashMap, str2, str3);
    }

    public static RemoteViews b(a aVar, v vVar, qg.a aVar2, NotificationCustomResult notificationCustomResult, String str, int i10, ConcurrentHashMap concurrentHashMap, String str2, String str3, String str4, String str5) {
        aVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-442247445")) {
            return (RemoteViews) iSurgeon.surgeon$dispatch("-442247445", new Object[]{aVar, vVar, aVar2, notificationCustomResult, str, Integer.valueOf(i10), concurrentHashMap, str2, str3, str4, str5});
        }
        sf.a.a("CustomUIManager", "generateExpandedContentViewByType,type:" + str);
        if (TextUtils.isEmpty(str2) || !(concurrentHashMap.get(str2) instanceof Bitmap)) {
            if ("coupon".equals(str)) {
                return f.j(notificationCustomResult, i10, concurrentHashMap, str4, str5);
            }
            return "promotion".equals(str) ? f.i(vVar, aVar2, notificationCustomResult, i10, concurrentHashMap, str4, str5) : f.m(notificationCustomResult, 48, i10, concurrentHashMap, str4, str5);
        }
        if ("coupon".equals(str)) {
            return f.l(notificationCustomResult, i10, concurrentHashMap, str4, str5, str2, str3);
        }
        return "promotion".equals(str) ? f.k(vVar, aVar2, notificationCustomResult, i10, concurrentHashMap, str4, str5, str2, str3) : f.m(notificationCustomResult, AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR, i10, concurrentHashMap, str2, str3);
    }

    public static a g() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-496697413")) {
            return (a) iSurgeon.surgeon$dispatch("-496697413", new Object[0]);
        }
        if (f16480b == null) {
            synchronized (a.class) {
                try {
                    if (f16480b == null) {
                        f16480b = new a();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f16480b;
    }

    public final void c(PushMessageExt pushMessageExt, v vVar, int i10, e eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-500211151")) {
            iSurgeon.surgeon$dispatch("-500211151", new Object[]{this, pushMessageExt, vVar, Integer.valueOf(i10), eVar});
            return;
        }
        String str = pushMessageExt.exts.get("customUI");
        try {
            NotificationCustomResult notificationCustomResult = (NotificationCustomResult) JSON.parseObject(str, NotificationCustomResult.class);
            if (notificationCustomResult == null) {
                sf.a.b("CustomUIManager", "customResult is null");
                HashMap map = new HashMap();
                map.put(AHESnapshotModel.KEY_ERROR_MSG, "customResult is null");
                map.put("customUIJsonStr", str);
                j.f("Page_Push", "ParseCustomUIError", map);
                eVar.onFailure();
                return;
            }
            String type = notificationCustomResult.getType();
            if ("system".equals(type) || "coupon".equals(type) || "promotion".equals(type)) {
                j(notificationCustomResult, str, pushMessageExt, vVar, i10, eVar);
                return;
            }
            if ("328static".equals(type) || "328smotion".equals(type)) {
                h(notificationCustomResult, str, pushMessageExt, vVar, i10, eVar);
            } else if ("618dynamic_crowd".equals(type) || "618shanliang".equals(type)) {
                i(notificationCustomResult, str, pushMessageExt, vVar, i10, eVar);
            }
        } catch (Exception e10) {
            sf.a.b("CustomUIManager", "ParseCustomUIError:" + e10.getMessage());
            HashMap map2 = new HashMap();
            map2.put(AHESnapshotModel.KEY_ERROR_MSG, e10.getMessage());
            map2.put("customUIJsonStr", str);
            j.f("Page_Push", "ParseCustomUIError", map2);
            eVar.onFailure();
        }
    }

    public final RemoteViews d(String str, NotificationCustomResult notificationCustomResult, PushMessageExt pushMessageExt, int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "165639855")) {
            return (RemoteViews) iSurgeon.surgeon$dispatch("165639855", new Object[]{this, str, notificationCustomResult, pushMessageExt, Integer.valueOf(i10)});
        }
        if ("618dynamic_crowd".equals(str)) {
            return f.g(notificationCustomResult, pushMessageExt, i10);
        }
        if ("618shanliang".equals(str)) {
            return f.e(notificationCustomResult, pushMessageExt, i10);
        }
        sf.a.b("CustomUIManager", "UnSupport custom ui type:" + str);
        return null;
    }

    public final RemoteViews e(String str, NotificationCustomResult notificationCustomResult, PushMessageExt pushMessageExt, int i10, ConcurrentHashMap<String, Object> concurrentHashMap, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1454077506")) {
            return (RemoteViews) iSurgeon.surgeon$dispatch("1454077506", new Object[]{this, str, notificationCustomResult, pushMessageExt, Integer.valueOf(i10), concurrentHashMap, str2});
        }
        if ("618dynamic_crowd".equals(str)) {
            return f.h(notificationCustomResult, pushMessageExt, i10, concurrentHashMap, str2);
        }
        if ("618shanliang".equals(str)) {
            return f.f(notificationCustomResult, pushMessageExt, i10, concurrentHashMap, str2);
        }
        sf.a.b("CustomUIManager", "UnSupport custom ui type:" + str);
        return null;
    }

    public final String f(PushMessageExt pushMessageExt) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-428033455")) {
            return (String) iSurgeon.surgeon$dispatch("-428033455", new Object[]{this, pushMessageExt});
        }
        Map<String, String> map = pushMessageExt.exts;
        if (map != null) {
            String str = map.get("customUI");
            if (!TextUtils.isEmpty(str)) {
                try {
                    return ((NotificationCustomResult) JSON.parseObject(str, NotificationCustomResult.class)).getType();
                } catch (Exception e10) {
                    sf.a.b("CustomUIManager", "ParseCustomUIError:" + e10.getMessage());
                    HashMap map2 = new HashMap();
                    map2.put(AHESnapshotModel.KEY_ERROR_MSG, e10.getMessage());
                    j.f("Page_Push", "ParseCustomUIError", map2);
                    return CodeInputView.EMPTY_TEXT;
                }
            }
        }
        return CodeInputView.EMPTY_TEXT;
    }

    public final void h(NotificationCustomResult notificationCustomResult, String str, PushMessageExt pushMessageExt, v vVar, int i10, e eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-695633401")) {
            iSurgeon.surgeon$dispatch("-695633401", new Object[]{this, notificationCustomResult, str, pushMessageExt, vVar, Integer.valueOf(i10), eVar});
            return;
        }
        String type = notificationCustomResult.getType();
        String bgExpSubUrl = notificationCustomResult.getBgExpSubUrl();
        String url = pushMessageExt.getUrl();
        sf.a.a("CustomUIManager", "jumpUrl:" + url);
        sf.a.a("CustomUIManager", "customResult:" + notificationCustomResult);
        HashMap map = new HashMap();
        map.put(AHEScrollableLayout.MSG_PROPERTY_data, notificationCustomResult.toString());
        map.put("type", type);
        map.put("jumpUrl", url);
        p.a("Push_CustomUI", map);
        j.d("Page_Push", "Push_CustomUI", map);
        qg.a aVar = new qg.a(vVar, i10);
        if (TextUtils.isEmpty(bgExpSubUrl)) {
            bgExpSubUrl = ((PushMessage) pushMessageExt).icon;
        }
        if (TextUtils.isEmpty(bgExpSubUrl)) {
            bgExpSubUrl = "https://ae-pic-a1.aliexpress-media.com/kf/S3202a1fd05e940859020df980d18f5a21.png";
        }
        String str2 = bgExpSubUrl;
        aVar.c(str2, new d(type, notificationCustomResult, pushMessageExt, i10, vVar, str2, aVar, eVar, url));
    }

    public final void i(NotificationCustomResult notificationCustomResult, String str, PushMessageExt pushMessageExt, v vVar, int i10, e eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1546390315")) {
            iSurgeon.surgeon$dispatch("1546390315", new Object[]{this, notificationCustomResult, str, pushMessageExt, vVar, Integer.valueOf(i10), eVar});
            return;
        }
        String type = notificationCustomResult.getType();
        String bgExpSubUrl = notificationCustomResult.getBgExpSubUrl();
        String url = pushMessageExt.getUrl();
        sf.a.a("CustomUIManager", "handle618CustomUI,jumpUrl:" + url + ",customResult:" + notificationCustomResult);
        HashMap map = new HashMap();
        map.put(AHEScrollableLayout.MSG_PROPERTY_data, notificationCustomResult.toString());
        map.put("type", type);
        map.put("jumpUrl", url);
        p.a("Push_CustomUI", map);
        j.d("Page_Push", "Push_CustomUI", map);
        qg.a aVar = new qg.a(vVar, i10);
        if (TextUtils.isEmpty(bgExpSubUrl)) {
            bgExpSubUrl = ((PushMessage) pushMessageExt).icon;
        }
        if (TextUtils.isEmpty(bgExpSubUrl)) {
            "618shanliang".equals(type);
            bgExpSubUrl = "https://ae-pic-a1.aliexpress-media.com/kf/S3202a1fd05e940859020df980d18f5a21.png";
        }
        String str2 = bgExpSubUrl;
        aVar.c(str2, new b(type, notificationCustomResult, pushMessageExt, i10, vVar, str2, aVar, eVar, url));
    }

    public final void j(NotificationCustomResult notificationCustomResult, String str, PushMessageExt pushMessageExt, v vVar, int i10, e eVar) {
        String bgUrl;
        String bgSubUrl;
        String bgExpUrl;
        String bgExpSubUrl;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1697946766")) {
            iSurgeon.surgeon$dispatch("1697946766", new Object[]{this, notificationCustomResult, str, pushMessageExt, vVar, Integer.valueOf(i10), eVar});
            return;
        }
        AEApp aEApp = com.aidc.immortal.a.f6247a;
        String type = notificationCustomResult.getType();
        if (f.q(aEApp)) {
            bgUrl = notificationCustomResult.getBgUrlDark();
            bgSubUrl = notificationCustomResult.getBgSubUrlDark();
            bgExpUrl = notificationCustomResult.getBgExpUrlDark();
            bgExpSubUrl = notificationCustomResult.getBgExpSubUrlDark();
            if (TextUtils.isEmpty(bgUrl)) {
                bgUrl = notificationCustomResult.getBgUrl();
            }
            if (TextUtils.isEmpty(bgSubUrl)) {
                bgSubUrl = notificationCustomResult.getBgSubUrl();
            }
            if (TextUtils.isEmpty(bgExpUrl)) {
                bgExpUrl = notificationCustomResult.getBgExpUrl();
            }
            if (TextUtils.isEmpty(bgExpSubUrl)) {
                bgExpSubUrl = notificationCustomResult.getBgExpSubUrl();
            }
        } else {
            bgUrl = notificationCustomResult.getBgUrl();
            bgSubUrl = notificationCustomResult.getBgSubUrl();
            bgExpUrl = notificationCustomResult.getBgExpUrl();
            bgExpSubUrl = notificationCustomResult.getBgExpSubUrl();
        }
        String str2 = bgUrl;
        String str3 = bgSubUrl;
        String str4 = bgExpUrl;
        String str5 = bgExpSubUrl;
        String url = pushMessageExt.getUrl();
        sf.a.a("CustomUIManager", "jumpUrl:" + url);
        sf.a.a("CustomUIManager", "customResult:" + notificationCustomResult);
        HashMap map = new HashMap();
        map.put(AHEScrollableLayout.MSG_PROPERTY_data, notificationCustomResult.toString());
        map.put("type", type);
        map.put("jumpUrl", url);
        p.a("Push_CustomUI", map);
        j.d("Page_Push", "Push_CustomUI", map);
        qg.a aVar = new qg.a(vVar, i10);
        ArrayList arrayList = new ArrayList();
        if (!TextUtils.isEmpty(str2)) {
            arrayList.add(str2);
        }
        if (!TextUtils.isEmpty(str3)) {
            arrayList.add(str3);
        }
        if (!TextUtils.isEmpty(str4)) {
            arrayList.add(str4);
        }
        if (!TextUtils.isEmpty(str5)) {
            arrayList.add(str5);
        }
        aVar.d(arrayList, new c(vVar, aVar, notificationCustomResult, type, i10, str2, str3, str4, str5, eVar, url));
    }

    public final void k() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-215137747")) {
            iSurgeon.surgeon$dispatch("-215137747", new Object[]{this});
            return;
        }
        this.f16483a = "true".equals(OrangeConfig.getInstance().getConfig("push_config", "enable_show_gif", "true"));
        sf.a.a("CustomUIManager", "initialize enableShowGif:" + this.f16483a);
        OrangeConfig.getInstance().registerListener(new String[]{"push_config"}, new C0211a(), true);
    }

    public final boolean l() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1038503494")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1038503494", new Object[]{this})).booleanValue();
        }
        return Build.VERSION.SDK_INT < 31;
    }

    public final boolean m(PushMessageExt pushMessageExt) {
        Map<String, String> map;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "500814342")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("500814342", new Object[]{this, pushMessageExt})).booleanValue();
        }
        if (n() && (map = pushMessageExt.exts) != null) {
            String str = map.get("customUI");
            if (!TextUtils.isEmpty(str)) {
                try {
                    return f16481c.contains(((NotificationCustomResult) JSON.parseObject(str, NotificationCustomResult.class)).getType());
                } catch (Exception e10) {
                    sf.a.b("CustomUIManager", "ParseCustomUIError:" + e10.getMessage());
                    HashMap map2 = new HashMap();
                    map2.put(AHESnapshotModel.KEY_ERROR_MSG, e10.getMessage());
                    j.f("Page_Push", "ParseCustomUIError", map2);
                }
            }
        }
        return false;
    }

    public final boolean n() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "495806781")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("495806781", new Object[]{this})).booleanValue();
        }
        int i10 = Build.VERSION.SDK_INT;
        if (i10 < 30 && m.a() <= 720 && Resources.getSystem().getDisplayMetrics().heightPixels <= 1600) {
            j.f("Page_Push", "UnSupportCustomUI", (Map) null);
            return false;
        }
        if (i10 <= 30) {
            String str = Build.MANUFACTURER;
            if ("OnePlus".equals(str) || "Oppo".equalsIgnoreCase(str)) {
                return false;
            }
        }
        return true;
    }

    public final boolean o() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1730796937") ? ((Boolean) iSurgeon.surgeon$dispatch("-1730796937", new Object[]{this})).booleanValue() : this.f16483a;
    }

    public final boolean p(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-887883412")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-887883412", new Object[]{this, str})).booleanValue();
        }
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return f16482d.contains(str);
    }
}
