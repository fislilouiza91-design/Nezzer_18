package qg1;

import java.lang.reflect.Method;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final c f66475a = new c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Class<?> f66476b;

    @JvmStatic
    public static final void a(@Nullable String str, @Nullable String str2) {
        try {
            if (f66476b == null) {
                f66475a.getClass();
                f66476b = Class.forName("com.unity3d.player.UnityPlayer");
            }
            Class<?> cls = f66476b;
            if (cls == null) {
                i.o("unityPlayer");
                throw null;
            }
            Method method = cls.getMethod("UnitySendMessage", String.class, String.class, String.class);
            Class<?> cls2 = f66476b;
            if (cls2 != null) {
                method.invoke(cls2, "UnityFacebookSDKPlugin", str, str2);
            } else {
                i.o("unityPlayer");
                throw null;
            }
        } catch (Exception unused) {
        }
    }
}
