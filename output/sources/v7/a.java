package v7;

import android.app.Application;
import android.content.Context;
import android.graphics.Typeface;
import com.alibaba.aliexpress.aeui.iconfont.AEFontType;
import com.aliexpress.service.eventcenter.EventCenter;
import com.aliexpress.service.eventcenter.EventType;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import u7.c;
import u7.g;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f71343a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final g f71344b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C1013a f71345c = new C1013a();

    /* JADX INFO: renamed from: v7.a$a, reason: collision with other inner class name */
    public static final class C1013a {
        @JvmStatic
        @NotNull
        public static String a() {
            c cVar = a.f71343a;
            u7.b bVar = cVar.f70424b;
            if (bVar != null) {
                return bVar.i();
            }
            for (u7.b bVar2 : cVar.f70423a) {
                if (bVar2.r()) {
                    return bVar2.i();
                }
            }
            return "";
        }

        @JvmStatic
        @Nullable
        public static Typeface b(int i12, @NotNull Context context) {
            i.g(context, "context");
            return a.f71343a.c(context, i12, AEFontType.FONT_FAMILY_REGULAR);
        }

        @JvmStatic
        @Nullable
        public static Typeface c(@NotNull Context context) {
            i.g(context, "context");
            return a.f71343a.c(context, 0, AEFontType.FONT_FAMILY_REGULAR);
        }

        @JvmStatic
        @Nullable
        public static Typeface d(@NotNull Context context, int i12, @NotNull String fontType) {
            i.g(context, "context");
            i.g(fontType, "fontType");
            return a.f71343a.c(context, i12, fontType);
        }

        @JvmStatic
        public static void e(@Nullable Application application) {
            g gVar = a.f71344b;
            if (application == null) {
                gVar.getClass();
                return;
            }
            if (gVar.f70430a) {
                return;
            }
            gVar.f70431b = application;
            gVar.f70433d.d();
            gVar.a(false);
            EventCenter.b().e(gVar, EventType.build("APP_SETTING_CHANGE", 400));
            gVar.f70430a = true;
        }
    }

    static {
        c cVar = new c();
        f71343a = cVar;
        f71344b = new g(cVar);
    }
}
