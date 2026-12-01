package p30;

import android.annotation.SuppressLint;
import android.os.AsyncTask;
import android.text.TextUtils;
import android.util.Pair;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.globalhouyi.PopLayer;
import com.aliexpress.android.globalhouyi.info.misc.PopMiscInfoFileHelper;
import com.aliexpress.android.globalhouyi.trigger.BaseConfigItem;
import com.aliexpress.android.globalhouyi.trigger.config.model.ConfigActionData;
import com.aliexpress.android.globalhouyi.trigger.config.model.ConfigDeleteActionData;
import com.aliexpress.android.globalhouyi.trigger.config.model.ConfigInsertActionData;
import com.aliexpress.android.globalhouyi.utils.Monitor;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import q30.e;
import t30.f;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Monitor.TargetClass
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final com.aliexpress.android.globalhouyi.trigger.a b;

    @Monitor.TargetField
    public final e a = q30.a.s();
    public final String c = "page";
    public final int d = 2;

    /* JADX INFO: renamed from: p30.a$a, reason: collision with other inner class name */
    @SuppressLint({"StaticFieldLeak"})
    public class AsyncTaskC0179a extends AsyncTask<String, Void, List<BaseConfigItem>> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public AsyncTaskC0179a() {
        }

        @Override // android.os.AsyncTask
        public final List<BaseConfigItem> doInBackground(String[] strArr) {
            String[] strArr2;
            String[] strArr3 = strArr;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "877037857")) {
                return (List) iSurgeon.surgeon$dispatch("877037857", new Object[]{this, strArr3});
            }
            try {
                ArrayList arrayList = new ArrayList();
                if (strArr3 != null) {
                    boolean zIsIncrementEnable = com.aliexpress.android.globalhouyi.info.increment.b.c().isIncrementEnable();
                    a aVar = a.this;
                    if (!zIsIncrementEnable) {
                        aVar.d();
                        return arrayList;
                    }
                    long jF = PopLayer.m().f();
                    long incrementMaxEffectTime = com.aliexpress.android.globalhouyi.info.increment.b.c().getIncrementMaxEffectTime();
                    int length = strArr3.length;
                    int i = 0;
                    while (i < length) {
                        String str = strArr3[i];
                        try {
                            Pair<String, String> pairB = c.b(str);
                            String str2 = pairB != null ? (String) pairB.second : str;
                            BaseConfigItem baseConfigItemB = aVar.b.b(str2);
                            if (baseConfigItemB != null) {
                                strArr2 = strArr3;
                                try {
                                    if ((jF - baseConfigItemB.sequence) / 1000 < incrementMaxEffectTime) {
                                        baseConfigItemB.json = str2;
                                        baseConfigItemB.sourceType = 1;
                                        if (pairB != null && !TextUtils.isEmpty((CharSequence) pairB.first)) {
                                            baseConfigItemB.abGroupID = (String) pairB.first;
                                        }
                                        arrayList.add(baseConfigItemB);
                                    }
                                } catch (Throwable th) {
                                    th = th;
                                    f.h("InitConfigsTask.parse.error.config::{" + str + "}.}", th);
                                }
                            } else {
                                strArr2 = strArr3;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            strArr2 = strArr3;
                        }
                        i++;
                        strArr3 = strArr2;
                    }
                    a.a(aVar, arrayList);
                    return arrayList;
                }
            } catch (Throwable th3) {
                f.h("InitConfigsTask.doInBackground.error.", th3);
            }
            return null;
        }

        @Override // android.os.AsyncTask
        public final void onPostExecute(List<BaseConfigItem> list) {
            List<BaseConfigItem> list2 = list;
            a aVar = a.this;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-919121586")) {
                iSurgeon.surgeon$dispatch("-919121586", new Object[]{this, list2});
                return;
            }
            try {
                super.onPostExecute(list2);
                com.aliexpress.android.globalhouyi.trigger.a aVar2 = aVar.b;
                e eVar = aVar.a;
                aVar2.a(1, "INCREMENTAL_INIT", InitSecurityBridge.BLANK_STRING, eVar.e());
                eVar.o(false);
                eVar.k();
                a.c(aVar);
            } catch (Throwable th) {
                f.h("InitConfigsTask.onPostExecute.error.", th);
            }
        }
    }

    @SuppressLint({"StaticFieldLeak"})
    public class b extends AsyncTask<JSONObject, Void, Void> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public b() {
        }

        @Override // android.os.AsyncTask
        public final Void doInBackground(JSONObject[] jSONObjectArr) {
            BaseConfigItem baseConfigItemB;
            JSONObject[] jSONObjectArr2 = jSONObjectArr;
            a aVar = a.this;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-259705435")) {
                return (Void) iSurgeon.surgeon$dispatch("-259705435", new Object[]{this, jSONObjectArr2});
            }
            try {
                JSONObject jSONObject = jSONObjectArr2[0];
                ArrayList arrayList = new ArrayList();
                if (jSONObject != null && jSONObject.getString("namespace") != null && jSONObject.getString("action") != null) {
                    if (jSONObject.getString("namespace").equals(aVar.c)) {
                        if (jSONObject.getString("action").equals(ConfigActionData.ACTION_INSERT)) {
                            ConfigInsertActionData configInsertActionData = (ConfigInsertActionData) jSONObject.toJavaObject(ConfigInsertActionData.class);
                            if (configInsertActionData != null) {
                                long jF = PopLayer.m().f();
                                long incrementMaxEffectTime = com.aliexpress.android.globalhouyi.info.increment.b.c().getIncrementMaxEffectTime();
                                for (String str : configInsertActionData.getConfigs()) {
                                    try {
                                        Pair<String, String> pairB = c.b(str);
                                        String str2 = pairB != null ? (String) pairB.second : str;
                                        if ((jF - configInsertActionData.getSequence()) / 1000 < incrementMaxEffectTime && (baseConfigItemB = aVar.b.b(str2)) != null) {
                                            baseConfigItemB.sequence = configInsertActionData.getSequence();
                                            baseConfigItemB.sourceType = 1;
                                            if (pairB != null && !TextUtils.isEmpty((CharSequence) pairB.first)) {
                                                baseConfigItemB.abGroupID = (String) pairB.first;
                                            }
                                            baseConfigItemB.json = JSON.toJSONString(baseConfigItemB);
                                            arrayList.add(baseConfigItemB);
                                        }
                                    } catch (Throwable th) {
                                        f.h("UpdateIncrementalConfigDataTask.parse.error.config::{" + str + "}.}", th);
                                    }
                                }
                                a.a(aVar, arrayList);
                            }
                        } else if (jSONObject.getString("action").equals(ConfigActionData.ACTION_DELETE)) {
                            a.b(aVar, (ConfigDeleteActionData) jSONObject.toJavaObject(ConfigDeleteActionData.class));
                            return null;
                        }
                    }
                    return null;
                }
                f.b("configActionData == null || configActionData.getString(\"namespace\") == null || configActionData.getString(\"action\") == null");
                return null;
            } catch (Throwable th2) {
                f.h("UpdateIncrementalConfigDataTask.doInBackground.error.", th2);
            }
        }

        @Override // android.os.AsyncTask
        public final void onPostExecute(Void r7) {
            Void r8 = r7;
            a aVar = a.this;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1070331520")) {
                iSurgeon.surgeon$dispatch("-1070331520", new Object[]{this, r8});
                return;
            }
            try {
                super.onPostExecute(r8);
                com.aliexpress.android.globalhouyi.trigger.a aVar2 = aVar.b;
                e eVar = aVar.a;
                aVar2.a(1, "INCREMENTAL_UPDATE", InitSecurityBridge.BLANK_STRING, eVar.e());
                eVar.l(false);
            } catch (Throwable th) {
                f.h("UpdateIncrementalConfigDataTask.onPostExecute.error.", th);
            }
        }
    }

    public a(com.aliexpress.android.globalhouyi.trigger.a aVar) {
        this.b = aVar;
    }

    public static void a(a aVar, ArrayList arrayList) {
        boolean z = false;
        synchronized (aVar) {
            try {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "956355084")) {
                    iSurgeon.surgeon$dispatch("956355084", new Object[]{aVar, arrayList});
                    return;
                }
                try {
                    List<String> listE = aVar.a.e();
                    List<BaseConfigItem> listC = aVar.a.c();
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        BaseConfigItem baseConfigItem = (BaseConfigItem) it.next();
                        if (baseConfigItem != null) {
                            if (listE.contains(baseConfigItem.indexID)) {
                                Iterator<BaseConfigItem> it2 = listC.iterator();
                                while (true) {
                                    if (it2.hasNext()) {
                                        BaseConfigItem next = it2.next();
                                        if (next.indexID.equals(baseConfigItem.indexID)) {
                                            if (next.sequence >= baseConfigItem.sequence) {
                                                break;
                                            }
                                            aVar.a.p(next);
                                            aVar.a.n(baseConfigItem.indexID);
                                        }
                                    }
                                }
                            }
                            aVar.a.r(baseConfigItem.indexID);
                            aVar.a.i(baseConfigItem);
                            z = true;
                            break;
                        }
                    }
                    if (z) {
                        aVar.a.b(true);
                        List<BaseConfigItem> listC2 = aVar.a.c();
                        PopMiscInfoFileHelper.m().c(aVar.d, listC2, true);
                        com.aliexpress.android.globalhouyi.info.frequency.c.r().putFrequencyInfos(listC2, true);
                        com.aliexpress.android.globalhouyi.info.increment.b.c().putIncrementalConfigs(listC2);
                    }
                } catch (Throwable th) {
                    f.h("ConfigIncrementalManager.addCacheConfigSync.error.", th);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static void b(a aVar, ConfigDeleteActionData configDeleteActionData) {
        synchronized (aVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "431190022")) {
                iSurgeon.surgeon$dispatch("431190022", new Object[]{aVar, configDeleteActionData});
                return;
            }
            if (configDeleteActionData == null) {
                return;
            }
            try {
                if (configDeleteActionData.isDeleteAll()) {
                    aVar.a.g();
                    aVar.a.m();
                } else {
                    if (configDeleteActionData.getBizTypes() != null && !configDeleteActionData.getBizTypes().isEmpty()) {
                        for (BaseConfigItem baseConfigItem : aVar.a.c()) {
                            if (baseConfigItem != null) {
                                Iterator<String> it = configDeleteActionData.getBizTypes().iterator();
                                while (it.hasNext()) {
                                    if (baseConfigItem.bizType.equals(it.next())) {
                                        aVar.a.p(baseConfigItem);
                                    }
                                }
                            }
                        }
                    }
                    if (configDeleteActionData.getIndexIDs() != null && !configDeleteActionData.getIndexIDs().isEmpty()) {
                        if ((PopLayer.m().f() - configDeleteActionData.getSequence()) / 1000 < com.aliexpress.android.globalhouyi.info.increment.b.c().getIncrementMaxEffectTime()) {
                            for (BaseConfigItem baseConfigItem2 : aVar.a.c()) {
                                if (baseConfigItem2 != null) {
                                    Iterator<String> it2 = configDeleteActionData.getIndexIDs().iterator();
                                    while (it2.hasNext()) {
                                        if (baseConfigItem2.indexID.equals(it2.next()) && baseConfigItem2.sequence < configDeleteActionData.getSequence()) {
                                            aVar.a.p(baseConfigItem2);
                                        }
                                    }
                                }
                            }
                        }
                    }
                    if (configDeleteActionData.getUuids() != null && !configDeleteActionData.getUuids().isEmpty()) {
                        for (BaseConfigItem baseConfigItem3 : aVar.a.c()) {
                            if (baseConfigItem3 != null) {
                                Iterator<String> it3 = configDeleteActionData.getUuids().iterator();
                                while (it3.hasNext()) {
                                    if (baseConfigItem3.uuid.equals(it3.next())) {
                                        aVar.a.p(baseConfigItem3);
                                    }
                                }
                            }
                        }
                    }
                    aVar.a.g();
                    Iterator<BaseConfigItem> it4 = aVar.a.c().iterator();
                    while (it4.hasNext()) {
                        aVar.a.r(it4.next().indexID);
                    }
                }
                aVar.a.b(true);
                List<BaseConfigItem> listC = aVar.a.c();
                PopMiscInfoFileHelper.m().c(aVar.d, listC, true);
                com.aliexpress.android.globalhouyi.info.frequency.c.r().putFrequencyInfos(listC, true);
                com.aliexpress.android.globalhouyi.info.increment.b.c().putIncrementalConfigs(listC);
            } catch (Throwable th) {
                f.h("ConfigIncrementalManager.deleteCacheConfigSync.error.", th);
            }
        }
    }

    public static void c(a aVar) {
        List<JSONObject> listF;
        e eVar = aVar.a;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-988115163")) {
            iSurgeon.surgeon$dispatch("-988115163", new Object[]{aVar});
            return;
        }
        try {
            if (eVar.q() && (listF = eVar.f()) != null && !listF.isEmpty()) {
                for (JSONObject jSONObject : listF) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "634959576")) {
                        iSurgeon2.surgeon$dispatch("634959576", new Object[]{aVar, jSONObject});
                    } else if (eVar.q()) {
                        eVar.l(true);
                        aVar.new b().executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, jSONObject);
                    } else {
                        eVar.j(jSONObject);
                    }
                }
                eVar.h();
            }
        } catch (Throwable th) {
            f.h("ConfigIncrementalManager.reUpdateCacheConfigAsync.error.", th);
        }
    }

    public final synchronized void d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1066319563")) {
            iSurgeon.surgeon$dispatch("-1066319563", new Object[]{this});
            return;
        }
        this.a.g();
        this.a.m();
        this.a.b(true);
        List<BaseConfigItem> listC = this.a.c();
        PopMiscInfoFileHelper.m().c(this.d, listC, true);
        com.aliexpress.android.globalhouyi.info.frequency.c.r().putFrequencyInfos(listC, true);
        com.aliexpress.android.globalhouyi.info.increment.b.c().putIncrementalConfigs(listC);
    }

    public final List<BaseConfigItem> e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1379251087") ? (List) iSurgeon.surgeon$dispatch("-1379251087", new Object[]{this}) : this.a.c();
    }

    public final void f(Set set) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-804643998")) {
            iSurgeon.surgeon$dispatch("-804643998", new Object[]{this, set});
            return;
        }
        if (set == null) {
            set = new HashSet();
        }
        this.a.o(true);
        new AsyncTaskC0179a().executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, (String[]) set.toArray(new String[0]));
    }

    public final boolean g() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-286185331") ? ((Boolean) iSurgeon.surgeon$dispatch("-286185331", new Object[]{this})).booleanValue() : this.a.a();
    }

    public final boolean h() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1267159275") ? ((Boolean) iSurgeon.surgeon$dispatch("1267159275", new Object[]{this})).booleanValue() : this.a.d();
    }

    public final void i() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1540035041")) {
            iSurgeon.surgeon$dispatch("1540035041", new Object[]{this, Boolean.FALSE});
        } else {
            this.a.b(false);
        }
    }
}
