package c51;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.widget.service.constant.WidgetConstant;
import com.aliexpress.module.widget.service.track.WidgetTrackConstant;
import java.util.HashMap;
import java.util.HashSet;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class p {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final HashSet<String> f6424a;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @Nullable
        public final String f6425a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        public final String f6426b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @Nullable
        public final String f6427c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @Nullable
        public final String f6428d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @Nullable
        public final String f6429e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @Nullable
        public final String f6430f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @Nullable
        public final String f6431g;

        public a() {
            this("", "", "", "");
        }

        @Nullable
        public final String a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-517879260") ? (String) iSurgeon.surgeon$dispatch("-517879260", new Object[]{this}) : this.f6427c;
        }

        @Nullable
        public final String b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-611768743") ? (String) iSurgeon.surgeon$dispatch("-611768743", new Object[]{this}) : this.f6429e;
        }

        @Nullable
        public final String c() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-2141858311") ? (String) iSurgeon.surgeon$dispatch("-2141858311", new Object[]{this}) : this.f6431g;
        }

        @Nullable
        public final String d() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-633308250") ? (String) iSurgeon.surgeon$dispatch("-633308250", new Object[]{this}) : this.f6430f;
        }

        @Nullable
        public final String e() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "2038982943") ? (String) iSurgeon.surgeon$dispatch("2038982943", new Object[]{this}) : this.f6425a;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-250601195")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-250601195", new Object[]{this, obj})).booleanValue();
            }
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return kotlin.jvm.internal.i.a(this.f6425a, aVar.f6425a) && kotlin.jvm.internal.i.a(this.f6426b, aVar.f6426b) && kotlin.jvm.internal.i.a(this.f6427c, aVar.f6427c) && kotlin.jvm.internal.i.a(this.f6428d, aVar.f6428d) && kotlin.jvm.internal.i.a(this.f6429e, aVar.f6429e) && kotlin.jvm.internal.i.a(this.f6430f, aVar.f6430f) && kotlin.jvm.internal.i.a(this.f6431g, aVar.f6431g);
        }

        @Nullable
        public final String f() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1028404303") ? (String) iSurgeon.surgeon$dispatch("1028404303", new Object[]{this}) : this.f6426b;
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1558372044")) {
                return ((Integer) iSurgeon.surgeon$dispatch("1558372044", new Object[]{this})).intValue();
            }
            String str = this.f6425a;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.f6426b;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.f6427c;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.f6428d;
            int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.f6429e;
            int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
            String str6 = this.f6430f;
            int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
            String str7 = this.f6431g;
            return iHashCode6 + (str7 != null ? str7.hashCode() : 0);
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1932973752")) {
                return (String) iSurgeon.surgeon$dispatch("1932973752", new Object[]{this});
            }
            return "WidgetTrackInfo(widgetId=" + ((Object) this.f6425a) + ", widgetName=" + ((Object) this.f6426b) + ", bizId=" + ((Object) this.f6427c) + ", bizVersion=" + ((Object) this.f6428d) + ", channel=" + ((Object) this.f6429e) + ", extra=" + ((Object) this.f6430f) + ", errorMsg=" + ((Object) this.f6431g) + ')';
        }

        public a(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4) {
            this.f6425a = str;
            this.f6426b = "";
            this.f6427c = str2;
            this.f6428d = "";
            this.f6429e = str3;
            this.f6430f = "";
            this.f6431g = str4;
        }
    }

    static {
        HashSet<String> hashSet = new HashSet<>();
        hashSet.add("AEWVWidgetJSBridge_isRequestPinAppWidgetSupported");
        hashSet.add("AEWVWidgetJSBridge_installWidget");
        hashSet.add(WidgetTrackConstant.WIDGET_INSTALL_EVENT);
        f6424a = hashSet;
    }

    @JvmStatic
    public static final void a(@NotNull a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1239238207")) {
            iSurgeon.surgeon$dispatch("1239238207", new Object[]{"AE_Widget_Install_Error", aVar});
            return;
        }
        Boolean bool = Boolean.FALSE;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "2006223534")) {
            iSurgeon2.surgeon$dispatch("2006223534", new Object[]{"AE_Widget_Install_Error", aVar, bool});
            return;
        }
        e51.d.a("WidgetTrackManager", kotlin.jvm.internal.i.l("AE_Widget_Install_Error", "trackEvent2 eventName:"));
        try {
            HashMap map = new HashMap();
            map.put("user_growth_scene", WidgetConstant.WIDGET);
            if (aVar.e() != null) {
                map.put(WidgetConstant.WIDGET_ID, aVar.e());
            }
            if (aVar.f() != null) {
                map.put("widgetName", aVar.f());
            }
            if (aVar.a() != null) {
                map.put(WidgetConstant.BIZ_ID, aVar.a());
            }
            map.put("user_growth_scene", WidgetConstant.WIDGET);
            if (aVar.b() != null) {
                map.put(WidgetConstant.CHANNEL, aVar.b());
            }
            if (aVar.d() != null) {
                map.put(WidgetConstant.EXTRA, aVar.d());
            }
            if (aVar.c() != null) {
                map.put("errorMsg", aVar.c());
            }
            if (bool.equals(Boolean.TRUE)) {
                map.put(WidgetTrackConstant.SINGLE_OS_EVENT_PARAMS, kotlin.jvm.internal.i.l("AE_Widget_Install_Error", "Android_"));
            }
            if (f6424a.contains("AE_Widget_Install_Error")) {
                aj1.j.i(WidgetTrackConstant.PAGE_NAME, "AE_Widget_Install_Error", map);
            } else {
                aj1.j.d(WidgetTrackConstant.PAGE_NAME, "AE_Widget_Install_Error", map);
            }
        } catch (Throwable th2) {
            HashMap map2 = new HashMap();
            String message = th2.getMessage();
            if (message == null) {
                message = "";
            }
            map2.put("errorMsg", message);
            aj1.j.g("WidgetTrackManager_trackEvent", map2);
            com.aliexpress.service.utils.l.c("WidgetTrackManager", "WidgetTrackManager", kotlin.jvm.internal.i.l(th2, "trackEvent error:"));
        }
    }

    @JvmStatic
    public static final void b(@NotNull String str, @Nullable HashMap<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-681776461")) {
            iSurgeon.surgeon$dispatch("-681776461", new Object[]{str, map});
            return;
        }
        e51.d.a("WidgetTrackManager", kotlin.jvm.internal.i.l(str, "trackEvent1 eventName:"));
        try {
            if (WidgetTrackConstant.WIDGET_ERROR_EVENT.equals(str)) {
                aj1.j.f(WidgetTrackConstant.PAGE_NAME, str, map);
            } else {
                aj1.j.d(WidgetTrackConstant.PAGE_NAME, str, map);
            }
            aj1.j.i(WidgetTrackConstant.PAGE_NAME, str, map);
        } catch (Throwable th2) {
            HashMap map2 = new HashMap();
            String message = th2.getMessage();
            if (message == null) {
                message = "";
            }
            map2.put("errorMsg", message);
            aj1.j.g("WidgetTrackManager_trackEvent", map2);
            com.aliexpress.service.utils.l.c("WidgetTrackManager", "WidgetTrackManager", kotlin.jvm.internal.i.l(th2, "trackEvent error:"));
        }
    }

    @JvmStatic
    public static final void c(@NotNull String str, @Nullable HashMap<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-588997300")) {
            iSurgeon.surgeon$dispatch("-588997300", new Object[]{str, map});
            return;
        }
        e51.d.a("WidgetTrackManager", kotlin.jvm.internal.i.l(str, "trackUserClickEvent1 eventName:"));
        try {
            aj1.j.b(WidgetTrackConstant.PAGE_NAME, str, "", map);
        } catch (Throwable th2) {
            HashMap map2 = new HashMap();
            String message = th2.getMessage();
            map2.put("errorMsg", message != null ? message : "");
            aj1.j.g("WidgetTrackManager_trackUserClickEvent", map2);
            com.aliexpress.service.utils.l.c("WidgetTrackManager", "WidgetTrackManager", kotlin.jvm.internal.i.l(th2, "trackUserClickEvent error:"));
        }
    }
}
