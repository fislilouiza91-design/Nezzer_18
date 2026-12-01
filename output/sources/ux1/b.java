package ux1;

import java.lang.reflect.Constructor;
import mtopsdk.common.util.TBSdkLog;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class b {
    public static a a(int i12, String str) {
        if (str == null) {
            return null;
        }
        str.getClass();
        switch (str) {
            case "SSR":
                return b("mtopsdk.ssrcore.SsrMtopInitTask");
            case "CUTE":
                return b("qmtopsdk.mtop.global.init.QMtopInitTask");
            case "OPEN":
                return b("mtopsdk.mtop.global.init.OpenMtopInitTask");
            case "INNER":
                return b("mtopsdk.mtop.global.init.InnerMtopInitTask");
            case "PRODUCT":
                return b("mtopsdk.mtop.global.init.ProductMtopInitTask");
            default:
                if (i12 == 0) {
                    return b("mtopsdk.mtop.global.init.InnerMtopInitTask");
                }
                if (1 == i12) {
                    return b("mtopsdk.mtop.global.init.OpenMtopInitTask");
                }
                if (2 == i12) {
                    return b("mtopsdk.mtop.global.init.ProductMtopInitTask");
                }
                if (3 == i12) {
                    return b("qmtopsdk.mtop.global.init.QMtopInitTask");
                }
                return 4 == i12 ? b("mtopsdk.ssrcore.SsrMtopInitTask") : b("mtopsdk.mtop.global.init.InnerMtopInitTask");
        }
    }

    public static a b(String str) {
        try {
            Constructor<?> declaredConstructor = Class.forName(str).getDeclaredConstructor(new Class[0]);
            declaredConstructor.setAccessible(true);
            return (a) declaredConstructor.newInstance(new Object[0]);
        } catch (Throwable unused) {
            TBSdkLog.d("mtopsdk.MtopInitTaskFactory", null, "reflect IMtopInitTask instance error.clazzName=".concat(str));
            return null;
        }
    }
}
