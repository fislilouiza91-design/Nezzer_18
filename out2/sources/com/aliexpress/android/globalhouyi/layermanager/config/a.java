package com.aliexpress.android.globalhouyi.layermanager.config;

import android.os.AsyncTask;
import android.text.TextUtils;
import com.alibaba.fastjson.JSON;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.manifest.ManifestProperty;
import com.aliexpress.android.globalhouyi.layermanager.d;
import com.aliexpress.android.globalhouyiadapter.t;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import r30.c;
import t30.f;
import t30.k;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final /* synthetic */ int e = 0;
    public ConcurrentHashMap a;
    public t b;
    public AsyncTaskC0054a c;
    public volatile boolean d;

    /* JADX INFO: renamed from: com.aliexpress.android.globalhouyi.layermanager.config.a$a, reason: collision with other inner class name */
    public class AsyncTaskC0054a extends AsyncTask<Void, Void, b> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public AsyncTaskC0054a() {
        }

        /* JADX WARN: Code duplicated, block: B:39:0x0125  */
        /* JADX WARN: Code duplicated, block: B:40:0x0127 A[Catch: all -> 0x0114, TRY_LEAVE, TryCatch #0 {all -> 0x0114, blocks: (B:31:0x00f2, B:37:0x011b, B:40:0x0127), top: B:62:0x00f2 }] */
        @Override // android.os.AsyncTask
        public final b doInBackground(Void[] voidArr) {
            t tVar;
            int i = 2;
            char c = 0;
            Void[] voidArr2 = voidArr;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1582327078")) {
                return (b) iSurgeon.surgeon$dispatch("1582327078", new Object[]{this, voidArr2});
            }
            f.f("%s. begin update Config.", "a");
            b bVar = new b();
            bVar.a = new ConcurrentHashMap();
            bVar.b = new CopyOnWriteArrayList<>();
            a aVar = a.this;
            String strB = aVar.b.b("layer_manager_config");
            if (TextUtils.isEmpty(strB)) {
                f.f("%s. %s is empty.", "a", "layer_manager_config");
                return bVar;
            }
            f.f("%s. %s: {%s}.", "a", "layer_manager_config", strB);
            String[] strArrSplit = strB.split(",");
            int length = strArrSplit.length;
            int i2 = 0;
            while (true) {
                tVar = aVar.b;
                if (i2 < length) {
                    String str = strArrSplit[i2];
                    if (!TextUtils.isEmpty(str)) {
                        String strTrim = str.trim();
                        Object[] objArr = new Object[i];
                        objArr[c] = "a";
                        objArr[1] = strTrim;
                        f.f("%s. ==> update bizConfig: bizId:{%s}.", objArr);
                        String strB2 = tVar.b(strTrim);
                        try {
                            BizConfig bizConfig = new BizConfig();
                            Map<String, String> mapC = k.c(strB2);
                            if (mapC != null) {
                                try {
                                    for (String str2 : mapC.keySet()) {
                                        try {
                                            try {
                                                ConfigItem configItem = (ConfigItem) JSON.parseObject(mapC.get(str2), ConfigItem.class);
                                                bizConfig.mConfigs.put(str2, configItem);
                                                f.f("%s. ==> put tpye:{%s},val:{%s}.", "a", str2, configItem.toString());
                                            } catch (Throwable th) {
                                                th = th;
                                                try {
                                                    f.h(InitSecurityBridge.BLANK_STRING + "a.update key:" + strTrim + ",,error.", th);
                                                } catch (Throwable th2) {
                                                    th = th2;
                                                    f.h(android.taobao.windvane.jsbridge.a.a(new StringBuilder(InitSecurityBridge.BLANK_STRING), "a", ".update key:", strTrim, ",error."), th);
                                                    i2++;
                                                    i = 2;
                                                    c = 0;
                                                }
                                            }
                                        } catch (Throwable th3) {
                                            th = th3;
                                        }
                                    }
                                    if (bizConfig.mConfigs.isEmpty()) {
                                        bVar.a.put(strTrim, bizConfig);
                                        try {
                                            f.f("%s. --> complete bizId:{%s}. update", "a", "layer_manager_config", strTrim);
                                        } catch (Throwable th4) {
                                            th = th4;
                                            f.h(android.taobao.windvane.jsbridge.a.a(new StringBuilder(InitSecurityBridge.BLANK_STRING), "a", ".update key:", strTrim, ",error."), th);
                                        }
                                    }
                                } catch (Throwable th5) {
                                    th = th5;
                                }
                            } else if (bizConfig.mConfigs.isEmpty()) {
                                bVar.a.put(strTrim, bizConfig);
                                f.f("%s. --> complete bizId:{%s}. update", "a", "layer_manager_config", strTrim);
                            }
                        } catch (Throwable th6) {
                            th = th6;
                        }
                    }
                    i2++;
                    i = 2;
                    c = 0;
                } else {
                    try {
                        break;
                    } catch (Throwable th7) {
                        f.h("a".concat(".parse directlyBlackString.error."), th7);
                    }
                }
            }
            String strB3 = tVar.b("directlyBlackList");
            if (!TextUtils.isEmpty(strB3)) {
                for (String str3 : JSON.parseArray(strB3, String.class)) {
                    if (!TextUtils.isEmpty(str3)) {
                        bVar.b.add(str3);
                    }
                }
            }
            return bVar;
        }

        @Override // android.os.AsyncTask
        public final void onPostExecute(b bVar) {
            b bVar2 = bVar;
            a aVar = a.this;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1542621150")) {
                iSurgeon.surgeon$dispatch("1542621150", new Object[]{this, bVar2});
                return;
            }
            try {
                aVar.a = bVar2.a;
                c.L().n().s(bVar2.b);
                a.a(aVar);
            } catch (Throwable th) {
                f.h("a".concat(".onPostExecute.error."), th);
            }
        }
    }

    public final class b {
        public ConcurrentHashMap a;
        public CopyOnWriteArrayList<String> b;
    }

    public static void a(a aVar) {
        aVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "265195598")) {
            iSurgeon.surgeon$dispatch("265195598", new Object[]{aVar});
        } else {
            aVar.d = false;
            d.f().n();
        }
    }

    public final BizConfig b(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "525865177")) {
            return (BizConfig) iSurgeon.surgeon$dispatch("525865177", new Object[]{this, str});
        }
        ConcurrentHashMap concurrentHashMap = this.a;
        if (concurrentHashMap == null || concurrentHashMap.isEmpty()) {
            return null;
        }
        for (String str2 : this.a.keySet()) {
            if (str2.equals(str)) {
                return (BizConfig) this.a.get(str2);
            }
        }
        return (BizConfig) this.a.get(ManifestProperty.FetchType.DEFAULT);
    }

    public final boolean c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-239813571") ? ((Boolean) iSurgeon.surgeon$dispatch("-239813571", new Object[]{this})).booleanValue() : this.d;
    }

    public final void d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1643886978")) {
            iSurgeon.surgeon$dispatch("-1643886978", new Object[]{this});
            return;
        }
        AsyncTaskC0054a asyncTaskC0054a = this.c;
        if (asyncTaskC0054a != null && AsyncTask.Status.FINISHED != asyncTaskC0054a.getStatus()) {
            this.c.cancel(true);
        }
        this.d = true;
        AsyncTaskC0054a asyncTaskC0054a2 = new AsyncTaskC0054a();
        this.c = asyncTaskC0054a2;
        asyncTaskC0054a2.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
    }
}
