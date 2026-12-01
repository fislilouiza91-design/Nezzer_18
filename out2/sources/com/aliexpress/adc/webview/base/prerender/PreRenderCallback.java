package com.aliexpress.adc.webview.base.prerender;

import bs.c;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.adapter.prerender.f;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public interface PreRenderCallback {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/aliexpress/adc/webview/base/prerender/PreRenderCallback$RenderRequestType;", InitSecurityBridge.BLANK_STRING, "(Ljava/lang/String;I)V", "TYPE_ALREADY_IN_TASK", "TYPE_REQ_INIT_WEBVIEW_ERROR", "TYPE_REQUEST_SUCCESS", "EXCEED_MAX_SIZE", "adc-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public enum RenderRequestType {
        TYPE_ALREADY_IN_TASK,
        TYPE_REQ_INIT_WEBVIEW_ERROR,
        TYPE_REQUEST_SUCCESS,
        EXCEED_MAX_SIZE
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/aliexpress/adc/webview/base/prerender/PreRenderCallback$RenderStatusType;", InitSecurityBridge.BLANK_STRING, "(Ljava/lang/String;I)V", "TYPE_NOT_READY", "TYPE_HIT", "TYPE_MISS", "TYPE_EXPIRE", "TYPE_SRC_NOT_EQUAL", "TYPE_REQUEST_ERROR", "adc-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public enum RenderStatusType {
        TYPE_NOT_READY,
        TYPE_HIT,
        TYPE_MISS,
        TYPE_EXPIRE,
        TYPE_SRC_NOT_EQUAL,
        TYPE_REQUEST_ERROR
    }

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public static void a(@NotNull f.b bVar, @NotNull RenderStatusType renderStatusType, @Nullable HashMap map) {
            String str;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-646575724")) {
                iSurgeon.surgeon$dispatch("-646575724", new Object[]{bVar, renderStatusType, map});
                return;
            }
            i.f(renderStatusType, "type");
            if (renderStatusType == RenderStatusType.TYPE_HIT) {
                bVar.g(map);
                return;
            }
            if (map == null || (str = (String) map.get("reason")) == null) {
                str = InitSecurityBridge.BLANK_STRING;
            }
            bVar.f(str, renderStatusType);
        }

        public static void b(@NotNull f.b bVar, @NotNull String str, @NotNull RenderStatusType renderStatusType) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1636421613")) {
                iSurgeon.surgeon$dispatch("1636421613", new Object[]{bVar, str, renderStatusType});
            } else {
                i.f(renderStatusType, "errorType");
            }
        }

        public static void c(@NotNull f.b bVar, @NotNull RenderRequestType renderRequestType, @Nullable HashMap map) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-257591806")) {
                iSurgeon.surgeon$dispatch("-257591806", new Object[]{bVar, renderRequestType, map});
                return;
            }
            i.f(renderRequestType, "type");
            if (renderRequestType == RenderRequestType.EXCEED_MAX_SIZE || renderRequestType == RenderRequestType.TYPE_ALREADY_IN_TASK) {
                bVar.h(renderRequestType.toString(), map);
            } else if (renderRequestType == RenderRequestType.TYPE_REQ_INIT_WEBVIEW_ERROR) {
                bVar.b(RenderStatusType.TYPE_REQUEST_ERROR, map);
            }
        }

        public static boolean d(@NotNull f.b bVar, @NotNull String str, @NotNull RenderStatusType renderStatusType) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1630527640")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("1630527640", new Object[]{bVar, str, renderStatusType})).booleanValue();
            }
            i.f(renderStatusType, "type");
            return false;
        }
    }

    boolean a(@NotNull String str, @NotNull RenderStatusType renderStatusType);

    void b(@NotNull RenderStatusType renderStatusType, @Nullable HashMap map);

    void c(long j);

    void d(@NotNull c cVar);

    void e(@NotNull RenderRequestType renderRequestType, @Nullable HashMap map);
}
