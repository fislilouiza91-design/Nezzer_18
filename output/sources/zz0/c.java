package zz0;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.shippingaddress.bean.ResultType;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public static final a f75836d = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final ResultType f75837a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final Map<String, String> f75838b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final Pair f75839c;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final String a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-295714061") ? (String) iSurgeon.surgeon$dispatch("-295714061", new Object[]{this}) : "localWriteBackContent";
        }

        @NotNull
        public final String b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "2022220438") ? (String) iSurgeon.surgeon$dispatch("2022220438", new Object[]{this}) : "autoCompleteDetailAddress";
        }

        @NotNull
        public final String c() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-575892432") ? (String) iSurgeon.surgeon$dispatch("-575892432", new Object[]{this}) : "title";
        }
    }

    public c(@NotNull ResultType resultType, @NotNull Map valueMap, @Nullable Pair pair) {
        i.f(resultType, "resultType");
        i.f(valueMap, "valueMap");
        this.f75837a = resultType;
        this.f75838b = valueMap;
        this.f75839c = pair;
    }

    @Nullable
    public final Object a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-843934852") ? iSurgeon.surgeon$dispatch("-843934852", new Object[]{this}) : this.f75839c;
    }

    @NotNull
    public final ResultType b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1316385349") ? (ResultType) iSurgeon.surgeon$dispatch("-1316385349", new Object[]{this}) : this.f75837a;
    }

    @NotNull
    public final Map<String, String> c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1297760796") ? (Map) iSurgeon.surgeon$dispatch("-1297760796", new Object[]{this}) : this.f75838b;
    }
}
