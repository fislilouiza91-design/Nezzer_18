package com.lazada.msg.ui.util;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.view.im.ImConversationListContainerFragment;
import com.taobao.message.kit.ConfigManager;
import com.taobao.message.kit.provider.UTTrackProvider;
import java.util.Map;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@SourceDebugExtension({"SMAP\nIMTrackUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IMTrackUtil.kt\ncom/lazada/msg/ui/util/IMTrackUtil\n+ 2 Context.kt\ncom/lazada/msg/ui/util/ContextKt\n*L\n1#1,242:1\n16#2,8:243\n*S KotlinDebug\n*F\n+ 1 IMTrackUtil.kt\ncom/lazada/msg/ui/util/IMTrackUtil\n*L\n129#1:243,8\n*E\n"})
public final class r {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @JvmStatic
    @JvmOverloads
    public static final void a(@NotNull String str, @NotNull String str2, @NotNull String str3, @Nullable String str4, @Nullable String str5, @Nullable Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1976047790")) {
            iSurgeon.surgeon$dispatch("1976047790", new Object[]{str, str2, str3, str4, str5, map});
            return;
        }
        UTTrackProvider utTrackProvider = ConfigManager.getInstance().getUtTrackProvider();
        if (utTrackProvider != null) {
            utTrackProvider.commitEventV2(str, str2, str3, str4, str5, map);
        }
    }

    public static /* synthetic */ void b(String str, String str2, String str3, String str4, String str5, androidx.collection.a aVar, int i) {
        if ((i & 16) != 0) {
            str5 = null;
        }
        if ((i & 32) != 0) {
            aVar = null;
        }
        a(str, str2, str3, str4, str5, aVar);
    }

    @JvmStatic
    @JvmOverloads
    public static final void c(@NotNull String str, @NotNull String str2, @NotNull String str3, @Nullable String str4, @Nullable String str5, @Nullable Map<String, String> map, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1703901005")) {
            iSurgeon.surgeon$dispatch("1703901005", new Object[]{str, str2, str3, str4, str5, map, Boolean.valueOf(z)});
            return;
        }
        if (z && !kotlin.text.t.t(str2, str, false)) {
            str2 = ah1.e.a('_', str, str2);
        }
        String str6 = str2;
        UTTrackProvider utTrackProvider = ConfigManager.getInstance().getUtTrackProvider();
        if (utTrackProvider != null) {
            utTrackProvider.commitExposureEventV2(str, str6, str3, str4, str5, map);
        }
    }

    public static /* synthetic */ void d(String str, String str2, String str3, String str4, String str5, Map map, int i) {
        if ((i & 8) != 0) {
            str4 = null;
        }
        if ((i & 16) != 0) {
            str5 = null;
        }
        if ((i & 32) != 0) {
            map = null;
        }
        c(str, str2, str3, str4, str5, map, true);
    }

    @JvmStatic
    @JvmOverloads
    public static final void e(@NotNull String str, @NotNull String str2, @NotNull String str3, @Nullable String str4, @Nullable String str5, @Nullable Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "848141801")) {
            iSurgeon.surgeon$dispatch("848141801", new Object[]{str, str2, str3, str4, str5, map});
            return;
        }
        UTTrackProvider utTrackProvider = ConfigManager.getInstance().getUtTrackProvider();
        if (utTrackProvider != null) {
            utTrackProvider.onUserClickV2(str, str2, str3, str4, str5, map);
        }
    }

    public static void f(ImConversationListContainerFragment imConversationListContainerFragment, String str, Map map, int i) {
        if ((i & 16) != 0) {
            map = null;
        }
        Map map2 = map;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-452142106")) {
            iSurgeon.surgeon$dispatch("-452142106", new Object[]{imConversationListContainerFragment, str, null, null, map2});
            return;
        }
        kotlin.jvm.internal.i.f(imConversationListContainerFragment, "pageTrack");
        UTTrackProvider utTrackProvider = ConfigManager.getInstance().getUtTrackProvider();
        if (utTrackProvider != null) {
            utTrackProvider.onUserClickV2(imConversationListContainerFragment.getPage(), str, imConversationListContainerFragment.getSPM_B(), (String) null, (String) null, map2);
        }
    }

    public static /* synthetic */ void g(String str, String str2, String str3, String str4, String str5, androidx.collection.a aVar, int i) {
        if ((i & 8) != 0) {
            str4 = null;
        }
        if ((i & 16) != 0) {
            str5 = null;
        }
        if ((i & 32) != 0) {
            aVar = null;
        }
        e(str, str2, str3, str4, str5, aVar);
    }
}
