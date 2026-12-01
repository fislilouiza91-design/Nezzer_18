package v7;

import android.app.Application;
import android.content.Context;
import android.graphics.Typeface;
import com.alibaba.aliexpress.aeui.iconfont.AEFontType;
import com.alibaba.global.verifysdk.widget.CodeInputView;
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
    public static final c f16651a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final g f16652b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C0216a f16653c = new C0216a();

    /* JADX INFO: renamed from: v7.a$a, reason: collision with other inner class name */
    public static final class C0216a {
        @JvmStatic
        @NotNull
        public static String a() {
            c cVar = a.f16651a;
            u7.b bVar = cVar.f16439b;
            if (bVar != null) {
                return bVar.i();
            }
            for (u7.b bVar2 : cVar.f16438a) {
                if (bVar2.r()) {
                    return bVar2.i();
                }
            }
            return CodeInputView.EMPTY_TEXT;
        }

        @JvmStatic
        @Nullable
        public static Typeface b(int i10, @NotNull Context context) {
            i.g(context, "context");
            return a.f16651a.c(context, i10, AEFontType.FONT_FAMILY_REGULAR);
        }

        @JvmStatic
        @Nullable
        public static Typeface c(@NotNull Context context) {
            i.g(context, "context");
            return a.f16651a.c(context, 0, AEFontType.FONT_FAMILY_REGULAR);
        }

        @JvmStatic
        @Nullable
        public static Typeface d(@NotNull Context context, int i10, @NotNull String str) {
            i.g(context, "context");
            i.g(str, "fontType");
            return a.f16651a.c(context, i10, str);
        }

        @JvmStatic
        public static void e(@Nullable Application application) {
            g gVar = a.f16652b;
            if (application == null) {
                gVar.getClass();
                return;
            }
            if (gVar.f16445a) {
                return;
            }
            gVar.f16446b = application;
            gVar.f16448d.d();
            gVar.a(false);
            EventCenter.b().e(gVar, new EventType[]{EventType.build("APP_SETTING_CHANGE", 400)});
            gVar.f16445a = true;
        }
    }

    static {
        c cVar = new c();
        f16651a = cVar;
        f16652b = new g(cVar);
    }
}
