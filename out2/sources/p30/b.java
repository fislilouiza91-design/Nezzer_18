package p30;

import ag0.i;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Pair;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.globalhouyi.PopLayer;
import com.aliexpress.android.globalhouyi.info.misc.PopMiscInfoFileHelper;
import com.aliexpress.android.globalhouyi.norm.IConfigAdapter;
import com.aliexpress.android.globalhouyi.trigger.BaseConfigItem;
import com.aliexpress.android.globalhouyi.utils.Monitor;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import q30.f;
import t30.k;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Monitor.TargetClass
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final IConfigAdapter b;
    public final com.aliexpress.android.globalhouyi.trigger.a c;

    @Monitor.TargetField
    public final f a = q30.c.m();
    public final ArrayList g = new ArrayList();
    public final a h = new a(Looper.getMainLooper());
    public final String e = "poplayer_black_list";
    public final int f = 2;
    public volatile String d = "poplayer_config";

    public class a extends Handler {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            String string;
            long j;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-86898650")) {
                iSurgeon.surgeon$dispatch("-86898650", new Object[]{this, message});
                return;
            }
            d dVar = (d) message.obj;
            Bundle data = message.getData();
            if (data != null) {
                string = data.getString("configVersion");
                j = data.getLong("taskST");
            } else {
                string = InitSecurityBridge.BLANK_STRING;
                j = 0;
            }
            b.a(b.this, dVar, string, j);
        }
    }

    /* JADX INFO: renamed from: p30.b$b, reason: collision with other inner class name */
    public static class C0180b {
        public final Context a;

        public C0180b(Context context) {
            this.a = context;
        }
    }

    public class c implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final Context a;
        public final String b;
        public final long c;

        public c(Context context) {
            this.a = context;
            this.b = TextUtils.isEmpty(InitSecurityBridge.BLANK_STRING) ? b.this.a.i() : InitSecurityBridge.BLANK_STRING;
            long jCurrentTimeMillis = System.currentTimeMillis();
            this.c = jCurrentTimeMillis;
            t30.f.f("UpdateCacheConfigRunnable.create instance. taskST: %s", Long.valueOf(jCurrentTimeMillis));
        }

        @Override // java.lang.Runnable
        public final void run() {
            d dVar;
            String str = this.b;
            b bVar = b.this;
            long j = this.c;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1984190962")) {
                iSurgeon.surgeon$dispatch("-1984190962", new Object[]{this});
                return;
            }
            try {
                t30.f.a("UpdateCacheConfigRunnable.run. taskST: %s, create -> run, costTime: %sms", Long.valueOf(j), Long.valueOf(System.currentTimeMillis() - j));
                dVar = b.b(bVar, this.a, str, j);
            } catch (Throwable th) {
                t30.f.h("UpdateCacheConfigRunnable.run.fail. taskST: " + j, th);
                dVar = new d();
            }
            Message messageObtain = Message.obtain();
            messageObtain.obj = dVar;
            Bundle bundle = new Bundle();
            bundle.putString("configVersion", str);
            bundle.putLong("taskST", j);
            messageObtain.setData(bundle);
            bVar.h.sendMessage(messageObtain);
        }
    }

    public b(IConfigAdapter iConfigAdapter, com.aliexpress.android.globalhouyi.trigger.a aVar) {
        this.b = iConfigAdapter;
        this.c = aVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static void a(b bVar, d dVar, String str, long j) {
        f fVar = bVar.a;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1705314973")) {
            iSurgeon.surgeon$dispatch("1705314973", new Object[]{bVar, dVar, str, Long.valueOf(j)});
            return;
        }
        try {
            t30.f.a("UpdateCacheConfigRunnable.processUpdateTaskResult. taskST: %s, create -> finish, costTime: %sms", Long.valueOf(j), Long.valueOf(System.currentTimeMillis() - j));
            fVar.b(true);
            ?? r4 = dVar.a;
            ?? r5 = dVar.b;
            fVar.f(r4);
            fVar.k(r5);
            fVar.j(dVar.c);
            fVar.l(str);
            com.aliexpress.android.globalhouyi.trigger.a aVar = bVar.c;
            if (aVar != 0) {
                aVar.a(0, "OBSERVER", str, r5);
            }
            fVar.g(false);
            t30.f.g("configUpdate", InitSecurityBridge.BLANK_STRING, "onConfigChanged taskST=%s configVersion=%s.", Long.valueOf(j), str);
        } catch (Throwable th) {
            t30.f.h("UpdateCacheConfigRunnable.processUpdateTaskResult.error. taskST: " + j, th);
            fVar.g(false);
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "196717786")) {
            iSurgeon2.surgeon$dispatch("196717786", new Object[]{bVar});
            return;
        }
        if (bVar.j()) {
            return;
        }
        ArrayList arrayList = bVar.g;
        if (arrayList.isEmpty()) {
            return;
        }
        C0180b c0180b = (C0180b) arrayList.remove(0);
        c0180b.getClass();
        bVar.l(c0180b.a);
    }

    public static d b(b bVar, Context context, String str, long j) {
        int i;
        String[] strArr;
        long j2;
        String str2;
        bVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-172740290")) {
            return (d) iSurgeon.surgeon$dispatch("-172740290", new Object[]{bVar, Boolean.FALSE, context, str, Long.valueOf(j)});
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        t30.f.f("UpdateCacheConfigRunnable.getUpdateCacheConfig?init=%s taskST=%s .run.start", Boolean.FALSE, Long.valueOf(j));
        String configItemByKey = bVar.b.getConfigItemByKey(context, "poplayer_version");
        if (!TextUtils.isEmpty(configItemByKey) && !configItemByKey.equals("2")) {
            t30.f.e("configUpdate", "UpdateCacheConfigRunnable.getUpdateCacheConfig.configSet.version check fail.return. taskST: " + j);
            return new d();
        }
        ArrayList arrayList = new ArrayList();
        String configItemByKey2 = bVar.b.getConfigItemByKey(context, bVar.d);
        if (h(configItemByKey2)) {
            t30.f.e("configUpdate", "UpdateCacheConfigRunnable.getUpdateCacheConfig.configSet.empty.return. taskST: " + j);
            return new d();
        }
        t30.f.f("UpdateCacheConfigRunnable.getUpdateCacheConfig.taskST: %s, configSet: %s", Long.valueOf(j), configItemByKey2);
        String configItemByKey3 = bVar.b.getConfigItemByKey(context, bVar.e);
        List arrayList2 = h(configItemByKey3) ? new ArrayList() : Arrays.asList(configItemByKey3.split(","));
        t30.f.f("UpdateCacheConfigRunnable.getUpdateCacheConfig.taskST: %s, blacklist.%s", Long.valueOf(j), configItemByKey3);
        String[] strArrSplit = configItemByKey2.split(",");
        ArrayList arrayList3 = new ArrayList();
        int length = strArrSplit.length;
        int i2 = 0;
        while (i2 < length) {
            String strTrim = strArrSplit[i2].trim();
            String configItemByKey4 = bVar.b.getConfigItemByKey(context, strTrim);
            try {
                Pair<String, String> pairB = p30.c.b(configItemByKey4);
                if (pairB != null) {
                    i = i2;
                    try {
                        str2 = (String) pairB.second;
                    } catch (Throwable th) {
                        th = th;
                        strArr = strArrSplit;
                        j2 = jElapsedRealtime;
                        StringBuilder sbC = i.c("UpdateCacheConfigRunnable.getUpdateCacheConfig.parse.error.indexId{", strTrim, "}.content{", configItemByKey4, "}, taskST: ");
                        sbC.append(j);
                        t30.f.h(sbC.toString(), th);
                        i2 = i + 1;
                        strArrSplit = strArr;
                        jElapsedRealtime = j2;
                    }
                } else {
                    i = i2;
                    str2 = configItemByKey4;
                }
                strArr = strArrSplit;
                try {
                    BaseConfigItem baseConfigItemB = bVar.c.b(str2);
                    if (baseConfigItemB != null) {
                        j2 = jElapsedRealtime;
                        try {
                            if (TextUtils.isEmpty(baseConfigItemB.uuid)) {
                                t30.f.c("UpdateCacheConfigRunnable.getUpdateCacheConfig, rawConfig.uuid == null, taskST: %s, indexId: %s", Long.valueOf(j), strTrim);
                            } else {
                                baseConfigItemB.trackUuid = strTrim;
                                baseConfigItemB.indexID = baseConfigItemB.uuid;
                                baseConfigItemB.configVersion = str;
                                baseConfigItemB.json = str2;
                                baseConfigItemB.sourceType = 0;
                                if (pairB != null && !TextUtils.isEmpty((CharSequence) pairB.first)) {
                                    baseConfigItemB.abGroupID = (String) pairB.first;
                                }
                                arrayList.add(baseConfigItemB);
                                arrayList3.add(baseConfigItemB.uuid);
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            StringBuilder sbC2 = i.c("UpdateCacheConfigRunnable.getUpdateCacheConfig.parse.error.indexId{", strTrim, "}.content{", configItemByKey4, "}, taskST: ");
                            sbC2.append(j);
                            t30.f.h(sbC2.toString(), th);
                        }
                    } else {
                        j2 = jElapsedRealtime;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    j2 = jElapsedRealtime;
                    StringBuilder sbC3 = i.c("UpdateCacheConfigRunnable.getUpdateCacheConfig.parse.error.indexId{", strTrim, "}.content{", configItemByKey4, "}, taskST: ");
                    sbC3.append(j);
                    t30.f.h(sbC3.toString(), th);
                    i2 = i + 1;
                    strArrSplit = strArr;
                    jElapsedRealtime = j2;
                }
            } catch (Throwable th4) {
                th = th4;
                i = i2;
            }
            i2 = i + 1;
            strArrSplit = strArr;
            jElapsedRealtime = j2;
        }
        bVar.c.c(bVar.b, context);
        PopMiscInfoFileHelper.m().c(bVar.f, arrayList, false);
        com.aliexpress.android.globalhouyi.info.frequency.c.r().putFrequencyInfos(arrayList, false);
        t30.f.a("UpdateCacheConfigRunnable.getUpdateCacheConfig?init=%s taskST=%s .run.end. costTime: %sms", Boolean.FALSE, Long.valueOf(j), Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime));
        return new d(arrayList, arrayList3, arrayList2);
    }

    public static boolean h(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "654316899")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("654316899", new Object[]{str})).booleanValue();
        }
        return str == null || InitSecurityBridge.BLANK_STRING.equals(str) || "\"\"".equals(str);
    }

    public final IConfigAdapter c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2051283133") ? (IConfigAdapter) iSurgeon.surgeon$dispatch("-2051283133", new Object[]{this}) : this.b;
    }

    public final String d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "567640487") ? (String) iSurgeon.surgeon$dispatch("567640487", new Object[]{this}) : this.a.i();
    }

    public final List<String> e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "889959548") ? (List) iSurgeon.surgeon$dispatch("889959548", new Object[]{this}) : this.a.h();
    }

    public final List<BaseConfigItem> f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1720446813") ? (List) iSurgeon.surgeon$dispatch("1720446813", new Object[]{this}) : this.a.c();
    }

    public final List<String> g() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-98959809") ? (List) iSurgeon.surgeon$dispatch("-98959809", new Object[]{this}) : this.a.e();
    }

    public final boolean i() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1476058657") ? ((Boolean) iSurgeon.surgeon$dispatch("1476058657", new Object[]{this})).booleanValue() : this.a.a();
    }

    public final boolean j() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "604938711") ? ((Boolean) iSurgeon.surgeon$dispatch("604938711", new Object[]{this})).booleanValue() : this.a.d();
    }

    public final void k() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "387439989")) {
            iSurgeon.surgeon$dispatch("387439989", new Object[]{this, Boolean.FALSE});
        } else {
            this.a.b(false);
        }
    }

    public final void l(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-323245330")) {
            iSurgeon.surgeon$dispatch("-323245330", new Object[]{this, Boolean.FALSE, InitSecurityBridge.BLANK_STRING, context});
            return;
        }
        if (PopLayer.m().x()) {
            if (j()) {
                this.g.add(new C0180b(context));
            } else {
                this.a.g(true);
                k.p(new c(context));
            }
        }
    }

    public static class d {
        public final Object a;
        public final Object b;
        public final List<String> c;

        public d(ArrayList arrayList, ArrayList arrayList2, List list) {
            this.a = arrayList;
            this.b = arrayList2;
            this.c = list;
        }

        public d() {
            this.a = new CopyOnWriteArrayList();
            this.b = new CopyOnWriteArrayList();
            this.c = new CopyOnWriteArrayList();
        }
    }
}
