package gw;

import android.taobao.windvane.extra.uc.m;
import androidx.credentials.d1;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.SecExceptionCode;
import com.aliexpress.android.aehome.modules.searchBar.c;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.collections.i0;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final ArrayList a = new ArrayList();

    @NotNull
    public final AtomicBoolean b = new AtomicBoolean(false);

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final int a;

        @NotNull
        public final String b;

        @NotNull
        public final Map<String, Object> c;

        public a() {
            Map<String, Object> mapE = i0.e();
            this.a = SecExceptionCode.SEC_ERROR_LBSRISK_INVALID_PARAM;
            this.b = InitSecurityBridge.BLANK_STRING;
            this.c = mapE;
        }

        @NotNull
        public final String a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-336258885") ? (String) iSurgeon.surgeon$dispatch("-336258885", new Object[]{this}) : this.b;
        }

        @NotNull
        public final Map<String, Object> b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-215209992") ? (Map) iSurgeon.surgeon$dispatch("-215209992", new Object[]{this}) : this.c;
        }

        public final int c() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1611275400") ? ((Integer) iSurgeon.surgeon$dispatch("1611275400", new Object[]{this})).intValue() : this.a;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1522756075")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-1522756075", new Object[]{this, obj})).booleanValue();
            }
            if (this != obj) {
                if (obj instanceof a) {
                    a aVar = (a) obj;
                    if (this.a == aVar.a && i.a(this.b, aVar.b) && i.a(this.c, aVar.c)) {
                    }
                }
                return false;
            }
            return true;
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1701227572") ? ((Integer) iSurgeon.surgeon$dispatch("-1701227572", new Object[]{this})).intValue() : this.c.hashCode() + d1.a(this.a * 31, 31, this.b);
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1150878136")) {
                return (String) iSurgeon.surgeon$dispatch("1150878136", new Object[]{this});
            }
            StringBuilder sb = new StringBuilder("ExposureEvent(eventId=");
            sb.append(this.a);
            sb.append(", arg1=");
            sb.append(this.b);
            sb.append(", args=");
            return m.b(sb, this.c, ')');
        }
    }

    public final synchronized void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "90415364")) {
            iSurgeon.surgeon$dispatch("90415364", new Object[]{this});
        } else if (this.b.compareAndSet(false, true)) {
            Iterator it = this.a.iterator();
            while (it.hasNext()) {
                c.a.a((a) it.next());
            }
            this.a.clear();
        }
    }
}
