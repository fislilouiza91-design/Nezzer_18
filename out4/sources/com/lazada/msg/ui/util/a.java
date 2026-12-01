package com.lazada.msg.ui.util;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.accs.connection.ConnectionServiceManager;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@SourceDebugExtension({"SMAP\nAEDefaultTrackUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AEDefaultTrackUtil.kt\ncom/lazada/msg/ui/util/AEDefaultTrackUtil\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,73:1\n1#2:74\n*E\n"})
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a a = new a();

    public static void a(String str, String str2, String str3, androidx.collection.a aVar) {
        String strA;
        String strA2 = ch0.a.a();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1393067279")) {
            iSurgeon.surgeon$dispatch("1393067279", new Object[]{"Page_IM_Custom", "error_event", strA2, str, str2, str3, aVar});
            return;
        }
        androidx.collection.a aVar2 = new androidx.collection.a(aVar.size() + 2);
        aVar2.putAll(aVar);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "156550053")) {
            strA = (String) iSurgeon2.surgeon$dispatch("156550053", new Object[]{a, strA2, str, str2, str3});
        } else {
            StringBuilder sb = new StringBuilder();
            if (strA2 == null || strA2.length() == 0) {
                strA2 = ConnectionServiceManager.TYPE_NONE;
            }
            sb.append(strA2);
            sb.append(".");
            if (str.length() == 0) {
                str = ConnectionServiceManager.TYPE_NONE;
            }
            sb.append(str);
            sb.append(".");
            if (str2.length() == 0) {
                str2 = ConnectionServiceManager.TYPE_NONE;
            }
            sb.append(str2);
            sb.append(".");
            if (str3.length() == 0) {
                str3 = ConnectionServiceManager.TYPE_NONE;
            }
            strA = gk.b.a(sb, str3, "builder.toString()");
        }
        aVar2.put("spm-cnt", strA);
        ke.i.t("Page_IM_Custom", "error_event", aVar2);
    }
}
