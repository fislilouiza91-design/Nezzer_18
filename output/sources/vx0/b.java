package vx0;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.Nullable;
import za0.c;
import za0.k;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public interface b extends c {

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ a f71794a = new a();

        @JvmStatic
        @Nullable
        public final b a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-211694409") ? (b) iSurgeon.surgeon$dispatch("-211694409", new Object[]{this}) : (b) k.d(b.class);
        }
    }

    void p();
}
