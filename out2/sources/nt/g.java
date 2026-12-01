package nt;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.taobao.windvane.extra.uc.v;
import android.text.TextUtils;
import android.util.Log;
import androidx.core.app.a0;
import androidx.room.j;
import com.ahe.android.hybridengine.feature.snapshot.model.AHESnapshotModel;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.pojo.IAncItemModel;
import com.aliexpress.anc.core.container.snapshot.AncSnapshotManager;
import com.aliexpress.android.galaxy.common.model.GalaxyTemplate;
import com.aliexpress.android.galaxy.datamodel.imp.GalaxyComponent;
import com.aliexpress.android.globalhouyiadapter.service.IGlobalHouyiService;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import com.taobao.android.ultron.common.model.IDMComponent;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Result;
import kotlin.collections.EmptyList;
import kotlin.collections.h0;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class g {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a j = new a();
    public static boolean k = Log.isLoggable("optSortSPData", 2);

    @NotNull
    public final String a;

    @NotNull
    public final String b;

    @NotNull
    public final String c;
    public boolean d;
    public volatile boolean e;
    public int f;

    @NotNull
    public final b g;

    @NotNull
    public final ConcurrentHashMap<String, c> h;

    @NotNull
    public final LinkedHashMap i;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public final boolean a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-311045307") ? ((Boolean) iSurgeon.surgeon$dispatch("-311045307", new Object[]{this})).booleanValue() : g.k;
        }

        public final void b() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1663347673")) {
                iSurgeon.surgeon$dispatch("-1663347673", new Object[]{this, Boolean.TRUE});
            } else {
                g.k = true;
            }
        }
    }

    public final class b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Nullable
        public Handler a;

        @Nullable
        public HandlerThread b;

        @NotNull
        public final a c;

        @NotNull
        public final com.aliexpress.module.cart.engine.h d;

        public static final class a implements Runnable {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @Nullable
            public Context a;

            @NotNull
            public String b = InitSecurityBridge.BLANK_STRING;

            @Nullable
            public List<? extends IAncItemModel> c;
            public final /* synthetic */ g e;

            public a(g gVar) {
                this.e = gVar;
            }

            public final void a(@Nullable Context context) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "659553878")) {
                    iSurgeon.surgeon$dispatch("659553878", new Object[]{this, context});
                } else {
                    this.a = context;
                }
            }

            public final void b(@Nullable List<? extends IAncItemModel> list) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "704305546")) {
                    iSurgeon.surgeon$dispatch("704305546", new Object[]{this, list});
                } else {
                    this.c = list;
                }
            }

            public final void c(@NotNull String str) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "1742620657")) {
                    iSurgeon.surgeon$dispatch("1742620657", new Object[]{this, str});
                } else {
                    i.f(str, "<set-?>");
                    this.b = str;
                }
            }

            @Override // java.lang.Runnable
            public final void run() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-1700915765")) {
                    iSurgeon.surgeon$dispatch("-1700915765", new Object[]{this});
                    return;
                }
                b bVar = b.this;
                Handler handler = bVar.a;
                if (handler != null) {
                    handler.removeCallbacks(bVar.d);
                }
                g gVar = this.e;
                if (gVar.d && this.c != null && this.a != null) {
                    gVar.e = true;
                    g gVar2 = this.e;
                    Context context = this.a;
                    i.c(context);
                    String str = this.b;
                    List<? extends IAncItemModel> list = this.c;
                    i.c(list);
                    gVar2.h(context, str, list);
                    this.e.e = false;
                }
                b bVar2 = b.this;
                Handler handler2 = bVar2.a;
                if (handler2 == null) {
                    return;
                }
                handler2.postDelayed(bVar2.d, 60000L);
            }
        }

        public b(g gVar) {
            i.f(gVar, "this$0");
            this.c = new a(gVar);
            this.d = new com.aliexpress.module.cart.engine.h(this, 1);
        }

        public static void a(b bVar) {
            Looper looper;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-895961726")) {
                iSurgeon.surgeon$dispatch("-895961726", new Object[]{bVar});
                return;
            }
            i.f(bVar, "this$0");
            Handler handler = bVar.a;
            if (handler != null) {
                handler.removeCallbacksAndMessages(null);
            }
            HandlerThread handlerThread = bVar.b;
            if (handlerThread != null && (looper = handlerThread.getLooper()) != null) {
                looper.quit();
            }
            bVar.b = null;
            bVar.a = null;
        }

        public final void b() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-239734412")) {
                iSurgeon.surgeon$dispatch("-239734412", new Object[]{this});
            } else {
                c();
                this.d.run();
            }
        }

        public final void c() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "893945841")) {
                iSurgeon.surgeon$dispatch("893945841", new Object[]{this});
                return;
            }
            Handler handler = this.a;
            a aVar = this.c;
            if (handler != null) {
                handler.removeCallbacks(aVar);
            }
            aVar.a(null);
            aVar.c(InitSecurityBridge.BLANK_STRING);
            aVar.b(null);
        }

        public final void d(@NotNull Context context, @NotNull String str, @NotNull List<? extends IAncItemModel> list) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1767869100")) {
                iSurgeon.surgeon$dispatch("-1767869100", new Object[]{this, context, str, list});
                return;
            }
            i.f(context, "context");
            i.f(str, "tag");
            i.f(list, "remoteData");
            if (wt.h.a.c()) {
                System.out.println((Object) "AncSPMonitor-->: Snapshot post compensateRunnable ... ");
            }
            if (this.a == null) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "1112185496")) {
                    iSurgeon2.surgeon$dispatch("1112185496", new Object[]{this});
                } else {
                    HandlerThread handlerThreadB = a0.b("AncSpCompensate");
                    this.a = new Handler(handlerThreadB.getLooper());
                    this.b = handlerThreadB;
                }
            }
            Handler handler = this.a;
            if (handler == null) {
                return;
            }
            a aVar = this.c;
            aVar.a(context);
            aVar.c(str);
            aVar.b(list);
            l lVar = l.a;
            handler.postDelayed(aVar, wt.d.a.f());
        }
    }

    public final class c {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final String a;

        @NotNull
        public final LinkedHashMap b;

        @NotNull
        public final LinkedHashMap c;

        @NotNull
        public final ArrayList<AHESnapshotModel> d;
        public final /* synthetic */ g e;

        public c(@NotNull g gVar, String str) {
            i.f(gVar, "this$0");
            i.f(str, "currentRemoteDataTag");
            this.e = gVar;
            this.a = str;
            this.b = new LinkedHashMap();
            this.c = new LinkedHashMap();
            this.d = new ArrayList<>();
        }

        public static int a(Integer num, Integer num2) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1729857747")) {
                return ((Integer) iSurgeon.surgeon$dispatch("-1729857747", new Object[]{num, num2})).intValue();
            }
            return (num == null ? 0 : num.intValue()) - (num2 != null ? num2.intValue() : 0);
        }

        public static int b(Integer num, Integer num2) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1469260105")) {
                return ((Integer) iSurgeon.surgeon$dispatch("1469260105", new Object[]{num, num2})).intValue();
            }
            return (num == null ? 0 : num.intValue()) - (num2 != null ? num2.intValue() : 0);
        }

        public final void c(int i, JSONArray jSONArray, List list) {
            List<IDMComponent> listB;
            Object next;
            IDMComponent iDMComponent;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2139139100")) {
                iSurgeon.surgeon$dispatch("2139139100", new Object[]{this, list, Integer.valueOf(i), jSONArray});
                return;
            }
            JSONObject jSONObjectH = gt.a.h(((IAncItemModel) list.get(i)).getData());
            if (jSONObjectH == null) {
                return;
            }
            f fVarC = e.a.c();
            if (fVarC == null || (listB = fVarC.b()) == null) {
                iDMComponent = null;
            } else {
                Iterator<T> it = listB.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!i.a(gt.a.d((IDMComponent) next), jSONObjectH.getString("id")));
                iDMComponent = (IDMComponent) next;
            }
            Object data = ((IAncItemModel) list.get(i)).getData();
            JSONObject jSONObjectC = gt.a.c(data);
            if (!(jSONObjectC == null ? false : i.a(jSONObjectC.getBoolean("spResult"), Boolean.FALSE)) || iDMComponent == null) {
                return;
            }
            String strF = gt.a.f(data);
            String strG = gt.a.g(data);
            String strF2 = gt.a.f(iDMComponent);
            String strG2 = gt.a.g(iDMComponent);
            if (!TextUtils.isEmpty(strF) && !TextUtils.isEmpty(strG) && i.a(strF, strF2) && i.a(strG, strG2)) {
                JSONObject data2 = iDMComponent.getData();
                if (data2 != null ? i.a(data2.getBoolean("isAHESP"), Boolean.TRUE) : false) {
                    jSONArray.add(iDMComponent);
                    e eVar = e.a;
                    eVar.r(eVar.f() + 1);
                    AHESnapshotModel.Companion companion = AHESnapshotModel.Companion;
                    JSONObject data3 = iDMComponent.getData();
                    if (data3 == null) {
                        data3 = new JSONObject();
                    }
                    AHESnapshotModel aHESnapshotModelFromJSON = companion.fromJSON(data3);
                    if (aHESnapshotModelFromJSON != null) {
                        this.d.add(aHESnapshotModelFromJSON);
                    }
                    if (wt.h.a.c()) {
                        StringBuilder sb = new StringBuilder("AncSPMonitor-->: ");
                        JSONObject jSONObjectA = gt.a.a(iDMComponent);
                        System.out.println((Object) j.e(sb, "从本地快照进行补足 floor -------> ", jSONObjectA != null ? jSONObjectA.getString("floorName") : null));
                        return;
                    }
                    return;
                }
            }
            jSONArray.add(jSONObjectH);
            if (wt.h.a.c()) {
                StringBuilder sb2 = new StringBuilder("AncSPMonitor-->: ");
                sb2.append("valid mix floor -------> " + ((IAncItemModel) list.get(i)).getFloorName() + " -- " + ((Object) jSONObjectH.getString("containerType")));
                System.out.println((Object) sb2.toString());
            }
        }

        public final int d(@NotNull String str, int i, @NotNull List<? extends IAncItemModel> list) {
            g gVar = this.e;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1751381362")) {
                return ((Integer) iSurgeon.surgeon$dispatch("-1751381362", new Object[]{this, str, Integer.valueOf(i), list})).intValue();
            }
            try {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.putAll(gVar.i);
                linkedHashMap.putAll(this.b);
                return linkedHashMap.size() < i ? linkedHashMap.size() : m(str, i, list).size();
            } catch (Exception e) {
                if (!wt.h.a.c()) {
                    return -1;
                }
                String str2 = gVar.a;
                e.toString();
                return -1;
            }
        }

        @NotNull
        public final JSONArray e(@NotNull String str, int i, @NotNull List<? extends IAncItemModel> list) {
            g gVar = this.e;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2020687177")) {
                return (JSONArray) iSurgeon.surgeon$dispatch("2020687177", new Object[]{this, str, Integer.valueOf(i), list});
            }
            try {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.putAll(gVar.i);
                linkedHashMap.putAll(this.b);
                return n(str, i, list, linkedHashMap);
            } catch (Exception e) {
                if (wt.h.a.c()) {
                    String str2 = gVar.a;
                    e.toString();
                }
                return new JSONArray();
            }
        }

        public final void f() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2071550527")) {
                iSurgeon.surgeon$dispatch("-2071550527", new Object[]{this});
                return;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.putAll(this.e.i);
            LinkedHashMap linkedHashMap2 = this.b;
            linkedHashMap.putAll(linkedHashMap2);
            linkedHashMap2.clear();
            linkedHashMap2.putAll(linkedHashMap);
        }

        public final void g(List<? extends IAncItemModel> list) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "946694705")) {
                iSurgeon.surgeon$dispatch("946694705", new Object[]{this, list});
                return;
            }
            try {
                for (Map.Entry entry : this.c.entrySet()) {
                    ((Map) entry.getValue()).put("back_field", gt.a.c(list.get(((Number) entry.getKey()).intValue()).getData()));
                }
                Result.constructor-impl(l.a);
            } catch (Throwable th) {
                Result.constructor-impl(kotlin.g.a(th));
            }
        }

        public final void h(@NotNull JSONObject jSONObject, @NotNull String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1676564748")) {
                iSurgeon.surgeon$dispatch("1676564748", new Object[]{this, str, jSONObject});
                return;
            }
            i.f(jSONObject, AHEWrapperView.DATA);
            jSONObject.put("SP_REMOTE_DATA_TAG", this.a);
            this.b.put(str, jSONObject);
            this.e.d = true;
            if (wt.h.a.c()) {
                System.out.println((Object) ("AncSPMonitor-->: " + i.l(jSONObject.getString("floorName"), "Snapshot save floor: ")));
            }
        }

        public final synchronized boolean i(@NotNull Context context, @NotNull String str, @NotNull List<? extends IAncItemModel> list) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1675874070")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-1675874070", new Object[]{this, context, str, list})).booleanValue();
            }
            i.f(context, "context");
            i.f(str, "tag");
            i.f(list, "remoteData");
            if (this.e.e && wt.h.a.c()) {
                System.out.println((Object) "AncSPMonitor-->: SnapShot save by Compensate !!!!");
            }
            try {
                this.e.g.c();
                f();
                e eVar = e.a;
                eVar.k();
                eVar.n(list.size());
                eVar.u(this.b.size());
                this.e.d = false;
                if (this.b.size() < this.e.f) {
                    eVar.m(((Object) eVar.a()) + '/' + this.e.a + " SnapShot spMap size " + this.b.size() + " < " + this.e.f + ' ');
                    this.e.k(null, false);
                    if (!this.e.e) {
                        this.e.g.d(context, str, list);
                    }
                    return false;
                }
                JSONArray jSONArrayK = g.j.a() ? k(str, list) : j(str, list);
                int size = jSONArrayK.size();
                g gVar = this.e;
                if (size < gVar.f) {
                    eVar.m(((Object) eVar.a()) + '/' + this.e.a + " SnapShot sortSpData size " + jSONArrayK.size() + " < " + this.e.f + ' ');
                    this.e.k(null, false);
                    if (!this.e.e) {
                        this.e.g.d(context, str, list);
                    }
                    return false;
                }
                String jSONString = JSON.toJSONString(jSONArrayK);
                i.e(jSONString, "toJSONString(array)");
                gVar.m(jSONString);
                g(list);
                this.c.clear();
                this.e.k(this.d, true);
                wt.h hVar = wt.h.a;
                g gVar2 = this.e;
                if (hVar.c()) {
                    StringBuilder sb = new StringBuilder("AncSPMonitor-->: ");
                    sb.append("SnapShot save success! " + gVar2.a + ' ' + str);
                    System.out.println((Object) sb.toString());
                }
                this.e.h.remove(str);
                return true;
            } catch (Exception e) {
                wt.h hVar2 = wt.h.a;
                g gVar3 = this.e;
                if (hVar2.c()) {
                    String str2 = gVar3.a;
                    e.toString();
                }
                nt.b.a.b(this.e.a, i.l(e, "SnapShot save error："));
                e.a.m(this.e.a + " SnapShot save error：" + ((Object) n4.a.a(e)));
                this.e.k(null, false);
                return false;
            }
        }

        public final JSONArray j(String str, List<? extends IAncItemModel> list) {
            g gVar;
            int size;
            int size2;
            int i = 1;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1932012217")) {
                return (JSONArray) iSurgeon.surgeon$dispatch("-1932012217", new Object[]{this, str, list});
            }
            if (wt.h.a.c()) {
                System.out.println((Object) "AncSPMonitor-->: start filter valid floor ------->");
            }
            LinkedHashMap linkedHashMap = this.c;
            linkedHashMap.clear();
            Iterator it = this.b.entrySet().iterator();
            int i2 = 0;
            while (true) {
                boolean zHasNext = it.hasNext();
                gVar = this.e;
                if (!zHasNext) {
                    break;
                }
                Map.Entry entry = (Map.Entry) it.next();
                if (i.a(((JSONObject) entry.getValue()).getString("SP_REMOTE_DATA_TAG"), str) || g.a(gVar, (JSONObject) entry.getValue()) != null) {
                    String string = ((JSONObject) entry.getValue()).getString("filePath");
                    if (string != null && string.length() != 0) {
                        i2 += i;
                    }
                    int size3 = list.size() - 1;
                    if (size3 >= 0) {
                        int i3 = 0;
                        while (true) {
                            int i4 = i3 + 1;
                            Object data = list.get(i3).getData();
                            if (i.a(gt.a.d(data), ((JSONObject) entry.getValue()).getString("id"))) {
                                if (!i.a(((JSONObject) entry.getValue()).getString("SP_REMOTE_DATA_TAG"), str) && !i.a(g.a(gVar, (JSONObject) entry.getValue()), gt.a.c(data))) {
                                    break;
                                }
                                if (wt.h.a.c()) {
                                    StringBuilder sb = new StringBuilder("AncSPMonitor-->: ");
                                    sb.append("valid floor -------> " + (i.a(g.a(gVar, (JSONObject) entry.getValue()), gt.a.c(data)) ? "cached floor " : "new floor ") + ' ' + ((Object) ((JSONObject) entry.getValue()).getString("floorName")));
                                    System.out.println((Object) sb.toString());
                                }
                                linkedHashMap.put(Integer.valueOf(i3), entry.getValue());
                                break;
                            }
                            if (i4 > size3) {
                                break;
                            }
                            i3 = i4;
                        }
                    }
                    i = 1;
                } else {
                    e eVar = e.a;
                    eVar.m(i.l("/tag changed ！", eVar.a()));
                }
            }
            JSONArray jSONArray = new JSONArray();
            if (i2 < gVar.f) {
                e eVar2 = e.a;
                eVar2.m(((Object) eVar2.a()) + "/sort validSize<" + gVar.f + ' ');
                return jSONArray;
            }
            for (Map.Entry entry2 : h0.d(linkedHashMap, new h()).entrySet()) {
                int size4 = jSONArray.size();
                Object key = entry2.getKey();
                i.e(key, "it.key");
                if (size4 < ((Number) key).intValue()) {
                    int size5 = jSONArray.size();
                    Object key2 = entry2.getKey();
                    i.e(key2, "it.key");
                    int iIntValue = ((Number) key2).intValue();
                    if (size5 < iIntValue) {
                        while (true) {
                            int i5 = size5 + 1;
                            JSONObject jSONObjectH = gt.a.h(list.get(size5).getData());
                            if (jSONObjectH != null) {
                                jSONArray.add(jSONObjectH);
                                if (wt.h.a.c()) {
                                    StringBuilder sb2 = new StringBuilder("AncSPMonitor-->: ");
                                    sb2.append("valid mix floor -------> " + list.get(size5).getFloorName() + " -- " + ((Object) jSONObjectH.getString("containerType")));
                                    System.out.println((Object) sb2.toString());
                                }
                            }
                            if (i5 >= iIntValue) {
                                break;
                            }
                            size5 = i5;
                        }
                    }
                }
                Object value = entry2.getValue();
                i.e(value, "it.value");
                ((Map) value).put("back_field", null);
                jSONArray.add(entry2.getValue());
            }
            if (jSONArray.size() < list.size() && (size = jSONArray.size()) < (size2 = list.size())) {
                while (true) {
                    int i6 = size + 1;
                    JSONObject jSONObjectH2 = gt.a.h(list.get(size).getData());
                    if (jSONObjectH2 != null) {
                        jSONArray.add(jSONObjectH2);
                        if (wt.h.a.c()) {
                            StringBuilder sb3 = new StringBuilder("AncSPMonitor-->: ");
                            sb3.append("valid mix floor (second Page) -------> " + list.get(size).getFloorName() + " -- " + ((Object) jSONObjectH2.getString("containerType")));
                            System.out.println((Object) sb3.toString());
                        }
                    }
                    if (i6 >= size2) {
                        break;
                    }
                    size = i6;
                }
            }
            e.a.t(linkedHashMap.size());
            if (wt.h.a.c()) {
                System.out.println((Object) ("AncSPMonitor-->: " + i.l(Integer.valueOf(jSONArray.size()), "Snapshot sort floor success, valid floor size ")));
            }
            return jSONArray;
        }

        public final JSONArray k(String str, List<? extends IAncItemModel> list) {
            g gVar;
            int size;
            int size2;
            int i = 1;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-265115737")) {
                return (JSONArray) iSurgeon.surgeon$dispatch("-265115737", new Object[]{this, str, list});
            }
            if (wt.h.a.c()) {
                System.out.println((Object) "AncSPMonitor-->: start filter valid floor ------->");
            }
            LinkedHashMap linkedHashMap = this.c;
            linkedHashMap.clear();
            Iterator it = this.b.entrySet().iterator();
            int i2 = 0;
            while (true) {
                boolean zHasNext = it.hasNext();
                gVar = this.e;
                if (!zHasNext) {
                    break;
                }
                Map.Entry entry = (Map.Entry) it.next();
                String string = ((JSONObject) entry.getValue()).getString("filePath");
                if (string != null && string.length() != 0) {
                    i2 += i;
                }
                int size3 = list.size() - 1;
                if (size3 >= 0) {
                    int i3 = 0;
                    while (true) {
                        int i4 = i3 + 1;
                        Object data = list.get(i3).getData();
                        if (i.a(gt.a.d(data), ((JSONObject) entry.getValue()).getString("id"))) {
                            if (!i.a(((JSONObject) entry.getValue()).getString("SP_REMOTE_DATA_TAG"), str) && !i.a(g.a(gVar, (JSONObject) entry.getValue()), gt.a.c(data))) {
                                break;
                            }
                            if (wt.h.a.c()) {
                                StringBuilder sb = new StringBuilder("AncSPMonitor-->: ");
                                sb.append("valid floor -------> " + (i.a(g.a(gVar, (JSONObject) entry.getValue()), gt.a.c(data)) ? "cached floor " : "new floor ") + ' ' + ((Object) ((JSONObject) entry.getValue()).getString("floorName")));
                                System.out.println((Object) sb.toString());
                            }
                            linkedHashMap.put(Integer.valueOf(i3), entry.getValue());
                            break;
                        }
                        if (i4 > size3) {
                            break;
                        }
                        i3 = i4;
                    }
                }
                i = 1;
            }
            JSONArray jSONArray = new JSONArray();
            if (i2 < gVar.f) {
                e eVar = e.a;
                eVar.m(((Object) eVar.a()) + "/sort validSize<" + gVar.f + ' ');
                return jSONArray;
            }
            for (Map.Entry entry2 : h0.d(linkedHashMap, new lz0.e(1)).entrySet()) {
                int size4 = jSONArray.size();
                Object key = entry2.getKey();
                i.e(key, "it.key");
                if (size4 < ((Number) key).intValue()) {
                    int size5 = jSONArray.size();
                    Object key2 = entry2.getKey();
                    i.e(key2, "it.key");
                    int iIntValue = ((Number) key2).intValue();
                    if (size5 < iIntValue) {
                        while (true) {
                            int i5 = size5 + 1;
                            c(size5, jSONArray, list);
                            if (i5 >= iIntValue) {
                                break;
                            }
                            size5 = i5;
                        }
                    }
                }
                Object value = entry2.getValue();
                i.e(value, "it.value");
                ((Map) value).put("back_field", null);
                jSONArray.add(entry2.getValue());
            }
            if (jSONArray.size() < list.size() && (size = jSONArray.size()) < (size2 = list.size())) {
                while (true) {
                    int i6 = size + 1;
                    c(size, jSONArray, list);
                    if (i6 >= size2) {
                        break;
                    }
                    size = i6;
                }
            }
            e.a.t(linkedHashMap.size());
            if (wt.h.a.c()) {
                System.out.println((Object) ("AncSPMonitor-->: " + i.l(Integer.valueOf(jSONArray.size()), "Snapshot sort floor success, valid floor size ")));
            }
            return jSONArray;
        }

        public final boolean l(@NotNull String str, int i, @NotNull List<? extends IAncItemModel> list) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "167889904")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("167889904", new Object[]{this, str, Integer.valueOf(i), list})).booleanValue();
            }
            return d(str, i, list) >= i;
        }

        public final JSONArray m(String str, int i, List<? extends IAncItemModel> list) {
            int i2 = 1;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "627266615")) {
                return (JSONArray) iSurgeon.surgeon$dispatch("627266615", new Object[]{this, str, Integer.valueOf(i), list});
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            int i3 = 0;
            for (Map.Entry entry : this.b.entrySet()) {
                boolean zA = i.a(((JSONObject) entry.getValue()).getString("SP_REMOTE_DATA_TAG"), str);
                g gVar = this.e;
                if (zA || g.a(gVar, (JSONObject) entry.getValue()) != null) {
                    String string = ((JSONObject) entry.getValue()).getString("filePath");
                    if (string != null && string.length() != 0) {
                        i3 += i2;
                    }
                    int size = list.size() - 1;
                    if (size >= 0) {
                        int i4 = 0;
                        while (true) {
                            int i5 = i4 + 1;
                            Object data = list.get(i4).getData();
                            if (i.a(gt.a.d(data), ((JSONObject) entry.getValue()).getString("id"))) {
                                if (!i.a(((JSONObject) entry.getValue()).getString("SP_REMOTE_DATA_TAG"), str) && !i.a(g.a(gVar, (JSONObject) entry.getValue()), gt.a.c(data))) {
                                    break;
                                }
                                linkedHashMap.put(Integer.valueOf(i4), entry.getValue());
                                break;
                            }
                            if (i5 > size) {
                                break;
                            }
                            i4 = i5;
                        }
                    }
                    i2 = 1;
                }
            }
            JSONArray jSONArray = new JSONArray();
            if (i3 >= i) {
                Iterator it = linkedHashMap.entrySet().iterator();
                while (it.hasNext()) {
                    jSONArray.add(((Map.Entry) it.next()).getValue());
                }
            }
            return jSONArray;
        }

        public final JSONArray n(String str, int i, List list, LinkedHashMap linkedHashMap) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2079774514")) {
                return (JSONArray) iSurgeon.surgeon$dispatch("-2079774514", new Object[]{this, str, Integer.valueOf(i), list, linkedHashMap});
            }
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                boolean zA = i.a(((JSONObject) entry.getValue()).getString("SP_REMOTE_DATA_TAG"), str);
                g gVar = this.e;
                if (zA || g.a(gVar, (JSONObject) entry.getValue()) != null) {
                    String string = ((JSONObject) entry.getValue()).getString("filePath");
                    if (string != null) {
                        string.length();
                    }
                    int size = list.size() - 1;
                    if (size >= 0) {
                        int i2 = 0;
                        while (true) {
                            int i3 = i2 + 1;
                            Object data = ((IAncItemModel) list.get(i2)).getData();
                            if (i.a(gt.a.d(data), ((JSONObject) entry.getValue()).getString("id"))) {
                                if (!i.a(((JSONObject) entry.getValue()).getString("SP_REMOTE_DATA_TAG"), str) && !i.a(g.a(gVar, (JSONObject) entry.getValue()), gt.a.c(data))) {
                                    break;
                                }
                                linkedHashMap2.put(Integer.valueOf(i2), entry.getValue());
                                break;
                            }
                            if (i3 > size) {
                                break;
                            }
                            i2 = i3;
                        }
                    }
                }
            }
            JSONArray jSONArray = new JSONArray();
            Iterator it = linkedHashMap2.entrySet().iterator();
            while (it.hasNext()) {
                jSONArray.add(((Map.Entry) it.next()).getValue());
            }
            return jSONArray;
        }
    }

    public g(@NotNull String str) {
        i.f(str, "pageName");
        this.a = str;
        String strL = i.l("_snapshot", str);
        this.b = strL;
        i.l("_snapshot_key", str);
        this.c = com.aidc.immortal.a.a.getFilesDir() + "/ae_snapshot/" + strL;
        this.f = 3;
        this.g = new b(this);
        this.h = new ConcurrentHashMap<>();
        this.i = new LinkedHashMap();
    }

    public static final JSONObject a(g gVar, JSONObject jSONObject) {
        gVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1945673364") ? (JSONObject) iSurgeon.surgeon$dispatch("-1945673364", new Object[]{gVar, jSONObject}) : jSONObject.getJSONObject("back_field");
    }

    public final int b(@NotNull String str, int i, @NotNull List<? extends IAncItemModel> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2045947786")) {
            return ((Integer) iSurgeon.surgeon$dispatch("2045947786", new Object[]{this, str, Integer.valueOf(i), list})).intValue();
        }
        c cVar = this.h.get(str);
        if (cVar == null) {
            return -1;
        }
        return cVar.d(str, i, list);
    }

    @NotNull
    public final JSONArray c(@NotNull String str, int i, @NotNull List<? extends IAncItemModel> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1153202604")) {
            return (JSONArray) iSurgeon.surgeon$dispatch("-1153202604", new Object[]{this, str, Integer.valueOf(i), list});
        }
        c cVar = this.h.get(str);
        return cVar == null ? new JSONArray() : cVar.e(str, i, list);
    }

    @NotNull
    public final f d() throws Throwable {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "888701875")) {
            return (f) iSurgeon.surgeon$dispatch("888701875", new Object[]{this, null});
        }
        nt.b bVar = nt.b.a;
        String str = "Snapshot load item,  type: snapshot  name: ";
        String str2 = "isAHESP";
        String str3 = "id";
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1440144091")) {
            return (f) iSurgeon2.surgeon$dispatch("-1440144091", new Object[]{this});
        }
        wt.h hVar = wt.h.a;
        boolean zC = hVar.c();
        String str4 = this.a;
        if (zC) {
            System.out.println((Object) j.e(new StringBuilder("AncSPMonitor-->: "), "Snapshot start load data: ", str4));
        }
        if (!AncSnapshotManager.a.d(str4)) {
            if (hVar.c()) {
                System.out.println((Object) android.taobao.windvane.jsbridge.api.d.c("Snapshot ", str4, " is invalid!!", new StringBuilder("AncSPMonitor-->: ")));
            }
            m(InitSecurityBridge.BLANK_STRING);
            return new f(EmptyList.INSTANCE, null);
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        try {
            Object obj = JSON.parse(e());
            try {
                JSONArray jSONArray = obj instanceof JSONArray ? (JSONArray) obj : null;
                if (jSONArray != null) {
                    for (Object obj2 : jSONArray) {
                        long j2 = jCurrentTimeMillis;
                        JSONObject jSONObject = obj2 instanceof JSONObject ? (JSONObject) obj2 : null;
                        if (jSONObject != null) {
                            Boolean bool = jSONObject.getBoolean(str2);
                            if (bool == null ? false : bool.booleanValue()) {
                                JSONObject jSONObject2 = new JSONObject();
                                jSONObject2.put("name", jSONObject.getString("floorName"));
                                jSONObject2.put("compName", jSONObject.getString("floorName"));
                                jSONObject2.put("version", jSONObject.getString("floor_version"));
                                jSONObject2.put(str3, jSONObject.getString(str3));
                                jSONObject2.put("isSnapShot", Boolean.TRUE);
                                arrayList.add(new GalaxyComponent(jSONObject, IGlobalHouyiService.Constant.TYPE_AHE, jSONObject2, null));
                                if (wt.h.a.c()) {
                                    System.out.println((Object) ("AncSPMonitor-->: " + i.l(jSONObject2.get("name"), str)));
                                }
                            } else {
                                str2 = str2;
                                str3 = str3;
                                JSONObject object = JSON.parseObject(jSONObject.getString("containerInfo"));
                                if (object == null) {
                                    object = new JSONObject();
                                }
                                JSONObject object2 = JSON.parseObject(jSONObject.getString(AHEWrapperView.DATA));
                                if (object2 == null) {
                                    object2 = new JSONObject();
                                }
                                str = str;
                                GalaxyComponent galaxyComponent = new GalaxyComponent(object2, jSONObject.getString("containerType"), object, null);
                                arrayList.add(galaxyComponent);
                                if (!i.a(jSONObject.getString("containerType"), "native")) {
                                    arrayList2.add(new GalaxyTemplate(object));
                                }
                                if (wt.h.a.c()) {
                                    StringBuilder sb = new StringBuilder();
                                    sb.append("AncSPMonitor-->");
                                    sb.append(": ");
                                    sb.append("Snapshot load item,  type: " + ((Object) jSONObject.getString("containerType")) + "  name: " + ((Object) galaxyComponent.getCompName()));
                                    System.out.println((Object) sb.toString());
                                }
                            }
                            jCurrentTimeMillis = j2;
                            str2 = str2;
                            str3 = str3;
                            str = str;
                        }
                        jCurrentTimeMillis = j2;
                        str2 = str2;
                        str3 = str3;
                        str = str;
                    }
                }
                long j3 = jCurrentTimeMillis;
                wt.h hVar2 = wt.h.a;
                if (hVar2.c()) {
                    System.out.println((Object) ("AncSPMonitor-->: " + i.l(Integer.valueOf(arrayList2.size()), "Snapshot load template size --> ")));
                }
                if (hVar2.c()) {
                    System.out.println((Object) ("AncSPMonitor-->: " + i.l(Long.valueOf(System.currentTimeMillis() - j3), "Snapshot load data finish--> cost Time: ")));
                }
                if (hVar2.c()) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("AncSPMonitor-->");
                    sb2.append(": ");
                    StringBuilder sb3 = new StringBuilder();
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        JSONObject data = ((IDMComponent) it.next()).getData();
                        sb3.append(data == null ? null : data.getString("floorName"));
                        sb3.append("\n");
                    }
                    sb2.append("Snapshot valid floor size " + arrayList.size() + "\n " + ((Object) sb3));
                    System.out.println((Object) sb2.toString());
                }
            } catch (Exception e) {
                e = e;
                if (wt.h.a.c()) {
                    i.l(e, "SnapShot load sp data error: ");
                }
                bVar.b(str4, i.l(e, "SnapShot load sp data error: "));
                e eVar = e.a;
                StringBuilder sbB = v.b(str4, " SnapShot load error：");
                sbB.append((Object) e.getMessage());
                eVar.m(sbB.toString());
            }
        } catch (Exception e2) {
            e = e2;
        }
        e eVar2 = e.a;
        eVar2.p(str4);
        eVar2.q(!arrayList.isEmpty());
        f fVar = new f(arrayList, arrayList2);
        eVar2.o(fVar);
        return fVar;
    }

    public final String e() throws Throwable {
        String str = this.a;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "153817148")) {
            return (String) iSurgeon.surgeon$dispatch("153817148", new Object[]{this});
        }
        try {
            boolean zC = wt.h.a.c();
            String str2 = this.c;
            if (zC) {
                System.out.println((Object) ("AncSPMonitor-->: " + i.l(Long.valueOf(new File(str2).length()), "SnapShot read file： fileLength: ")));
            }
            String strC = rt.a.c(str2);
            if (strC == null) {
                strC = rt.a.c(com.aidc.immortal.a.a.getCacheDir() + "/anc_snapshot/" + this.b);
            }
            if (strC == null) {
                e.a.m(i.l(": readSpData file return null", str));
            }
            return strC;
        } catch (Exception e) {
            if (wt.h.a.c()) {
                i.l(e, "SnapShot file read error: ");
            }
            e eVar = e.a;
            StringBuilder sbB = v.b(str, ": SnapShot file read error: ");
            sbB.append((Object) e.getMessage());
            eVar.m(sbB.toString());
            return InitSecurityBridge.BLANK_STRING;
        }
    }

    public final void f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1681672738")) {
            iSurgeon.surgeon$dispatch("1681672738", new Object[]{this});
            return;
        }
        this.h.clear();
        this.i.clear();
        this.g.b();
    }

    public final void g(int i, @NotNull JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1455080807")) {
            iSurgeon.surgeon$dispatch("1455080807", new Object[]{this, Integer.valueOf(i), jSONObject});
            return;
        }
        i.f(jSONObject, AHEWrapperView.DATA);
        String string = jSONObject.getString("id");
        Object obj = InitSecurityBridge.BLANK_STRING;
        if (string == null) {
            string = InitSecurityBridge.BLANK_STRING;
        }
        Object obj2 = jSONObject.get("SP_REMOTE_DATA_TAG");
        if (obj2 != null) {
            obj = obj2;
        }
        c cVar = this.h.get(obj);
        if (cVar != null) {
            cVar.h(jSONObject, string);
        }
        this.i.put(string, jSONObject);
    }

    public final boolean h(@NotNull Context context, @NotNull String str, @NotNull List<? extends IAncItemModel> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "894517610")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("894517610", new Object[]{this, context, str, list})).booleanValue();
        }
        i.f(context, "context");
        i.f(str, "tag");
        i.f(list, "remoteData");
        c cVar = this.h.get(str);
        if (cVar != null) {
            return cVar.i(context, str, list);
        }
        e eVar = e.a;
        eVar.m(i.l("/no currentRemoteTag sp data! ", eVar.a()));
        return false;
    }

    public final void i(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1021225029")) {
            iSurgeon.surgeon$dispatch("-1021225029", new Object[]{this, Integer.valueOf(i)});
        } else {
            this.f = i;
        }
    }

    public final void j(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-968368317")) {
            iSurgeon.surgeon$dispatch("-968368317", new Object[]{this, str});
            return;
        }
        i.f(str, "tag");
        ConcurrentHashMap<String, c> concurrentHashMap = this.h;
        if (concurrentHashMap.get(str) == null) {
            concurrentHashMap.put(str, new c(this, str));
        }
    }

    public final void k(ArrayList arrayList, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1867102713")) {
            iSurgeon.surgeon$dispatch("-1867102713", new Object[]{this, Boolean.valueOf(z), arrayList});
            return;
        }
        if (!z && wt.h.a.c()) {
            System.out.println((Object) ("AncSPMonitor-->: " + i.l(Integer.valueOf(this.f), "SnapShot save failed：Valid item less than ")));
        }
        AncSnapshotManager.a.f(this.a, z);
        e eVar = e.a;
        eVar.s(z);
        eVar.l(this.e);
        x4.a aVar = x4.a.a;
        String str = this.a;
        if (arrayList == null) {
            arrayList = EmptyList.INSTANCE;
        }
        aVar.c(str, arrayList);
    }

    public final boolean l(@NotNull String str, int i, @NotNull List<? extends IAncItemModel> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-500249777")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-500249777", new Object[]{this, str, Integer.valueOf(i), list})).booleanValue();
        }
        c cVar = this.h.get(str);
        if (cVar == null) {
            return false;
        }
        return cVar.l(str, i, list);
    }

    public final void m(String str) throws Throwable {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "988975725")) {
            iSurgeon.surgeon$dispatch("988975725", new Object[]{this, str});
            return;
        }
        try {
            rt.a.d(this.c, str);
        } catch (Exception e) {
            if (wt.h.a.c()) {
                i.l(e, "SnapShot file write error：");
            }
            e.a.m(this.a + ": SnapShot file write error: " + ((Object) e.getMessage()));
        }
    }
}
