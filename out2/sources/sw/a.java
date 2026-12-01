package sw;

import android.util.Log;
import androidx.credentials.d1;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import com.aliexpress.service.config.IAppConfig;
import com.taobao.android.ultron.common.model.IDMComponent;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.r;
import kotlin.jvm.internal.i;
import kotlin.text.t;
import lt.f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import vw.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a a = new a();

    @NotNull
    public static final List<String> b = r.g(new String[]{"ae_home_searchbar", "ae_home_tabbar"});

    /* JADX INFO: renamed from: sw.a$a, reason: collision with other inner class name */
    public static final class C0201a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final JSONObject a;

        @NotNull
        public final String b;
        public final int c;
        public final int d;

        public C0201a(int i, int i2, @NotNull JSONObject jSONObject, @NotNull String str) {
            this.a = jSONObject;
            this.b = str;
            this.c = i;
            this.d = i2;
        }

        public final int a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1265801557") ? ((Integer) iSurgeon.surgeon$dispatch("-1265801557", new Object[]{this})).intValue() : this.d;
        }

        public final int b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1466099524") ? ((Integer) iSurgeon.surgeon$dispatch("1466099524", new Object[]{this})).intValue() : this.c;
        }

        @NotNull
        public final String c() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1274268469") ? (String) iSurgeon.surgeon$dispatch("1274268469", new Object[]{this}) : this.b;
        }

        @NotNull
        public final JSONObject d() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1620259660") ? (JSONObject) iSurgeon.surgeon$dispatch("1620259660", new Object[]{this}) : this.a;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1513636296")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-1513636296", new Object[]{this, obj})).booleanValue();
            }
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0201a)) {
                return false;
            }
            C0201a c0201a = (C0201a) obj;
            return i.a(this.a, c0201a.a) && i.a(this.b, c0201a.b) && this.c == c0201a.c && this.d == c0201a.d;
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-582540817") ? ((Integer) iSurgeon.surgeon$dispatch("-582540817", new Object[]{this})).intValue() : ((d1.a(this.a.hashCode() * 31, 31, this.b) + this.c) * 31) + this.d;
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1433591285")) {
                return (String) iSurgeon.surgeon$dispatch("1433591285", new Object[]{this});
            }
            StringBuilder sb = new StringBuilder("Context(pageConfig=");
            sb.append(this.a);
            sb.append(", floorBgColor=");
            sb.append(this.b);
            sb.append(", bgColorStartFloorPos=");
            sb.append(this.c);
            sb.append(", bgColorEndFloorPos=");
            return android.taobao.windvane.webview.c.a(sb, this.d, ')');
        }
    }

    public final void a(JSONObject jSONObject) {
        IAppConfig iAppConfigA;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "508801988")) {
            iSurgeon.surgeon$dispatch("508801988", new Object[]{this, jSONObject});
            return;
        }
        y51.c cVarB = y51.c.b();
        if (cVarB == null || (iAppConfigA = cVarB.a()) == null || !iAppConfigA.isDebug()) {
            return;
        }
        boolean zIsLoggable = Log.isLoggable("MockMotionOn", 2);
        boolean zIsLoggable2 = Log.isLoggable("MockMotionOff", 2);
        if (zIsLoggable && zIsLoggable2) {
            if (e.a.f()) {
                System.out.println((Object) "HomeFlowLog_New: [AtmosphereMock] both MockMotionOn & MockMotionOff set → skip mock");
                return;
            }
            return;
        }
        if (!zIsLoggable) {
            if (zIsLoggable2) {
                jSONObject.put("isEnableTranslateMotion", Boolean.FALSE);
                e eVar = e.a;
                if (eVar.f()) {
                    System.out.println((Object) "HomeFlowLog_New: [AtmosphereMock] OFF → isEnableTranslateMotion=false");
                    if (eVar.g()) {
                        eVar.a().add("[AtmosphereMock] OFF → isEnableTranslateMotion=false");
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        Boolean bool = Boolean.TRUE;
        jSONObject.put("isEnableTranslateMotion", bool);
        jSONObject.put("isMotionDarkMode", bool);
        jSONObject.put("motionTopImage", "https://ae-pic-a1.aliexpress-media.com/kf/Sddb86225bb3f40379da933dc67987f2bo.png");
        e eVar2 = e.a;
        if (eVar2.f()) {
            System.out.println((Object) "HomeFlowLog_New: [AtmosphereMock] ON → motion=true darkMode=true topImage=https://ae-pic-a1.aliexpress-media.com/kf/Sddb86225bb3f40379da933dc67987f2bo.png");
            if (eVar2.g()) {
                eVar2.a().add("[AtmosphereMock] ON → motion=true darkMode=true topImage=https://ae-pic-a1.aliexpress-media.com/kf/Sddb86225bb3f40379da933dc67987f2bo.png");
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:52:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:62:0x00ea A[SYNTHETIC] */
    public final void b(@Nullable C0201a c0201a, @Nullable List<? extends lt.d> list) {
        IDMComponent data;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-543598582")) {
            iSurgeon.surgeon$dispatch("-543598582", new Object[]{this, c0201a, list});
            return;
        }
        if (c0201a == null || list == null) {
            return;
        }
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            JSONObject fields = null;
            if (i < 0) {
                r.l();
                throw null;
            }
            lt.d dVar = (lt.d) obj;
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "716532099")) {
                iSurgeon2.surgeon$dispatch("716532099", new Object[]{a, c0201a, dVar, Integer.valueOf(i)});
            } else {
                if (dVar != null && (data = dVar.getData()) != null) {
                    fields = data.getFields();
                }
                if (fields != null) {
                    for (Map.Entry entry : c0201a.d().entrySet()) {
                        fields.put((String) entry.getKey(), entry.getValue());
                    }
                    if (c0201a.a() != -1 && i >= c0201a.b() && i <= c0201a.a()) {
                        String strB = f.b(dVar.getData());
                        if (strB == null) {
                            strB = InitSecurityBridge.BLANK_STRING;
                        }
                        List<String> list2 = b;
                        if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                            Iterator<T> it = list2.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    if (t.t(strB, (String) it.next(), false)) {
                                    }
                                } else if (fields.get("backgroundColor") == null) {
                                    fields.put("backgroundColor", c0201a.c());
                                }
                            }
                        } else if (fields.get("backgroundColor") == null) {
                            fields.put("backgroundColor", c0201a.c());
                        }
                    }
                }
            }
            i = i2;
        }
    }

    @Nullable
    public final C0201a c(@NotNull JSONObject jSONObject, @Nullable List<? extends lt.d> list) {
        JSONObject jSONObject2;
        JSONObject jSONObject3;
        JSONObject jSONObject4;
        IDMComponent data;
        JSONObject data2;
        int i = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-994498965")) {
            return (C0201a) iSurgeon.surgeon$dispatch("-994498965", new Object[]{this, jSONObject, list});
        }
        i.f(jSONObject, "rawResponse");
        if (list != null) {
            try {
                JSONObject jSONObject5 = jSONObject.getJSONObject(AHEWrapperView.DATA);
                if (jSONObject5 != null && (jSONObject2 = jSONObject5.getJSONObject("global")) != null && (jSONObject3 = jSONObject2.getJSONObject("extension")) != null && (jSONObject4 = jSONObject3.getJSONObject("ae_home_config")) != null) {
                    a(jSONObject4);
                    String string = jSONObject4.getString("backgroundFinishFloor");
                    if (string == null) {
                        string = InitSecurityBridge.BLANK_STRING;
                    }
                    String string2 = jSONObject4.getString("backgroundStartFloor");
                    if (string2 == null) {
                        string2 = InitSecurityBridge.BLANK_STRING;
                    }
                    String string3 = jSONObject4.getString("floorBackgroundColor");
                    if (string3 == null) {
                        string3 = InitSecurityBridge.BLANK_STRING;
                    }
                    int i2 = 0;
                    int i3 = -1;
                    for (Object obj : list) {
                        int i4 = i + 1;
                        if (i < 0) {
                            r.l();
                            throw null;
                        }
                        lt.d dVar = (lt.d) obj;
                        Object obj2 = (dVar == null || (data = dVar.getData()) == null || (data2 = data.getData()) == null) ? null : data2.get("spmc");
                        String str = obj2 instanceof String ? (String) obj2 : null;
                        if (str == null) {
                            str = InitSecurityBridge.BLANK_STRING;
                        }
                        if (str.length() != 0) {
                            if (string.length() > 0 && string.equalsIgnoreCase(str)) {
                                i3 = i;
                            } else if (string2.length() > 0 && string2.equalsIgnoreCase(str)) {
                                i2 = i;
                            }
                        }
                        i = i4;
                    }
                    e eVar = e.a;
                    if (eVar.f()) {
                        String str2 = "globalData = " + jSONObject3;
                        StringBuilder sb = new StringBuilder();
                        sb.append("HomeFlowLog_New");
                        sb.append(": ");
                        sb.append("globalData = " + jSONObject3);
                        System.out.println((Object) sb.toString());
                        if (eVar.g()) {
                            eVar.a().add(str2);
                        }
                    }
                    return new C0201a(i2, i3, jSONObject3, string3);
                }
            } catch (Exception unused) {
            }
        }
        return null;
    }
}
