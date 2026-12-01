package dr1;

import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.alibaba.emas.publish.EmasPublishService;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.aliexpress.app.AEApp;
import com.etao.feimagesearch.model.ModelConstant;
import com.t.u.datasource.local.UpdateInfo;
import com.t.u.datasource.mtop.URequest;
import com.t.u.types.PatchType;
import com.taobao.android.abilitykit.ability.storage.LocalStorageAbility;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import mtopsdk.mtop.domain.MethodEnum;
import mtopsdk.mtop.domain.MtopResponse;
import mtopsdk.mtop.intf.Mtop;
import mtopsdk.mtop.intf.MtopBuilder;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class i implements fr1.a {
    public static AEApp g = null;
    public static ar1.d h = null;
    public static boolean i = false;
    public static final HashMap j = new HashMap();
    public static final i k = new i();
    public p a;
    public final a d;
    public final HashMap b = new HashMap();
    public final HashMap c = new HashMap();
    public final ir1.a e = ir1.b.d(i.class);
    public volatile boolean f = false;

    public class a extends Handler {
        public a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            super.handleMessage(message);
            int i = message.what;
            i iVar = i.this;
            switch (i) {
                case 0:
                    UpdateInfo updateInfo = (UpdateInfo) message.obj;
                    String str = h.a;
                    i.b(iVar, updateInfo, true, "accs");
                    try {
                        g.b().c();
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                        return;
                    }
                    break;
                case 1:
                    UpdateInfo updateInfo2 = (UpdateInfo) message.obj;
                    boolean z = message.getData().getBoolean("background");
                    String str2 = h.a;
                    i.b(iVar, updateInfo2, z, "mtop");
                    try {
                        g.b().c();
                    } catch (InterruptedException e2) {
                        e2.printStackTrace();
                        return;
                    }
                    break;
                case 2:
                    Object obj = message.obj;
                    if (obj != null) {
                        String str3 = h.a;
                        i.b(iVar, (UpdateInfo) obj, false, "scan");
                    }
                    try {
                        g.b().c();
                    } catch (InterruptedException e3) {
                        e3.printStackTrace();
                        return;
                    }
                    break;
                case 3:
                    Object obj2 = message.obj;
                    if (obj2 != null) {
                        boolean z2 = message.getData().getBoolean("background");
                        String str4 = h.a;
                        i.b(iVar, (UpdateInfo) obj2, z2, "slide");
                    }
                    try {
                        g.b().c();
                    } catch (InterruptedException e4) {
                        e4.printStackTrace();
                        return;
                    }
                    break;
                case 4:
                    Object obj3 = message.obj;
                    if (obj3 != null) {
                        String str5 = h.a;
                        i.b(iVar, (UpdateInfo) obj3, true, "SafeMode");
                    }
                    try {
                        g.b().c();
                    } catch (InterruptedException e5) {
                        e5.printStackTrace();
                        return;
                    }
                    break;
                case 5:
                    i.b(iVar, (UpdateInfo) message.obj, message.getData().getBoolean("background"), "NOTICE");
                    try {
                        g.b().c();
                    } catch (InterruptedException e6) {
                        e6.printStackTrace();
                        return;
                    }
                    break;
                case 6:
                    UpdateInfo updateInfo3 = (UpdateInfo) message.obj;
                    boolean z3 = message.getData().getBoolean("background");
                    String str6 = h.a;
                    i.b(iVar, updateInfo3, z3, "EmasPublish");
                    try {
                        g.b().c();
                    } catch (InterruptedException e7) {
                        e7.printStackTrace();
                        return;
                    }
                    break;
            }
        }
    }

    public class b {
        public b(boolean z) {
        }
    }

    public class c {
    }

    public i() {
        HandlerThread handlerThread = new HandlerThread(i.class.getName());
        handlerThread.start();
        this.d = new a(handlerThread.getLooper());
    }

    public static void b(i iVar, UpdateInfo updateInfo, boolean z, String str) {
        ArrayList arrayList = new ArrayList();
        if (updateInfo.updateList.containsKey("dynamicupdate")) {
            arrayList.add("dynamicupdate");
            g.b().a(iVar.c(PatchType.DYNAMICUPDATE, updateInfo.updateList.get("dynamicupdate"), str, z));
        }
        Map<String, UpdateInfo.UpdateData> map = updateInfo.updateList;
        String str2 = h.b;
        if (map.containsKey(str2)) {
            arrayList.add(str2);
            g.b().a(iVar.c(PatchType.CPPINLINEPATCH, updateInfo.updateList.get(str2), str, z));
        }
        Map<String, UpdateInfo.UpdateData> map2 = updateInfo.updateList;
        String str3 = h.a;
        if (map2.containsKey(str3)) {
            arrayList.add(str3);
            g.b().a(iVar.c(PatchType.INSTANTPATCH, updateInfo.updateList.get(str3), str, z));
        }
        if (updateInfo.updateList.containsKey("main")) {
            arrayList.add("main");
            g.b().a(iVar.c(PatchType.MAIN, updateInfo.updateList.get("main"), str, z));
        }
        if (updateInfo.updateList.containsKey(ModelConstant.KEY_PRELOAD_KEY)) {
            arrayList.add(ModelConstant.KEY_PRELOAD_KEY);
            g.b().a(iVar.c(PatchType.PRELOAD, updateInfo.updateList.get(ModelConstant.KEY_PRELOAD_KEY), str, z));
        }
        if (arrayList.contains("main") || z || str.equals("scan")) {
            return;
        }
        HashMap map3 = j;
        if (map3.containsKey("main")) {
            ((o) map3.get("main")).b(null, "");
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x004e  */
    public static UpdateInfo d(String str, String str2, String str3) {
        UpdateInfo updateInfo;
        Map<String, UpdateInfo.UpdateData> map;
        Map<String, UpdateInfo.UpdateData> map2;
        UpdateInfo updateInfo2;
        Map<String, UpdateInfo.UpdateData> map3;
        JSONObject object = JSON.parseObject(str3);
        if (!TextUtils.isEmpty(str2)) {
            String str4 = h.a;
            if (str2.equals("cache")) {
                return (UpdateInfo) JSON.parseObject(str3, UpdateInfo.class);
            }
        }
        String str5 = h.a;
        if (str.equals("accs") || str.equals("SafeMode") || str.equals("scan")) {
            updateInfo = null;
            if (object != null && object.containsKey("data")) {
                JSONObject jSONObject = object.getJSONObject("data");
                boolean zBooleanValue = jSONObject.containsKey("hasUpdate") ? jSONObject.getBoolean("hasUpdate").booleanValue() : false;
                UpdateInfo updateInfoA = or1.c.a(jSONObject, str);
                if (zBooleanValue && updateInfoA != null && (map = updateInfoA.updateList) != null && map.size() != 0) {
                    return updateInfoA;
                }
            }
        } else if (str.equalsIgnoreCase("EmasPublish")) {
            if (object == null) {
                updateInfo = null;
                updateInfo2 = null;
            } else {
                updateInfo2 = new UpdateInfo();
                updateInfo2.appVersion = or1.c.b();
                String string = object.containsKey("biz") ? object.getString("biz") : null;
                if (string == null) {
                    updateInfo = null;
                    updateInfo2 = null;
                } else {
                    long longValue = object.containsKey("productId") ? object.getLongValue("productId") : 0L;
                    long longValue2 = object.containsKey("applicationId") ? object.getLongValue("applicationId") : 0L;
                    long longValue3 = object.containsKey("batchId") ? object.getLongValue("batchId") : 0L;
                    Iterator it = object.keySet().iterator();
                    while (it.hasNext()) {
                        try {
                            Object obj = object.get((String) it.next());
                            if (obj != null) {
                                try {
                                    if (obj instanceof JSONObject) {
                                        JSONObject jSONObject2 = (JSONObject) obj;
                                        jSONObject2.put("productId", Long.valueOf(longValue));
                                        jSONObject2.put("applicationId", Long.valueOf(longValue2));
                                        jSONObject2.put("batchId", Long.valueOf(longValue3));
                                        UpdateInfo.UpdateData updateData = new UpdateInfo.UpdateData();
                                        updateData.name = string;
                                        updateData.value = jSONObject2;
                                        updateData.valid = true;
                                        updateData.from = str;
                                        updateInfo2.updateList.put(string, updateData);
                                    }
                                } catch (Exception e) {
                                    e = e;
                                    e.printStackTrace();
                                }
                            }
                        } catch (Exception e2) {
                            e = e2;
                        }
                    }
                    updateInfo = null;
                }
            }
            if (updateInfo2 != null && (map3 = updateInfo2.updateList) != null && map3.size() != 0) {
                return updateInfo2;
            }
        } else {
            updateInfo = null;
            if (object != null && object.containsKey("hasUpdate") && object.getBoolean("hasUpdate").booleanValue()) {
                UpdateInfo updateInfoA2 = or1.c.a(object, str);
                if (updateInfoA2 == null || (map2 = updateInfoA2.updateList) == null || map2.size() == 0) {
                    return null;
                }
                return updateInfoA2;
            }
        }
        return updateInfo;
    }

    @Override // fr1.a
    public final synchronized void a(String str, String str2, boolean z, String str3, String... strArr) {
        p pVar;
        p pVar2 = this.a;
        if (pVar2 == null) {
            this.e.b("no inited");
            return;
        }
        try {
            try {
                if (pVar2.a) {
                    this.e.c("is updating ... discard data from:" + str);
                    this.a.a = false;
                    return;
                }
                this.e.c(" >>>>>> on " + str + " update info <<<<<<   " + str3);
                if (!TextUtils.isEmpty(str3) && i) {
                    UpdateInfo updateInfoD = d(str, str2, str3);
                    if (updateInfoD == null) {
                        this.e.b("updateInfo invalid!");
                        if (!z) {
                            HashMap map = j;
                            if (map.containsKey("main")) {
                                ((o) map.get("main")).b(null, "");
                            }
                        }
                        this.a.a = false;
                        return;
                    }
                    this.a.a = true;
                    String str4 = h.a;
                    if (str.equals("slide")) {
                        hr1.a.b(g).b = updateInfoD;
                        updateInfoD.lastUpdateTime = System.currentTimeMillis();
                    } else if ((str.equals("accs") || str.equals("mtop")) && TextUtils.isEmpty(str2)) {
                        hr1.a.b(g).c(updateInfoD);
                    } else if (str.equals("EmasPublish") && TextUtils.isEmpty(str2)) {
                        hr1.a.b(g).c(updateInfoD);
                    }
                    if (e()) {
                        this.e.b("handling msg......");
                        if (!str.equals("scan")) {
                            this.a.a = false;
                            return;
                        }
                        new Handler(Looper.getMainLooper()).post(new n());
                    }
                    Message messageObtainMessage = this.d.obtainMessage();
                    if (str.equals("scan")) {
                        messageObtainMessage.what = 2;
                    } else if (str.equals("accs")) {
                        messageObtainMessage.what = 0;
                        h.a("update_center_accs", "dispatch_message", "");
                        if (strArr.length >= 1) {
                            h.a("update_center_accs", "dispatch_message", strArr[0]);
                        }
                    } else if (str.equals("slide")) {
                        messageObtainMessage.what = 3;
                    } else if (str.equals("SafeMode")) {
                        messageObtainMessage.what = 4;
                    } else if (str.equals("mtop")) {
                        h.a("update_center_mtop", "mtop_dispatch_message", "");
                        messageObtainMessage.what = 1;
                    } else if (str.equals("NOTICE")) {
                        messageObtainMessage.what = 5;
                    } else if (str.equals("EmasPublish")) {
                        messageObtainMessage.what = 6;
                    }
                    messageObtainMessage.obj = updateInfoD;
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("background", z);
                    messageObtainMessage.setData(bundle);
                    messageObtainMessage.sendToTarget();
                    pVar = this.a;
                    pVar.a = false;
                    return;
                }
                this.a.a = false;
            } catch (Exception e) {
                e.printStackTrace();
                pVar = this.a;
            }
        } catch (Throwable th) {
            this.a.a = false;
            throw th;
        }
    }

    public final d c(PatchType patchType, UpdateInfo.UpdateData updateData, String str, boolean z) {
        o oVar = (o) j.get(patchType.getKey());
        return new d(patchType, new j(this, oVar, oVar, patchType, z, updateData), str, z);
    }

    public final boolean e() {
        a aVar = this.d;
        return aVar.hasMessages(0) || aVar.hasMessages(1) || aVar.hasMessages(2) || aVar.hasMessages(3);
    }

    public final synchronized void f(AEApp aEApp, String str, String str2, ar1.d dVar) {
        try {
            if (i) {
                return;
            }
            i = true;
            g = aEApp;
            h = dVar;
            this.a = new p();
            if (dVar.d() && h.e()) {
                this.e.b("usdk use emas publish init");
                gr1.a aVar = new gr1.a();
                aVar.a = ir1.b.d(gr1.a.class);
                aVar.b = new ArrayList();
                aVar.a(this);
                HashMap map = this.c;
                String str3 = h.a;
                map.put("EmasPublish", aVar);
                EmasPublishService.getInstance().init(aEApp, Boolean.FALSE, str, str2);
                String strB = or1.c.b();
                ar1.d dVar2 = h;
                gr1.a.C0076a c0076a = new gr1.a.C0076a();
                dVar2.getClass();
                ar1.d.f(strB, c0076a);
            }
            jr1.a aVar2 = new jr1.a();
            aVar2.b = new ArrayList();
            aVar2.d = ir1.b.d(jr1.a.class);
            String str4 = h.a;
            jr1.b bVar = new jr1.b();
            bVar.a = aEApp;
            bVar.b = str2;
            bVar.c = str;
            aVar2.a = bVar;
            aVar2.a(this);
            this.c.put("mtop", aVar2);
            if (dVar.c()) {
                er1.a aVar3 = new er1.a(h);
                aVar3.a(this);
                this.c.put("accs", aVar3);
                h.g(aEApp, aVar3);
            }
            this.e.c(" inited ");
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v21 */
    /* JADX WARN: Type inference failed for: r0v22, types: [int] */
    /* JADX WARN: Type inference failed for: r0v64 */
    public final void g(boolean z) {
        String str;
        String str2;
        ?? r0;
        b bVar;
        i iVar = k;
        HashMap map = this.c;
        String str3 = h.a;
        if (map.get("mtop") != null) {
            jr1.a aVar = (jr1.a) map.get("mtop");
            aVar.getClass();
            aVar.c = new b(z);
            boolean z2 = !z;
            ar1.d dVar = h;
            ir1.a aVar2 = aVar.d;
            if (dVar != null && dVar.d() && h.e() && z) {
                aVar2.b("usdk use emas publish update");
                try {
                    aVar.b(z2);
                    return;
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            aVar2.b("usdk use old mtop update");
            jr1.b bVar2 = aVar.a;
            bVar2.getClass();
            URequest uRequest = new URequest(false);
            if (!TextUtils.isEmpty("mtop")) {
                String str4 = h.a;
            }
            uRequest.brand = Build.MANUFACTURER;
            uRequest.model = Build.MODEL;
            uRequest.identifier = bVar2.c;
            uRequest.appVersion = or1.c.b();
            uRequest.apiLevel = Build.VERSION.SDK_INT;
            AEApp aEApp = g;
            long j2 = 0;
            uRequest.patchVersion = aEApp == null ? 0L : aEApp.getSharedPreferences(af1.a.a, 0).getInt("a_a_version", 0);
            uRequest.cpuArch = or1.a.a();
            uRequest.dexpatchVersion = 0L;
            JSONObject jSONObject = null;
            try {
                Method method = Class.forName("android.os.SystemProperties").getMethod(LocalStorageAbility.API_GET, String.class);
                str = (String) method.invoke(null, "ro.yunos.version");
                try {
                    str2 = (String) method.invoke(null, "java.vm.name");
                } catch (Exception unused) {
                    str2 = null;
                }
            } catch (Exception unused2) {
                str = null;
            }
            uRequest.isYunos = (str2 != null && str2.toLowerCase().contains("lemur")) || (str != null && str.trim().length() > 0);
            ArrayList arrayList = new ArrayList();
            arrayList.add("main");
            arrayList.add("dynamicupdate");
            arrayList.add(h.a);
            arrayList.add(h.b);
            arrayList.add(ModelConstant.KEY_PRELOAD_KEY);
            uRequest.updateTypes = arrayList;
            try {
                iVar.getClass();
                r0 = g.getSharedPreferences("DiagnoseSP", 0).getBoolean("is_inner_user", false);
            } catch (Exception e2) {
                e2.printStackTrace();
                r0 = 0;
            }
            uRequest.innerUser = r0;
            try {
                iVar.getClass();
                j2 = g.getSharedPreferences("last_pop_time_config", 0).getLong("last_pop_time", 0L);
            } catch (Exception e3) {
                e3.printStackTrace();
            }
            uRequest.lastPopTime = j2;
            ar1.d dVar2 = h;
            if (dVar2.c == null) {
                try {
                    Class.forName(Mtop.class.getName());
                    dVar2.c = Boolean.TRUE;
                } catch (Throwable unused3) {
                    dVar2.c = Boolean.FALSE;
                }
            }
            if (dVar2.c.booleanValue()) {
                String str5 = bVar2.b;
                if (TextUtils.isEmpty(str5)) {
                    str5 = "600000";
                }
                MtopBuilder mtopBuilderBuild = Mtop.instance("INNER", bVar2.a).build(uRequest, str5);
                String[] strArr = URequest.CUSTOM_DOMAIN;
                mtopBuilderBuild.setCustomDomain(strArr[0], strArr[1], strArr[2]);
                mtopBuilderBuild.reqMethod(MethodEnum.GET);
                MtopResponse mtopResponseSyncRequest = mtopBuilderBuild.syncRequest();
                if (mtopResponseSyncRequest.isApiSuccess()) {
                    try {
                        String str6 = new String(mtopResponseSyncRequest.getBytedata());
                        if (!TextUtils.isEmpty(str6)) {
                            JSONObject object = JSON.parseObject(str6);
                            if (object.containsKey("data")) {
                                jSONObject = object.getJSONObject("data");
                            }
                        }
                    } catch (Exception unused4) {
                    }
                } else if (TextUtils.isEmpty(mtopResponseSyncRequest.getRetCode()) || TextUtils.isEmpty(mtopResponseSyncRequest.getRetMsg()) || !mtopResponseSyncRequest.getRetCode().equals("USE_ALTER_SYSTEM_DATA") || !mtopResponseSyncRequest.getRetMsg().equals("走变更sdk")) {
                    mtopResponseSyncRequest.getRetMsg();
                } else {
                    jSONObject = new JSONObject();
                    jSONObject.put("degrade", Boolean.TRUE);
                }
            }
            if (jSONObject == null || !jSONObject.containsKey("hasUpdate") || !jSONObject.getBooleanValue("hasUpdate")) {
                if ((jSONObject == null || !jSONObject.containsKey("degrade")) && (bVar = aVar.c) != null) {
                    i.this.e.b("invoke mtop no update!");
                    return;
                }
                return;
            }
            aVar2.b("dispatch mtop response:" + jSONObject.toJSONString());
            if (aVar.c != null) {
                jSONObject.toJSONString();
            }
            String str7 = h.a;
            String jSONString = jSONObject.toJSONString();
            String[] strArr2 = new String[0];
            Iterator it = new ArrayList(aVar.b).iterator();
            while (it.hasNext()) {
                ((fr1.a) it.next()).a("mtop", null, z2, jSONString, strArr2);
            }
        }
    }

    public final void h(String str, o oVar) {
        j.put(str, oVar);
        if (((dr1.b) this.b.remove(str)) != null) {
            if (oVar instanceof dr1.a) {
                ((dr1.a) oVar).a();
            } else {
                this.e.b(android.taobao.windvane.jsbridge.api.d.b(str, " update Type not support intercept"));
            }
        }
    }

    public final void i(boolean z) {
        if (i && !this.f) {
            this.f = true;
            k kVar = new k(this, z);
            h.getClass();
            new ar1.c(kVar).execute(new Void[0]);
        }
    }
}
