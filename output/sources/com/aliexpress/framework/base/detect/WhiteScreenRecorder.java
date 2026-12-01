package com.aliexpress.framework.base.detect;

import aq0.a0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import hs.b;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class WhiteScreenRecorder {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CopyOnWriteArrayList<String> f27494a = new CopyOnWriteArrayList<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ConcurrentHashMap<String, String> f27495b = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final CopyOnWriteArrayList<a> f27496c = new CopyOnWriteArrayList<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public b.a f27497d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public tq0.b.a f27498e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Boolean f27499f;

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/aliexpress/framework/base/detect/WhiteScreenRecorder$RequestStage;", "", "type", "", "(Ljava/lang/String;II)V", "getType", "()I", "STAGE_START", "STAGE_SUCCESS", "STAGE_FAILED", "ae-kernel_release"}, k = 1, mv = {1, 4, 2})
    public enum RequestStage {
        STAGE_START(1),
        STAGE_SUCCESS(2),
        STAGE_FAILED(3);

        private final int type;

        RequestStage(int i12) {
            this.type = i12;
        }

        public final int getType() {
            return this.type;
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\b\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/aliexpress/framework/base/detect/WhiteScreenRecorder$WhiteScreenErrorType;", "", "type", "", "(Ljava/lang/String;II)V", "getType", "()I", "TYPE_CONTAINER", "TYPE_NO_NETWORK", "TYPE_REQUEST", "TYPE_BUSINESS", "ae-kernel_release"}, k = 1, mv = {1, 4, 2})
    public enum WhiteScreenErrorType {
        TYPE_CONTAINER(1),
        TYPE_NO_NETWORK(2),
        TYPE_REQUEST(3),
        TYPE_BUSINESS(4);

        private final int type;

        WhiteScreenErrorType(int i12) {
            this.type = i12;
        }

        public final int getType() {
            return this.type;
        }
    }

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final WhiteScreenErrorType f27500a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f27501b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @Nullable
        public final String f27502c;

        public a(@NotNull WhiteScreenErrorType errorType, int i12, @Nullable String str) {
            i.f(errorType, "errorType");
            this.f27500a = errorType;
            this.f27501b = i12;
            this.f27502c = str;
        }

        public final int a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1617325341") ? ((Integer) iSurgeon.surgeon$dispatch("1617325341", new Object[]{this})).intValue() : this.f27501b;
        }

        @Nullable
        public final String b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-477819506") ? (String) iSurgeon.surgeon$dispatch("-477819506", new Object[]{this}) : this.f27502c;
        }

        @NotNull
        public final WhiteScreenErrorType c() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1525723358") ? (WhiteScreenErrorType) iSurgeon.surgeon$dispatch("-1525723358", new Object[]{this}) : this.f27500a;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1045195562")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("1045195562", new Object[]{this, obj})).booleanValue();
            }
            if (this != obj) {
                if (obj instanceof a) {
                    a aVar = (a) obj;
                    if (!i.a(this.f27500a, aVar.f27500a) || this.f27501b != aVar.f27501b || !i.a(this.f27502c, aVar.f27502c)) {
                    }
                }
                return false;
            }
            return true;
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1356329697")) {
                return ((Integer) iSurgeon.surgeon$dispatch("1356329697", new Object[]{this})).intValue();
            }
            WhiteScreenErrorType whiteScreenErrorType = this.f27500a;
            int iHashCode = (((whiteScreenErrorType != null ? whiteScreenErrorType.hashCode() : 0) * 31) + this.f27501b) * 31;
            String str = this.f27502c;
            return iHashCode + (str != null ? str.hashCode() : 0);
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-846999741")) {
                return (String) iSurgeon.surgeon$dispatch("-846999741", new Object[]{this});
            }
            StringBuilder sb2 = new StringBuilder("PageError(errorType=");
            sb2.append(this.f27500a);
            sb2.append(", errorCode=");
            sb2.append(this.f27501b);
            sb2.append(", errorMsg=");
            return a0.b(sb2, this.f27502c, ")");
        }
    }

    @NotNull
    public final List<a> a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "520365785") ? (List) iSurgeon.surgeon$dispatch("520365785", new Object[]{this}) : this.f27496c;
    }

    @NotNull
    public final Map<String, String> b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-754759484") ? (Map) iSurgeon.surgeon$dispatch("-754759484", new Object[]{this}) : this.f27495b;
    }

    @NotNull
    public final List<String> c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1559367456") ? (List) iSurgeon.surgeon$dispatch("1559367456", new Object[]{this}) : this.f27494a;
    }

    @Nullable
    public final Boolean d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2005365180") ? (Boolean) iSurgeon.surgeon$dispatch("-2005365180", new Object[]{this}) : this.f27499f;
    }

    public final void e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1114527674")) {
            iSurgeon.surgeon$dispatch("1114527674", new Object[]{this});
            return;
        }
        b.a aVar = this.f27497d;
        if (aVar != null) {
            aVar.a();
        }
    }

    public final void f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1300533424")) {
            iSurgeon.surgeon$dispatch("1300533424", new Object[]{this});
            return;
        }
        tq0.b.a aVar = this.f27498e;
        if (aVar != null) {
            aVar.a();
        }
    }

    public final void g(int i12, @Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1437057432")) {
            iSurgeon.surgeon$dispatch("1437057432", new Object[]{this, Integer.valueOf(i12), str});
        } else {
            this.f27496c.add(new a(WhiteScreenErrorType.TYPE_BUSINESS, i12, str));
        }
    }

    public final void h(int i12, @Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-930538375")) {
            iSurgeon.surgeon$dispatch("-930538375", new Object[]{this, Integer.valueOf(i12), str});
        } else {
            this.f27496c.add(new a(WhiteScreenErrorType.TYPE_REQUEST, i12, str));
        }
    }

    public final void i(@NotNull RequestStage state) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "908875861")) {
            iSurgeon.surgeon$dispatch("908875861", new Object[]{this, state});
            return;
        }
        i.f(state, "state");
        CopyOnWriteArrayList<String> copyOnWriteArrayList = this.f27494a;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(state.getType());
        sb2.append(':');
        sb2.append(System.currentTimeMillis());
        copyOnWriteArrayList.add(sb2.toString());
    }

    public final void j(@NotNull RequestStage state, long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1889588977")) {
            iSurgeon.surgeon$dispatch("-1889588977", new Object[]{this, state, Long.valueOf(j12)});
            return;
        }
        i.f(state, "state");
        CopyOnWriteArrayList<String> copyOnWriteArrayList = this.f27494a;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(state.getType());
        sb2.append(':');
        sb2.append(j12);
        copyOnWriteArrayList.add(sb2.toString());
    }

    public final void k(@NotNull String key, @Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1402180645")) {
            iSurgeon.surgeon$dispatch("1402180645", new Object[]{this, key, str});
            return;
        }
        i.f(key, "key");
        ConcurrentHashMap<String, String> concurrentHashMap = this.f27495b;
        if (str == null) {
            str = "";
        }
        concurrentHashMap.put(key, str);
    }

    public final void l(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2047932247")) {
            iSurgeon.surgeon$dispatch("-2047932247", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.f27499f = Boolean.valueOf(z12);
        }
    }

    public final void m(@Nullable b.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1253275641")) {
            iSurgeon.surgeon$dispatch("1253275641", new Object[]{this, aVar});
        } else {
            this.f27497d = aVar;
        }
    }

    public final void n(@Nullable tq0.b.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1454869925")) {
            iSurgeon.surgeon$dispatch("-1454869925", new Object[]{this, aVar});
        } else {
            this.f27498e = aVar;
        }
    }
}
