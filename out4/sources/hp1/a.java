package hp1;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.inter.service.model.pdo.MessageDO;
import ip1.c;
import ip1.d;
import ip1.e;
import ip1.f;
import ip1.g;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static MessageDO a(@NonNull String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1220846717")) {
            return (MessageDO) iSurgeon.surgeon$dispatch("1220846717", new Object[]{str, str2, null, null});
        }
        ip1.b bVar = new ip1.b();
        ((ip1.b) bVar.g(str).b()).c(null);
        if (str2 != null) {
            bVar.f(str2);
        }
        return bVar.a();
    }

    public static MessageDO b(int i, int i2, @NonNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-664690114") ? (MessageDO) iSurgeon.surgeon$dispatch("-664690114", new Object[]{str, Integer.valueOf(i), Integer.valueOf(i2), null, null}) : ((c) ((c) new c().g(str).h(i).f(i2).b()).c(null)).a();
    }

    public static MessageDO c(String str, String str2, String str3, String str4, String str5, String str6) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-705444221")) {
            return (MessageDO) iSurgeon.surgeon$dispatch("-705444221", new Object[]{str, str2, str3, str4, str5, str6, null, null});
        }
        d dVar = new d();
        ((d) dVar.b()).c(null);
        if (str != null) {
            dVar.k(str);
        }
        if (str2 != null) {
            dVar.g(str2);
        }
        if (str3 != null) {
            dVar.j(str3);
        }
        if (str4 != null) {
            dVar.i(str4);
        }
        if (str5 != null) {
            dVar.h(str5);
        }
        if (str6 != null) {
            dVar.f(str6);
        }
        return dVar.a();
    }

    public static MessageDO d(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-321067390")) {
            return (MessageDO) iSurgeon.surgeon$dispatch("-321067390", new Object[]{str, str2, null, null, str3, str4, null, str5, str6, null, null});
        }
        e eVar = new e();
        ((e) eVar.b()).c(null);
        if (str != null) {
            eVar.k(str);
        }
        if (str2 != null) {
            eVar.i(str2);
        }
        if (str3 != null) {
            eVar.g(str3);
        }
        if (str4 != null) {
            eVar.h(str4);
        }
        if (str5 != null) {
            eVar.f(str5);
        }
        if (!TextUtils.isEmpty(str6)) {
            eVar.j(str6);
        }
        return eVar.a();
    }

    public static MessageDO e(@NonNull String str, String str2, HashMap map) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1375326422") ? (MessageDO) iSurgeon.surgeon$dispatch("1375326422", new Object[]{str, str2, null, map}) : ((f) ((f) new f().f(str, str2).b()).c(map)).a();
    }

    public static MessageDO f(@NonNull String str, @NonNull String str2, int i, int i2, int i3) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "768802093") ? (MessageDO) iSurgeon.surgeon$dispatch("768802093", new Object[]{str, str2, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), null, null}) : ((g) ((g) new g().i(str).h(str2).j(i).g(i2).f(i3).b()).c(null)).a();
    }
}
