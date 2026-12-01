package c40;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.ju.track.impl.TrackImpl;
import java.lang.reflect.Method;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class k {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ConcurrentHashMap f6384a = new ConcurrentHashMap();

    public static Object a(String str, String str2, Class[] clsArr, Object[] objArr) throws Exception {
        Method method;
        Method declaredMethod;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "296255558")) {
            return iSurgeon.surgeon$dispatch("296255558", new Object[]{str, str2, clsArr, objArr});
        }
        Class<?> cls = Class.forName(str);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1296674069")) {
            return iSurgeon2.surgeon$dispatch("1296674069", new Object[]{cls, null, str2, clsArr, objArr});
        }
        ConcurrentHashMap concurrentHashMap = f6384a;
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "2075818802")) {
            declaredMethod = (Method) iSurgeon3.surgeon$dispatch("2075818802", new Object[]{cls, str2, clsArr});
        } else {
            String strConcat = cls.getName().concat(TrackImpl.PARAM_INTERNAL_SPM_SPLIT).concat(str2);
            if (clsArr != null && clsArr.length > 0) {
                String strConcat2 = strConcat.concat("(");
                for (Class cls2 : clsArr) {
                    strConcat2 = strConcat2.concat(cls2.getName()).concat(",");
                }
                strConcat = strConcat2.substring(0, strConcat2.length() - 1).concat(")");
            }
            try {
                method = concurrentHashMap.containsKey(strConcat) ? (Method) concurrentHashMap.get(strConcat) : null;
            } catch (Throwable th2) {
                l.b("ReflectUtils_getMethod", th2);
            }
            if (method == null) {
                declaredMethod = clsArr == null ? cls.getDeclaredMethod(str2, new Class[0]) : cls.getDeclaredMethod(str2, clsArr);
                declaredMethod.setAccessible(true);
                concurrentHashMap.put(strConcat, declaredMethod);
            } else {
                declaredMethod = method;
            }
        }
        return objArr == null ? declaredMethod.invoke(null, new Object[0]) : declaredMethod.invoke(null, objArr);
    }
}
