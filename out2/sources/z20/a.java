package z20;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.globalhouyi.factory.PLViewInfo;
import com.aliexpress.android.globalhouyi.factory.view.base.PopLayerBaseView;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.lang.reflect.Constructor;
import java.util.HashMap;
import java.util.HashSet;
import t30.f;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final HashMap<String, Class<? extends PopLayerBaseView>> a = new HashMap<>();
    public Class<? extends PopLayerBaseView> b;
    public String c;

    /* JADX INFO: renamed from: z20.a$a, reason: collision with other inner class name */
    public static class C0248a {
        public static final a a = new a();
    }

    public a() {
        new HashSet();
        this.c = InitSecurityBridge.BLANK_STRING;
    }

    public static a c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "643292449") ? (a) iSurgeon.surgeon$dispatch("643292449", new Object[0]) : C0248a.a;
    }

    public final PopLayerBaseView a(Activity activity, String str) {
        Class<? extends PopLayerBaseView> cls;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1314814242")) {
            return (PopLayerBaseView) iSurgeon.surgeon$dispatch("1314814242", new Object[]{this, activity, str});
        }
        Class<? extends PopLayerBaseView> cls2 = this.a.get(str);
        if (cls2 == null && TextUtils.isEmpty(str) && (cls = this.b) != null) {
            f.f("%s.create:use baseItem.", "a");
            cls2 = cls;
        }
        if (cls2 == null) {
            f.f("%s.create:can't find type.", "a");
            return null;
        }
        try {
            Constructor<? extends PopLayerBaseView> declaredConstructor = cls2.getDeclaredConstructor(Context.class);
            declaredConstructor.setAccessible(true);
            return declaredConstructor.newInstance(activity);
        } catch (Throwable th) {
            f.h("a".concat(".newInstance fail!"), th);
            return null;
        }
    }

    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1892760732") ? (String) iSurgeon.surgeon$dispatch("-1892760732", new Object[]{this}) : this.c;
    }

    public final boolean d(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1936539425")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1936539425", new Object[]{this, str})).booleanValue();
        }
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return this.a.keySet().contains(str);
    }

    @Deprecated
    public final void e(Class<? extends PopLayerBaseView> cls) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-737653190")) {
            iSurgeon.surgeon$dispatch("-737653190", new Object[]{this, cls});
            return;
        }
        PLViewInfo pLViewInfo = (PLViewInfo) cls.getAnnotation(PLViewInfo.class);
        if (pLViewInfo == null) {
            throw new RuntimeException("no annotation " + PLViewInfo.class.getName() + " found for " + cls);
        }
        HashMap<String, Class<? extends PopLayerBaseView>> map = this.a;
        if (map.containsKey(pLViewInfo.type())) {
            throw new RuntimeException("type:" + pLViewInfo.type() + " already registered.");
        }
        map.put(pLViewInfo.type(), cls);
        if (pLViewInfo.isDefaultType()) {
            this.b = cls;
            this.c = pLViewInfo.type();
        }
    }
}
