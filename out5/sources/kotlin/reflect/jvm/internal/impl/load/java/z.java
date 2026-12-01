package kotlin.reflect.jvm.internal.impl.load.java;

import com.taobao.monitor.impl.common.ThreadSwitcher;
import com.taobao.tao.messagekit.base.network.MtopConnection;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class z {

    @JvmField
    @NotNull
    public static final kotlin.reflect.jvm.internal.impl.name.c a;

    @NotNull
    public static final kotlin.reflect.jvm.internal.impl.name.b b;

    static {
        kotlin.reflect.jvm.internal.impl.name.c cVar = new kotlin.reflect.jvm.internal.impl.name.c("kotlin.jvm.JvmField");
        a = cVar;
        kotlin.reflect.jvm.internal.impl.name.b.a.b(cVar);
        kotlin.reflect.jvm.internal.impl.name.b.a.b(new kotlin.reflect.jvm.internal.impl.name.c("kotlin.reflect.jvm.internal.ReflectionFactoryImpl"));
        b = kotlin.reflect.jvm.internal.impl.name.b.a.a("kotlin/jvm/internal/RepeatableContainer", false);
    }

    @JvmStatic
    @NotNull
    public static final String a(@NotNull String propertyName) {
        kotlin.jvm.internal.i.f(propertyName, "propertyName");
        if (c(propertyName)) {
            return propertyName;
        }
        return MtopConnection.REQ_MODE_GET + vw1.a.a(propertyName);
    }

    @JvmStatic
    @NotNull
    public static final String b(@NotNull String str) {
        String strA;
        StringBuilder sb = new StringBuilder("set");
        if (c(str)) {
            strA = str.substring(2);
            kotlin.jvm.internal.i.e(strA, "substring(...)");
        } else {
            strA = vw1.a.a(str);
        }
        sb.append(strA);
        return sb.toString();
    }

    @JvmStatic
    public static final boolean c(@NotNull String name) {
        kotlin.jvm.internal.i.f(name, "name");
        if (kotlin.text.t.t(name, "is", false) && name.length() != 2) {
            char cCharAt = name.charAt(2);
            if (kotlin.jvm.internal.i.h(97, cCharAt) > 0 || kotlin.jvm.internal.i.h(cCharAt, ThreadSwitcher.WHAT_HITCH_RATE) > 0) {
                return true;
            }
        }
        return false;
    }
}
