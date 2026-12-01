package b6;

import android.os.Handler;
import android.os.Looper;
import android.util.LruCache;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public abstract class b<ExposeKey, ExposeData> implements e<ExposeKey, ExposeData> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Handler f5614a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public LruCache<ExposeKey, a<ExposeData>> f5616c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap f5615b = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final HashMap f5617d = new HashMap();

    public static class a<ExposeData> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ExposeData f5618a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f5619b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Runnable f5620c;

        public a(ExposeData exposedata, String str, Runnable runnable) {
            this.f5618a = exposedata;
            this.f5619b = str;
            this.f5620c = runnable;
        }
    }

    public static Map j(b bVar) {
        bVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-768981884")) {
            return (Map) iSurgeon.surgeon$dispatch("-768981884", new Object[]{bVar});
        }
        HashMap map = new HashMap();
        for (Map.Entry<ExposeKey, a<ExposeData>> entry : bVar.f5616c.snapshot().entrySet()) {
            map.put(entry.getKey(), entry.getValue().f5618a);
        }
        return map;
    }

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
    @Override // b6.e
    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-52326488")) {
            iSurgeon.surgeon$dispatch("-52326488", new Object[]{this});
            return;
        }
        if (!p() || this.f5616c.size() == 0) {
            return;
        }
        try {
            for (Map.Entry<ExposeKey, a<ExposeData>> entry : this.f5616c.snapshot().entrySet()) {
                ExposeKey key = entry.getKey();
                ExposeData exposedata = entry.getValue().f5618a;
                String str = entry.getValue().f5619b;
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-1559630642")) {
                    iSurgeon2.surgeon$dispatch("-1559630642", new Object[]{this, key, exposedata, str});
                } else {
                    o(key, exposedata, str, 0L);
                }
            }
        } catch (Throwable unused) {
        }
    }

    @Override // b6.e
    public final void b(@NonNull Integer num, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1270118856")) {
            iSurgeon.surgeon$dispatch("-1270118856", new Object[]{this, num, str});
        } else {
            this.f5617d.remove(num);
        }
    }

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
    @Override // b6.e
    public final void c(@Nullable Integer num, String str, boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1267311160")) {
            iSurgeon.surgeon$dispatch("-1267311160", new Object[]{this, num, str, Boolean.valueOf(z12)});
            return;
        }
        ExposeData exposedataU = u(num, str);
        a aVar = (a) this.f5615b.remove(num);
        if (aVar != null) {
            this.f5614a.removeCallbacks(aVar.f5620c);
        }
        if (z12) {
            q(exposedataU, num, str);
        }
    }

    @Override // b6.e
    public final void d(Integer num, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2037327500")) {
            iSurgeon.surgeon$dispatch("2037327500", new Object[]{this, num, str});
        } else {
            c(num, str, true);
        }
    }

    @Override // b6.e
    public final void destroy() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-146151220")) {
            iSurgeon.surgeon$dispatch("-146151220", new Object[]{this});
            return;
        }
        if (p()) {
            this.f5614a = null;
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-1139038261")) {
                iSurgeon2.surgeon$dispatch("-1139038261", new Object[]{this});
            }
        }
    }

    @Override // b6.e
    public final Map<ExposeKey, ExposeData> e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2100670640")) {
            return (Map) iSurgeon.surgeon$dispatch("2100670640", new Object[]{this});
        }
        HashMap map = this.f5617d;
        HashMap map2 = new HashMap(map);
        map.clear();
        return map2;
    }

    @Override // b6.e
    public final void f(@NonNull ExposeKey exposekey, ExposeData exposedata, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1903144958")) {
            iSurgeon.surgeon$dispatch("-1903144958", new Object[]{this, exposekey, exposedata, str});
        } else {
            o(exposekey, exposedata, str, n());
        }
    }

    @Override // b6.e
    public final void g(@NonNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-969216064")) {
            iSurgeon.surgeon$dispatch("-969216064", new Object[]{this, str});
            return;
        }
        if (p()) {
            for (Map.Entry entry : this.f5617d.entrySet()) {
                Object key = entry.getKey();
                Object value = entry.getValue();
                ISurgeon iSurgeon2 = $surgeonFlag;
                (InstrumentAPI.support(iSurgeon2, "1533763218") ? (Runnable) iSurgeon2.surgeon$dispatch("1533763218", new Object[]{this, key, value, str}) : new b6.a(this, key, value, str)).run();
            }
        }
    }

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
    @Override // b6.e
    public final void h(@NonNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1983669364")) {
            iSurgeon.surgeon$dispatch("1983669364", new Object[]{this, str});
            return;
        }
        for (Map.Entry entry : this.f5617d.entrySet()) {
            f(entry.getKey(), entry.getValue(), str);
        }
    }

    @Override // b6.e
    public final void i(@NonNull Integer num, @Nullable WeakReference weakReference) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1138227313")) {
            iSurgeon.surgeon$dispatch("-1138227313", new Object[]{this, num, weakReference});
        } else {
            this.f5617d.put(num, weakReference);
        }
    }

    public int k() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1827337930")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1827337930", new Object[]{this})).intValue();
        }
        return 8;
    }

    public LruCache<ExposeKey, a<ExposeData>> l() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1303612305") ? (LruCache) iSurgeon.surgeon$dispatch("1303612305", new Object[]{this}) : new LruCache<>(k());
    }

    public Handler m() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1064673006")) {
            return (Handler) iSurgeon.surgeon$dispatch("1064673006", new Object[]{this});
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        return new Handler(InstrumentAPI.support(iSurgeon2, "762767788") ? (Looper) iSurgeon2.surgeon$dispatch("762767788", new Object[]{this}) : Looper.getMainLooper());
    }

    public long n() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1197324795")) {
            return ((Long) iSurgeon.surgeon$dispatch("1197324795", new Object[]{this})).longValue();
        }
        return 0L;
    }

    public final void o(ExposeKey exposekey, ExposeData exposedata, String str, long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1820643681")) {
            iSurgeon.surgeon$dispatch("-1820643681", new Object[]{this, exposekey, exposedata, str, Long.valueOf(j12)});
            return;
        }
        if (p()) {
            HashMap map = this.f5615b;
            a aVar = (a) map.remove(exposekey);
            if (aVar != null) {
                this.f5614a.removeCallbacks(aVar.f5620c);
            }
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "1171907111")) {
                iSurgeon2.surgeon$dispatch("1171907111", new Object[]{this, exposekey, exposedata, str, Long.valueOf(j12)});
                return;
            }
            ISurgeon iSurgeon3 = $surgeonFlag;
            Runnable aVar2 = InstrumentAPI.support(iSurgeon3, "1533763218") ? (Runnable) iSurgeon3.surgeon$dispatch("1533763218", new Object[]{this, exposekey, exposedata, str}) : new b6.a(this, exposekey, exposedata, str);
            map.put(exposekey, new a(exposedata, str, aVar2));
            this.f5614a.postDelayed(aVar2, j12);
        }
    }

    public final boolean p() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2126889313")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("2126889313", new Object[]{this})).booleanValue();
        }
        return this.f5614a != null;
    }

    @Override // b6.e
    public final void prepare() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1399473311")) {
            iSurgeon.surgeon$dispatch("1399473311", new Object[]{this});
            return;
        }
        if (p()) {
            return;
        }
        this.f5614a = m();
        this.f5616c = l();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "406586270")) {
            iSurgeon2.surgeon$dispatch("406586270", new Object[]{this});
        }
    }

    public void q(@Nullable Object obj, Integer num, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1371608797")) {
            iSurgeon.surgeon$dispatch("-1371608797", new Object[]{this, num, obj, str});
        }
    }

    public boolean r(ExposeKey exposekey, ExposeData exposedata, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1751368354")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1751368354", new Object[]{this, exposekey, exposedata, str})).booleanValue();
        }
        return false;
    }

    public abstract void s(ExposeKey exposekey, ExposeData exposedata, String str);

    public abstract boolean t(String str, Object obj, Object obj2, Map map);

    public final ExposeData u(@Nullable ExposeKey exposekey, String str) {
        a<ExposeData> aVarRemove;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1790499300")) {
            return (ExposeData) iSurgeon.surgeon$dispatch("1790499300", new Object[]{this, exposekey, str});
        }
        if (!p() || (aVarRemove = this.f5616c.remove(exposekey)) == null) {
            return null;
        }
        this.f5614a.removeCallbacks(aVarRemove.f5620c);
        return aVarRemove.f5618a;
    }
}
