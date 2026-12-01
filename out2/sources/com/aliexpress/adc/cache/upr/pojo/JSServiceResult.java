package com.aliexpress.adc.cache.upr.pojo;

import aa0.z0;
import android.taobao.windvane.embed.a;
import android.text.TextUtils;
import androidx.credentials.d1;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.placeorder.types.DialogData;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.countrypickerv2.CyPrCtPickerV2ResultParams;
import com.aliexpress.component.photopicker.PhotoPickerActivity;
import fq.d;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.r;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010%\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u0000 !2\u00020\u0001:\u0001!B5\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004¢\u0006\u0002\u0010\bJ\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0004HÆ\u0003J\u000f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0004HÆ\u0003J?\u0010\u0017\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u001cJ\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\u0006\u0010\u001f\u001a\u00020\u0019J\t\u0010 \u001a\u00020\u0004HÖ\u0001R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u001a\u0010\u0005\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\n\"\u0004\b\u0011\u0010\u0012¨\u0006\""}, d2 = {"Lcom/aliexpress/adc/cache/upr/pojo/JSServiceResult;", InitSecurityBridge.BLANK_STRING, "names", InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, DialogData.ActionBtn.ACTION_URL, "modulePaths", "jsContent", "(Ljava/util/List;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)V", "getJsContent", "()Ljava/lang/String;", "getModulePaths", "()Ljava/util/List;", "setModulePaths", "(Ljava/util/List;)V", "getNames", "getUrl", "setUrl", "(Ljava/lang/String;)V", "component1", "component2", "component3", "component4", "copy", "equals", InitSecurityBridge.BLANK_STRING, CyPrCtPickerV2ResultParams.TYPE_OTHER, "getDefineJsModulesMap", InitSecurityBridge.BLANK_STRING, "hashCode", InitSecurityBridge.BLANK_STRING, "isValid", "toString", "Companion", "adc-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nJSServiceResult.kt\nKotlin\n*S Kotlin\n*F\n+ 1 JSServiceResult.kt\ncom/aliexpress/adc/cache/upr/pojo/JSServiceResult\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,57:1\n1864#2,3:58\n*S KotlinDebug\n*F\n+ 1 JSServiceResult.kt\ncom/aliexpress/adc/cache/upr/pojo/JSServiceResult\n*L\n48#1:58,3\n*E\n"})
public final /* data */ class JSServiceResult {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final String NECESSARY_MODULE = "feloader";

    @Nullable
    private final String jsContent;

    @NotNull
    private List<String> modulePaths;

    @NotNull
    private final List<String> names;

    @NotNull
    private String url;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0005\u001a\u00020\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\bH\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/aliexpress/adc/cache/upr/pojo/JSServiceResult$Companion;", InitSecurityBridge.BLANK_STRING, "()V", "NECESSARY_MODULE", InitSecurityBridge.BLANK_STRING, "isValid", InitSecurityBridge.BLANK_STRING, PhotoPickerActivity.PHOTO_PICKER_LIST, InitSecurityBridge.BLANK_STRING, "adc-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nJSServiceResult.kt\nKotlin\n*S Kotlin\n*F\n+ 1 JSServiceResult.kt\ncom/aliexpress/adc/cache/upr/pojo/JSServiceResult$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,57:1\n1855#2,2:58\n*S KotlinDebug\n*F\n+ 1 JSServiceResult.kt\ncom/aliexpress/adc/cache/upr/pojo/JSServiceResult$Companion\n*L\n28#1:58,2\n*E\n"})
    public static final class Companion {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final boolean isValid(@NotNull List<String> list) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "931145392")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("931145392", new Object[]{this, list})).booleanValue();
            }
            i.f(list, PhotoPickerActivity.PHOTO_PICKER_LIST);
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (w.u((String) it.next(), JSServiceResult.NECESSARY_MODULE, false)) {
                    return true;
                }
            }
            return false;
        }

        private Companion() {
        }
    }

    public JSServiceResult(@NotNull List<String> list, @NotNull String str, @NotNull List<String> list2, @Nullable String str2) {
        i.f(list, "names");
        i.f(str, DialogData.ActionBtn.ACTION_URL);
        i.f(list2, "modulePaths");
        this.names = list;
        this.url = str;
        this.modulePaths = list2;
        this.jsContent = str2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ JSServiceResult copy$default(JSServiceResult jSServiceResult, List list, String str, List list2, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            list = jSServiceResult.names;
        }
        if ((i & 2) != 0) {
            str = jSServiceResult.url;
        }
        if ((i & 4) != 0) {
            list2 = jSServiceResult.modulePaths;
        }
        if ((i & 8) != 0) {
            str2 = jSServiceResult.jsContent;
        }
        return jSServiceResult.copy(list, str, list2, str2);
    }

    @JvmStatic
    public static final boolean isValid(@NotNull List<String> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "405178920") ? ((Boolean) iSurgeon.surgeon$dispatch("405178920", new Object[]{list})).booleanValue() : INSTANCE.isValid(list);
    }

    @NotNull
    public final List<String> component1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1979483658") ? (List) iSurgeon.surgeon$dispatch("-1979483658", new Object[]{this}) : this.names;
    }

    @NotNull
    public final String component2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "914711056") ? (String) iSurgeon.surgeon$dispatch("914711056", new Object[]{this}) : this.url;
    }

    @NotNull
    public final List<String> component3() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "626539896") ? (List) iSurgeon.surgeon$dispatch("626539896", new Object[]{this}) : this.modulePaths;
    }

    @Nullable
    public final String component4() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1337412882") ? (String) iSurgeon.surgeon$dispatch("1337412882", new Object[]{this}) : this.jsContent;
    }

    @NotNull
    public final JSServiceResult copy(@NotNull List<String> names, @NotNull String url, @NotNull List<String> modulePaths, @Nullable String jsContent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2035057014")) {
            return (JSServiceResult) iSurgeon.surgeon$dispatch("2035057014", new Object[]{this, names, url, modulePaths, jsContent});
        }
        i.f(names, "names");
        i.f(url, DialogData.ActionBtn.ACTION_URL);
        i.f(modulePaths, "modulePaths");
        return new JSServiceResult(names, url, modulePaths, jsContent);
    }

    public boolean equals(@Nullable Object other) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-622800442")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-622800442", new Object[]{this, other})).booleanValue();
        }
        if (this == other) {
            return true;
        }
        if (!(other instanceof JSServiceResult)) {
            return false;
        }
        JSServiceResult jSServiceResult = (JSServiceResult) other;
        return i.a(this.names, jSServiceResult.names) && i.a(this.url, jSServiceResult.url) && i.a(this.modulePaths, jSServiceResult.modulePaths) && i.a(this.jsContent, jSServiceResult.jsContent);
    }

    @NotNull
    public final Map<String, String> getDefineJsModulesMap() {
        int i = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-183592725")) {
            return (Map) iSurgeon.surgeon$dispatch("-183592725", new Object[]{this});
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (this.modulePaths.size() == this.names.size()) {
            for (Object obj : this.modulePaths) {
                int i2 = i + 1;
                if (i < 0) {
                    r.l();
                    throw null;
                }
                linkedHashMap.put(this.names.get(i), (String) obj);
                i = i2;
            }
        }
        return linkedHashMap;
    }

    @Nullable
    public final String getJsContent() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "344120053") ? (String) iSurgeon.surgeon$dispatch("344120053", new Object[]{this}) : this.jsContent;
    }

    @NotNull
    public final List<String> getModulePaths() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "929410510") ? (List) iSurgeon.surgeon$dispatch("929410510", new Object[]{this}) : this.modulePaths;
    }

    @NotNull
    public final List<String> getNames() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-575980236") ? (List) iSurgeon.surgeon$dispatch("-575980236", new Object[]{this}) : this.names;
    }

    @NotNull
    public final String getUrl() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-885771404") ? (String) iSurgeon.surgeon$dispatch("-885771404", new Object[]{this}) : this.url;
    }

    public int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1746595459")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1746595459", new Object[]{this})).intValue();
        }
        int iB = a.b(d1.a(this.names.hashCode() * 31, 31, this.url), 31, this.modulePaths);
        String str = this.jsContent;
        return iB + (str != null ? str.hashCode() : 0);
    }

    public final void setModulePaths(@NotNull List<String> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1982263894")) {
            iSurgeon.surgeon$dispatch("1982263894", new Object[]{this, list});
        } else {
            i.f(list, "<set-?>");
            this.modulePaths = list;
        }
    }

    public final void setUrl(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-270561662")) {
            iSurgeon.surgeon$dispatch("-270561662", new Object[]{this, str});
        } else {
            i.f(str, "<set-?>");
            this.url = str;
        }
    }

    @NotNull
    public String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1015268313")) {
            return (String) iSurgeon.surgeon$dispatch("-1015268313", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("JSServiceResult(names=");
        sb.append(this.names);
        sb.append(", url=");
        sb.append(this.url);
        sb.append(", modulePaths=");
        sb.append(this.modulePaths);
        sb.append(", jsContent=");
        return z0.b(sb, this.jsContent, ')');
    }

    public final boolean isValid() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1128710967")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1128710967", new Object[]{this})).booleanValue();
        }
        return (TextUtils.isEmpty(this.jsContent) || this.modulePaths.isEmpty() || !d.b(this.jsContent)) ? false : true;
    }

    public /* synthetic */ JSServiceResult(List list, String str, List list2, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, str, list2, (i & 8) != 0 ? null : str2);
    }
}
