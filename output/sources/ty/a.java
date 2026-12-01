package ty;

import android.taobao.windvane.extra.uc.m;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Map;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public abstract class a {

    /* JADX INFO: renamed from: ty.a$a, reason: collision with other inner class name */
    public static final class C0972a extends a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public static final C0972a f70119a = new C0972a();
    }

    public static final class b extends a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final Map<String, String> f70120a;

        public b(@NotNull Map<String, String> map) {
            this.f70120a = map;
        }

        @NotNull
        public final Map<String, String> a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1346258898") ? (Map) iSurgeon.surgeon$dispatch("1346258898", new Object[]{this}) : this.f70120a;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1013264978")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("1013264978", new Object[]{this, obj})).booleanValue();
            }
            if (this == obj) {
                return true;
            }
            return (obj instanceof b) && i.a(this.f70120a, ((b) obj).f70120a);
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "695470601") ? ((Integer) iSurgeon.surgeon$dispatch("695470601", new Object[]{this})).intValue() : this.f70120a.hashCode();
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1836847845") ? (String) iSurgeon.surgeon$dispatch("-1836847845", new Object[]{this}) : m.b(new StringBuilder("PageRefreshResult(params="), this.f70120a, ')');
        }
    }
}
