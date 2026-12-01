package sb;

import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.HashMap;
import ke.i;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final C0186a f15794a = new C0186a();

    /* JADX INFO: renamed from: sb.a$a, reason: collision with other inner class name */
    public static final class C0186a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public static /* synthetic */ void b(int i10, int i11, String str, String str2, HashMap map) {
            C0186a c0186a = a.f15794a;
            if ((i11 & 8) != 0) {
                str2 = null;
            }
            c0186a.a(str, map, str2, i10);
        }

        @JvmStatic
        public final void a(@Nullable String str, @Nullable HashMap map, @Nullable String str2, int i10) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "175223236")) {
                iSurgeon.surgeon$dispatch("175223236", new Object[]{this, str, "AESearchExceptionEvent", Integer.valueOf(i10), str2, map});
                return;
            }
            if (str != null) {
                try {
                    if (str.length() == 0) {
                        return;
                    }
                    if (map.isEmpty()) {
                        map = new HashMap();
                        map.put("code", String.valueOf(i10));
                        if (str2 == null) {
                            str2 = CodeInputView.EMPTY_TEXT;
                        }
                        map.put("message", str2);
                    } else {
                        map.put("code", String.valueOf(i10));
                        if (str2 == null) {
                            str2 = CodeInputView.EMPTY_TEXT;
                        }
                        map.put("message", str2);
                    }
                    i.t(str, "AESearchExceptionEvent", map);
                } catch (Exception unused) {
                }
            }
        }
    }

    @JvmStatic
    public static final void a(@Nullable String str, int i10, @Nullable HashMap map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "213700412")) {
            iSurgeon.surgeon$dispatch("213700412", new Object[]{str, "AESearchExceptionEvent", Integer.valueOf(i10), null, map});
        } else {
            f15794a.a(str, map, null, i10);
        }
    }
}
