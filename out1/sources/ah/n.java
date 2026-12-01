package ah;

import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.HashMap;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class n {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final n f118a = new n();

    public static void a(String str, String str2, boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1149021746")) {
            iSurgeon.surgeon$dispatch("-1149021746", new Object[]{str, str2, Boolean.valueOf(z10)});
            return;
        }
        try {
            HashMap map = new HashMap();
            map.put("url", str);
            if (str2 == null) {
                str2 = CodeInputView.EMPTY_TEXT;
            }
            map.put("type", str2);
            map.put("intercepted", String.valueOf(z10));
            aj1.j.d("Page_Push", "PushUrlNotInWhiteList", map);
        } catch (Throwable th2) {
            com.aliexpress.service.utils.l.d("PushUrlSecurityUtil", th2, new Object[0]);
        }
    }

    public final boolean b(@Nullable String str, @Nullable final String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-671318242")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-671318242", new Object[]{this, str, str2})).booleanValue();
        }
        if (str != null) {
            try {
                if (str.length() != 0) {
                    final String string = kotlin.text.w.X(str).toString();
                    if (kotlin.text.t.t(string, "http", true) && !ah0.b.j(string)) {
                        final boolean zN = dh.k.n();
                        com.aliexpress.service.utils.l.j("PushUrlSecurityUtil", "push url not in white list, intercepted=" + zN + ", type=" + ((Object) str2) + ", url=" + string, new Object[0]);
                        ISurgeon iSurgeon2 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon2, "2125086774")) {
                            iSurgeon2.surgeon$dispatch("2125086774", new Object[]{this, string, str2, Boolean.valueOf(zN)});
                        } else {
                            uf.a.a(new Runnable() { // from class: ah.m
                                @Override // java.lang.Runnable
                                public final void run() {
                                    n.a(string, str2, zN);
                                }
                            });
                        }
                        if (zN) {
                            return false;
                        }
                    }
                }
            } catch (Throwable th2) {
                com.aliexpress.service.utils.l.d("PushUrlSecurityUtil", th2, new Object[0]);
            }
        }
        return true;
    }
}
