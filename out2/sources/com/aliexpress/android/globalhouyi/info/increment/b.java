package com.aliexpress.android.globalhouyi.info.increment;

import android.annotation.SuppressLint;
import android.os.AsyncTask;
import android.text.TextUtils;
import b30.e;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.parser.Feature;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.globalhouyi.PopLayer;
import com.aliexpress.android.globalhouyi.norm.IModuleSwitchAdapter;
import com.aliexpress.android.globalhouyi.trigger.BaseConfigItem;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.io.File;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import t30.f;
import t30.k;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b implements com.aliexpress.android.globalhouyi.info.increment.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public c a;

    @SuppressLint({"StaticFieldLeak"})
    public class a extends AsyncTask<String, Void, Set<String>> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final int a = 2;

        public a() {
        }

        @Override // android.os.AsyncTask
        public final Set<String> doInBackground(String[] strArr) {
            String[] strArr2 = strArr;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1515215049")) {
                return (Set) iSurgeon.surgeon$dispatch("-1515215049", new Object[]{this, strArr2});
            }
            try {
                String strF = k.f(b.this.b(this.a));
                if (TextUtils.isEmpty(strF)) {
                    return null;
                }
                return (Set) JSON.parseObject(strF, new PopIncrementalConfigsFileHelper$ReadJsonFileTask$1().getType(), new Feature[0]);
            } catch (Throwable th) {
                f.h("ReadJsonFileTask.doInBackground.error.", th);
                return null;
            }
        }

        @Override // android.os.AsyncTask
        public final void onPostExecute(Set<String> set) {
            Set<String> set2 = set;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1897618592")) {
                iSurgeon.surgeon$dispatch("1897618592", new Object[]{this, set2});
            } else {
                super.onPostExecute(set2);
                PopLayer.m().q(set2, this.a);
            }
        }
    }

    /* JADX INFO: renamed from: com.aliexpress.android.globalhouyi.info.increment.b$b, reason: collision with other inner class name */
    public static class C0053b {
        public static final b a = new b();
    }

    @SuppressLint({"StaticFieldLeak"})
    public class c extends AsyncTask<String, Void, Void> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final int a = 2;
        public final List<BaseConfigItem> b;

        public c(List list) {
            this.b = list;
        }

        @Override // android.os.AsyncTask
        public final Void doInBackground(String[] strArr) {
            String[] strArr2 = strArr;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "634198444")) {
                return (Void) iSurgeon.surgeon$dispatch("634198444", new Object[]{this, strArr2});
            }
            List<BaseConfigItem> list = this.b;
            if (list == null) {
                return null;
            }
            try {
                HashSet hashSet = new HashSet();
                for (BaseConfigItem baseConfigItem : list) {
                    if (baseConfigItem != null && !TextUtils.isEmpty(baseConfigItem.json)) {
                        hashSet.add(baseConfigItem.json);
                    }
                }
                k.q(b.this.b(this.a), JSON.toJSONString(hashSet));
                return null;
            } catch (Throwable th) {
                f.h("WriteJsonFileTask.saveStringToFile.error.", th);
                return null;
            }
        }
    }

    public static com.aliexpress.android.globalhouyi.info.increment.a c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "944677567")) {
            return (com.aliexpress.android.globalhouyi.info.increment.a) iSurgeon.surgeon$dispatch("944677567", new Object[0]);
        }
        if (!PopLayer.m().x()) {
            return com.aliexpress.android.globalhouyi.info.increment.c.b();
        }
        IModuleSwitchAdapter iModuleSwitchAdapterC = x20.a.f().c();
        return (iModuleSwitchAdapterC == null || !iModuleSwitchAdapterC.isFileHelperFixEnable()) ? C0053b.a : PopIncrementalConfigsFileHelperNew.b();
    }

    @Override // com.aliexpress.android.globalhouyi.info.increment.a
    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1224641620")) {
            iSurgeon.surgeon$dispatch("1224641620", new Object[]{this});
            return;
        }
        try {
            new a().execute(new String[0]);
        } catch (Throwable th) {
            f.h("PopIncrementalConfigsFileHelper.readAndSetup.error.", th);
        }
    }

    public final String b(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "775594944")) {
            return (String) iSurgeon.surgeon$dispatch("775594944", new Object[]{this, Integer.valueOf(i)});
        }
        if (i != 2) {
            return InitSecurityBridge.BLANK_STRING;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(PopLayer.m().c().getFilesDir().getAbsolutePath());
        String str = File.separator;
        return android.taobao.windvane.jsbridge.a.a(sb, str, "global_houyi", str, "global_houyi_incremental_configs_page");
    }

    @Override // com.aliexpress.android.globalhouyi.info.increment.a
    public final long getIncrementMaxEffectTime() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1038926181") ? ((Long) iSurgeon.surgeon$dispatch("1038926181", new Object[]{this})).longValue() : e.m();
    }

    @Override // com.aliexpress.android.globalhouyi.info.increment.a
    public final boolean isIncrementEnable() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "579170070") ? ((Boolean) iSurgeon.surgeon$dispatch("579170070", new Object[]{this})).booleanValue() : e.x();
    }

    @Override // com.aliexpress.android.globalhouyi.info.increment.a
    public final void putIncrementalConfigs(List<BaseConfigItem> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-571093403")) {
            iSurgeon.surgeon$dispatch("-571093403", new Object[]{this, list});
            return;
        }
        try {
            c cVar = this.a;
            if (cVar != null && AsyncTask.Status.FINISHED != cVar.getStatus()) {
                this.a.cancel(true);
            }
            c cVar2 = new c(list);
            this.a = cVar2;
            cVar2.execute(new String[0]);
        } catch (Throwable th) {
            f.h("PopIncrementalConfigsFileHelper.putPersistentTimeTravelSec.error.", th);
        }
    }
}
