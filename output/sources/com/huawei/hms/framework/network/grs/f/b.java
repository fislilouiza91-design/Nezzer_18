package com.huawei.hms.framework.network.grs.f;

import android.content.Context;
import android.text.TextUtils;
import com.huawei.hms.framework.common.AssetsUtil;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.network.grs.GrsApp;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Map<String, b> f47083b = new ConcurrentHashMap(16);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Object f47084c = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private a f47085a;

    public b(Context context, GrsBaseInfo grsBaseInfo, boolean z12) {
        a(context, z12);
        f47083b.put(context.getPackageName() + grsBaseInfo.uniqueCode(), this);
    }

    public static b a(String str, GrsBaseInfo grsBaseInfo) {
        Map<String, b> map = f47083b;
        StringBuilder sbA = m0.b.a(str);
        sbA.append(grsBaseInfo.uniqueCode());
        return map.get(sbA.toString());
    }

    public Set<String> b() {
        return this.f47085a.c();
    }

    public com.huawei.hms.framework.network.grs.local.model.a a() {
        return this.f47085a.b();
    }

    public String a(Context context, com.huawei.hms.framework.network.grs.e.a aVar, GrsBaseInfo grsBaseInfo, String str, String str2, boolean z12) {
        String strA;
        synchronized (f47084c) {
            strA = this.f47085a.a(context, aVar, grsBaseInfo, str, str2, z12);
            if (TextUtils.isEmpty(strA) && this.f47085a.d()) {
                a(context, true);
                a(grsBaseInfo);
                f47083b.put(context.getPackageName() + grsBaseInfo.uniqueCode(), this);
                strA = this.f47085a.a(context, aVar, grsBaseInfo, str, str2, z12);
            }
        }
        return strA;
    }

    public Map<String, String> a(Context context, com.huawei.hms.framework.network.grs.e.a aVar, GrsBaseInfo grsBaseInfo, String str, boolean z12) {
        Map<String, String> mapA;
        synchronized (f47084c) {
            try {
                mapA = this.f47085a.a(context, aVar, grsBaseInfo, str, z12);
                if (mapA == null || mapA.isEmpty()) {
                    if (this.f47085a.d()) {
                        a(context, true);
                        a(grsBaseInfo);
                        f47083b.put(context.getPackageName() + grsBaseInfo.uniqueCode(), this);
                        mapA = this.f47085a.a(context, aVar, grsBaseInfo, str, z12);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return mapA;
    }

    public static void a(Context context, GrsBaseInfo grsBaseInfo) {
        b bVarA = a(context.getPackageName(), grsBaseInfo);
        if (bVarA != null) {
            Logger.i("LocalManagerProxy", "appGrs is not null and clear services.");
            synchronized (f47084c) {
                bVarA.f47085a.a();
            }
        }
    }

    public void a(Context context, boolean z12) {
        String[] list = AssetsUtil.list(context, GrsApp.getInstance().getBrand(""));
        List<String> arrayList = list == null ? new ArrayList<>() : Arrays.asList(list);
        String appConfigName = GrsApp.getInstance().getAppConfigName();
        Logger.i("LocalManagerProxy", "appConfigName is: " + appConfigName);
        this.f47085a = new d(false, z12);
        if (arrayList.contains("grs_app_global_route_config.json") || !TextUtils.isEmpty(appConfigName)) {
            this.f47085a = new d(context, appConfigName, z12);
        }
        if (!this.f47085a.e() && arrayList.contains("grs_sdk_global_route_config.json")) {
            this.f47085a = new c(context, z12);
        }
        this.f47085a.a(context, arrayList);
    }

    public void a(GrsBaseInfo grsBaseInfo) {
        this.f47085a.a(grsBaseInfo);
    }
}
