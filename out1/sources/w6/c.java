package w6;

import android.app.Application;
import android.content.Context;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import java.lang.reflect.InvocationTargetException;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static Application f16752a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Context f16753b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Pattern f16754c = Pattern.compile("\\b(?:\\d{1,3}\\.){3}\\d{1,3}\\b");

    public static Application a() {
        Application application = f16752a;
        if (application != null) {
            return application;
        }
        try {
            Class<?> cls = Class.forName("android.app.ActivityThread");
            Application application2 = (Application) cls.getMethod("getApplication", new Class[0]).invoke(cls.getMethod("currentActivityThread", new Class[0]).invoke(null, null), null);
            f16752a = application2;
            return application2;
        } catch (ClassNotFoundException e10) {
            e10.printStackTrace();
            return null;
        } catch (IllegalAccessException e11) {
            e11.printStackTrace();
            return null;
        } catch (IllegalArgumentException e12) {
            e12.printStackTrace();
            return null;
        } catch (NoSuchMethodException e13) {
            e13.printStackTrace();
            return null;
        } catch (InvocationTargetException e14) {
            e14.printStackTrace();
            return null;
        }
    }

    public static String b() {
        return a().getApplicationContext().getFilesDir().getPath() + "/.aidcnet";
    }

    public static boolean c(String str) {
        return str == null || str.equalsIgnoreCase(CodeInputView.EMPTY_TEXT);
    }
}
