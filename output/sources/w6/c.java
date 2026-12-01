package w6;

import android.app.Application;
import android.content.Context;
import java.lang.reflect.InvocationTargetException;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static Application f71924a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Context f71925b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Pattern f71926c = Pattern.compile("\\b(?:\\d{1,3}\\.){3}\\d{1,3}\\b");

    public static Application a() {
        Application application = f71924a;
        if (application != null) {
            return application;
        }
        try {
            Class<?> cls = Class.forName("android.app.ActivityThread");
            Application application2 = (Application) cls.getMethod("getApplication", new Class[0]).invoke(cls.getMethod("currentActivityThread", new Class[0]).invoke(null, null), null);
            f71924a = application2;
            return application2;
        } catch (ClassNotFoundException e12) {
            e12.printStackTrace();
            return null;
        } catch (IllegalAccessException e13) {
            e13.printStackTrace();
            return null;
        } catch (IllegalArgumentException e14) {
            e14.printStackTrace();
            return null;
        } catch (NoSuchMethodException e15) {
            e15.printStackTrace();
            return null;
        } catch (InvocationTargetException e16) {
            e16.printStackTrace();
            return null;
        }
    }

    public static String b() {
        return a().getApplicationContext().getFilesDir().getPath() + "/.aidcnet";
    }

    public static boolean c(String str) {
        return str == null || str.equalsIgnoreCase("");
    }
}
