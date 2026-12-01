package com.aliexpress.adc.ssr;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.config.AdcConfigManager;
import com.aliexpress.adc.utils.j;
import com.aliexpress.android.placeorder.types.DialogData;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import kotlin.text.t;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@SourceDebugExtension({"SMAP\nStreamingSsrConfig.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StreamingSsrConfig.kt\ncom/aliexpress/adc/ssr/StreamingSsrConfig\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,111:1\n1747#2,3:112\n*S KotlinDebug\n*F\n+ 1 StreamingSsrConfig.kt\ncom/aliexpress/adc/ssr/StreamingSsrConfig\n*L\n33#1:112,3\n*E\n"})
public final class StreamingSsrConfig {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final StreamingSsrConfig a = new StreamingSsrConfig();

    @NotNull
    public static final ArrayList b;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\u0006\u0010\u000b\u001a\u00020\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\u0007\"\u0004\b\t\u0010\n¨\u0006\r"}, d2 = {"Lcom/aliexpress/adc/ssr/StreamingSsrConfig$SSRPreRenderItem;", "Ljava/io/Serializable;", DialogData.ActionBtn.ACTION_URL, InitSecurityBridge.BLANK_STRING, "type", "(Ljava/lang/String;Ljava/lang/String;)V", "getType", "()Ljava/lang/String;", "getUrl", "setUrl", "(Ljava/lang/String;)V", "isWhole", InitSecurityBridge.BLANK_STRING, "adc-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class SSRPreRenderItem implements Serializable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        private final String type;

        @NotNull
        private String url;

        public SSRPreRenderItem(@NotNull String str, @NotNull String str2) {
            i.f(str, DialogData.ActionBtn.ACTION_URL);
            i.f(str2, "type");
            this.url = str;
            this.type = str2;
        }

        @NotNull
        public final String getType() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-118156425") ? (String) iSurgeon.surgeon$dispatch("-118156425", new Object[]{this}) : this.type;
        }

        @NotNull
        public final String getUrl() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1167605768") ? (String) iSurgeon.surgeon$dispatch("1167605768", new Object[]{this}) : this.url;
        }

        public final boolean isWhole() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1730901968") ? ((Boolean) iSurgeon.surgeon$dispatch("-1730901968", new Object[]{this})).booleanValue() : i.a(this.type, "whole");
        }

        public final void setUrl(@NotNull String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1040378770")) {
                iSurgeon.surgeon$dispatch("-1040378770", new Object[]{this, str});
            } else {
                i.f(str, "<set-?>");
                this.url = str;
            }
        }
    }

    static {
        ArrayList arrayList = new ArrayList();
        b = arrayList;
        arrayList.add("https://pre-fn.aliexpress.com/fetch/.*");
        arrayList.add("https://pre-www.aliexpress.com/ssr/.*");
        arrayList.add("https://www.aliexpress.com/ssr/.+\\?.*(pha_manifest=ssr).*");
    }

    public final boolean a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1384658141") ? ((Boolean) iSurgeon.surgeon$dispatch("1384658141", new Object[]{this})).booleanValue() : AdcConfigManager.a.e("enable_add_ext_param", true);
    }

    public final boolean b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1790395341") ? ((Boolean) iSurgeon.surgeon$dispatch("-1790395341", new Object[]{this})).booleanValue() : AdcConfigManager.a.e("first_chunk_cache", true);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final boolean c(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1320927646")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1320927646", new Object[]{this, str})).booleanValue();
        }
        i.f(str, DialogData.ActionBtn.ACTION_URL);
        if (!t.l(str, ".map", false) && !t.l(str, ".js", false) && !t.l(str, ".css", false)) {
            AdcConfigManager adcConfigManager = AdcConfigManager.a;
            if (!f(str, adcConfigManager.i("streaming_ssr_black_list"))) {
                List<String> listI = adcConfigManager.i("streaming_ssr_white_list");
                ArrayList arrayList = new ArrayList();
                arrayList.addAll(listI);
                if (arrayList.isEmpty() || j.a.f()) {
                    arrayList.addAll(b);
                }
                if (f(str, arrayList)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-349004036")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-349004036", new Object[]{this})).booleanValue();
        }
        return true;
    }

    public final int e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-93213303") ? ((Integer) iSurgeon.surgeon$dispatch("-93213303", new Object[]{this})).intValue() : AdcConfigManager.a.f(86400000, "chunk_expire_time");
    }

    public final boolean f(String str, List<String> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-26584277")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-26584277", new Object[]{this, str, list})).booleanValue();
        }
        if (list.isEmpty()) {
            return false;
        }
        List<String> list2 = list;
        if ((list2 instanceof Collection) && list2.isEmpty()) {
            return false;
        }
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            if (Pattern.compile((String) it.next()).matcher(str).matches()) {
                return true;
            }
        }
        return false;
    }

    public final boolean g() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-612588003") ? ((Boolean) iSurgeon.surgeon$dispatch("-612588003", new Object[]{this})).booleanValue() : AdcConfigManager.a.e("use_mtop_for_stream_ssr", true);
    }
}
