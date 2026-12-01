package com.aliexpress.adc.cache.upr.pojo;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B\u0005¢\u0006\u0002\u0010\u0002R\"\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\"\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001c\u0010\r\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0012\u001a\u00020\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Lcom/aliexpress/adc/cache/upr/pojo/PageConfig;", "Ljava/io/Serializable;", "()V", "cssList", InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, "getCssList", "()Ljava/util/List;", "setCssList", "(Ljava/util/List;)V", "moduleList", "getModuleList", "setModuleList", "pageHash", "getPageHash", "()Ljava/lang/String;", "setPageHash", "(Ljava/lang/String;)V", "version", InitSecurityBridge.BLANK_STRING, "getVersion", "()I", "setVersion", "(I)V", "Companion", "adc-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class PageConfig implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    private List<String> cssList;

    @Nullable
    private List<String> moduleList;

    @Nullable
    private String pageHash;
    private int version = 1;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/aliexpress/adc/cache/upr/pojo/PageConfig$Companion;", InitSecurityBridge.BLANK_STRING, "()V", "parserPageConfig", "Lcom/aliexpress/adc/cache/upr/pojo/PageConfig;", AHEWrapperView.DATA, "Lcom/alibaba/fastjson/JSONObject;", "adc-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nPageConfig.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PageConfig.kt\ncom/aliexpress/adc/cache/upr/pojo/PageConfig$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,45:1\n1855#2,2:46\n1855#2,2:48\n*S KotlinDebug\n*F\n+ 1 PageConfig.kt\ncom/aliexpress/adc/cache/upr/pojo/PageConfig$Companion\n*L\n19#1:46,2\n24#1:48,2\n*E\n"})
    public static final class Companion {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final PageConfig parserPageConfig(@NotNull JSONObject data) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-267905267")) {
                return (PageConfig) iSurgeon.surgeon$dispatch("-267905267", new Object[]{this, data});
            }
            i.f(data, AHEWrapperView.DATA);
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            JSONArray jSONArray = data.getJSONArray("moduleList");
            if (jSONArray != null) {
                for (Object obj : jSONArray) {
                    if (obj instanceof String) {
                        arrayList.add(obj);
                    }
                }
            }
            JSONArray jSONArray2 = data.getJSONArray("cssList");
            if (jSONArray2 != null) {
                for (Object obj2 : jSONArray2) {
                    if (obj2 instanceof String) {
                        arrayList2.add(obj2);
                    }
                }
            }
            PageConfig pageConfig = new PageConfig();
            pageConfig.setVersion(data.getIntValue("version"));
            pageConfig.setPageHash(data.getString("pageHash"));
            pageConfig.setModuleList(arrayList);
            pageConfig.setCssList(arrayList2);
            return pageConfig;
        }

        private Companion() {
        }
    }

    @Nullable
    public final List<String> getCssList() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-688829207") ? (List) iSurgeon.surgeon$dispatch("-688829207", new Object[]{this}) : this.cssList;
    }

    @Nullable
    public final List<String> getModuleList() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-471889562") ? (List) iSurgeon.surgeon$dispatch("-471889562", new Object[]{this}) : this.moduleList;
    }

    @Nullable
    public final String getPageHash() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1164700142") ? (String) iSurgeon.surgeon$dispatch("-1164700142", new Object[]{this}) : this.pageHash;
    }

    public final int getVersion() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1898113690") ? ((Integer) iSurgeon.surgeon$dispatch("1898113690", new Object[]{this})).intValue() : this.version;
    }

    public final void setCssList(@Nullable List<String> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-776921957")) {
            iSurgeon.surgeon$dispatch("-776921957", new Object[]{this, list});
        } else {
            this.cssList = list;
        }
    }

    public final void setModuleList(@Nullable List<String> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-720455642")) {
            iSurgeon.surgeon$dispatch("-720455642", new Object[]{this, list});
        } else {
            this.moduleList = list;
        }
    }

    public final void setPageHash(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1628293876")) {
            iSurgeon.surgeon$dispatch("-1628293876", new Object[]{this, str});
        } else {
            this.pageHash = str;
        }
    }

    public final void setVersion(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1235243184")) {
            iSurgeon.surgeon$dispatch("1235243184", new Object[]{this, Integer.valueOf(i)});
        } else {
            this.version = i;
        }
    }
}
