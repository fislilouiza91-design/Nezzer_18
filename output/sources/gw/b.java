package gw;

import android.taobao.windvane.extra.uc.m;
import androidx.credentials.d1;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.SecExceptionCode;
import com.aliexpress.android.aehome.modules.searchBar.c;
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

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final ArrayList f54015a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final AtomicBoolean f54016b = new AtomicBoolean(false);

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f54017a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public final String f54018b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        public final Map<String, Object> f54019c;

        public a() {
            Map<String, Object> mapE = i0.e();
            this.f54017a = SecExceptionCode.SEC_ERROR_LBSRISK_INVALID_PARAM;
            this.f54018b = "";
            this.f54019c = mapE;
        }

        @NotNull
        public final String a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-336258885") ? (String) iSurgeon.surgeon$dispatch("-336258885", new Object[]{this}) : this.f54018b;
        }

        @NotNull
        public final Map<String, Object> b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-215209992") ? (Map) iSurgeon.surgeon$dispatch("-215209992", new Object[]{this}) : this.f54019c;
        }

        public final int c() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1611275400") ? ((Integer) iSurgeon.surgeon$dispatch("1611275400", new Object[]{this})).intValue() : this.f54017a;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1522756075")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-1522756075", new Object[]{this, obj})).booleanValue();
            }
            if (this != obj) {
                if (obj instanceof a) {
                    a aVar = (a) obj;
                    if (this.f54017a == aVar.f54017a && i.a(this.f54018b, aVar.f54018b) && i.a(this.f54019c, aVar.f54019c)) {
                    }
                }
                return false;
            }
            return true;
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1701227572") ? ((Integer) iSurgeon.surgeon$dispatch("-1701227572", new Object[]{this})).intValue() : this.f54019c.hashCode() + d1.a(this.f54017a * 31, 31, this.f54018b);
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1150878136")) {
                return (String) iSurgeon.surgeon$dispatch("1150878136", new Object[]{this});
            }
            StringBuilder sb2 = new StringBuilder("ExposureEvent(eventId=");
            sb2.append(this.f54017a);
            sb2.append(", arg1=");
            sb2.append(this.f54018b);
            sb2.append(", args=");
            return m.b(sb2, this.f54019c, ')');
        }
    }

    public final synchronized void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "90415364")) {
            iSurgeon.surgeon$dispatch("90415364", new Object[]{this});
        } else if (this.f54016b.compareAndSet(false, true)) {
            Iterator it = this.f54015a.iterator();
            while (it.hasNext()) {
                c.f17832a.a((a) it.next());
            }
            this.f54015a.clear();
        }
    }
}
