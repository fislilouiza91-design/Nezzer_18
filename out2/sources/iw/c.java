package iw;

import androidx.credentials.d1;
import aq0.a0;
import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.alibaba.aliexpresshd.home.ui.j;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import java.util.HashMap;
import java.util.Map;
import kotlin.collections.i0;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public final AHETemplateItem a;

    @NotNull
    public final JSONObject b;

    @NotNull
    public final Map<String, Object> c;
    public final boolean d;

    @NotNull
    public final String e;

    public c() {
        this(null, null, null, false, null, 511);
    }

    public static c a(c cVar, JSONObject jSONObject, int i) {
        AHETemplateItem aHETemplateItem = cVar.a;
        if ((i & 2) != 0) {
            jSONObject = cVar.b;
        }
        JSONObject jSONObject2 = jSONObject;
        Map<String, Object> map = cVar.c;
        boolean z = (i & 8) != 0 ? cVar.d : true;
        String str = cVar.e;
        cVar.getClass();
        cVar.getClass();
        cVar.getClass();
        cVar.getClass();
        cVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "271184394")) {
            return (c) iSurgeon.surgeon$dispatch("271184394", new Object[]{cVar, aHETemplateItem, jSONObject2, map, Boolean.valueOf(z), str, null, null, null, null});
        }
        i.f(jSONObject2, AHEWrapperView.DATA);
        i.f(map, "extension");
        i.f(str, "tagId");
        return new c(aHETemplateItem, jSONObject2, map, z, str);
    }

    @NotNull
    public final JSONObject b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-983644759") ? (JSONObject) iSurgeon.surgeon$dispatch("-983644759", new Object[]{this}) : this.b;
    }

    @NotNull
    public final Map<String, Object> c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-652570931") ? (Map) iSurgeon.surgeon$dispatch("-652570931", new Object[]{this}) : this.c;
    }

    @Nullable
    public final JSONObject d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "599229720")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("599229720", new Object[]{this});
        }
        return null;
    }

    @Nullable
    public final JSONObject e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1141621036")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("1141621036", new Object[]{this});
        }
        return null;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2146913022")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-2146913022", new Object[]{this, obj})).booleanValue();
        }
        if (this != obj) {
            if (obj instanceof c) {
                c cVar = (c) obj;
                if (i.a(this.a, cVar.a) && i.a(this.b, cVar.b) && i.a(this.c, cVar.c) && this.d == cVar.d && i.a(this.e, cVar.e)) {
                }
            }
            return false;
        }
        return true;
    }

    @Nullable
    public final JSONObject f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2086190931")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("-2086190931", new Object[]{this});
        }
        return null;
    }

    @Nullable
    public final JSONObject g() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1019099816")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("-1019099816", new Object[]{this});
        }
        return null;
    }

    @NotNull
    public final String h() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "451299102") ? (String) iSurgeon.surgeon$dispatch("451299102", new Object[]{this}) : this.e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [int] */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v3 */
    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2119363769")) {
            return ((Integer) iSurgeon.surgeon$dispatch("2119363769", new Object[]{this})).intValue();
        }
        AHETemplateItem aHETemplateItem = this.a;
        int iB = j.b((this.b.hashCode() + ((aHETemplateItem != null ? aHETemplateItem.hashCode() : 0) * 31)) * 31, 31, this.c);
        boolean z = this.d;
        return d1.a((iB + (z ? 1 : z)) * 31, 923521, this.e);
    }

    @Nullable
    public final AHETemplateItem i() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1623981736") ? (AHETemplateItem) iSurgeon.surgeon$dispatch("-1623981736", new Object[]{this}) : this.a;
    }

    public final boolean j() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1770209793") ? ((Boolean) iSurgeon.surgeon$dispatch("-1770209793", new Object[]{this})).booleanValue() : this.d;
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1018118037")) {
            return (String) iSurgeon.surgeon$dispatch("-1018118037", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("SearchBarSlice(templateItem=");
        sb.append(this.a);
        sb.append(", data=");
        sb.append(this.b);
        sb.append(", extension=");
        sb.append(this.c);
        sb.append(", isFromCache=");
        sb.append(this.d);
        sb.append(", tagId=");
        return a0.b(sb, this.e, ", pendingShadingEntry=null, pendingCarouselEntry=null, pendingNewStructure=null, pendingMotionUIData=null)");
    }

    public c(@Nullable AHETemplateItem aHETemplateItem, @NotNull JSONObject jSONObject, @NotNull Map map, boolean z, @NotNull String str) {
        i.f(jSONObject, AHEWrapperView.DATA);
        i.f(map, "extension");
        i.f(str, "tagId");
        this.a = aHETemplateItem;
        this.b = jSONObject;
        this.c = map;
        this.d = z;
        this.e = str;
    }

    public /* synthetic */ c(AHETemplateItem aHETemplateItem, JSONObject jSONObject, HashMap map, boolean z, String str, int i) {
        this((i & 1) != 0 ? null : aHETemplateItem, (i & 2) != 0 ? new JSONObject() : jSONObject, (i & 4) != 0 ? i0.e() : map, (i & 8) != 0 ? false : z, (i & 16) != 0 ? InitSecurityBridge.BLANK_STRING : str);
    }
}
