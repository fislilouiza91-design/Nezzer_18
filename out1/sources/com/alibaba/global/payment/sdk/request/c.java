package com.alibaba.global.payment.sdk.request;

import com.ahe.android.hybridengine.widget.AHEScrollableLayout;
import com.alibaba.arch.h;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.i;
import kv1.l;
import mtopsdk.mtop.domain.MtopResponse;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public abstract class c<T> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static final class a<T> extends c<T> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @Nullable
        public final String f11148a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        public final RequestHelper.UnknownException f11149b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @Nullable
        public final MtopResponse f11150c;

        public a(@Nullable String str, @Nullable RequestHelper.UnknownException unknownException, @Nullable MtopResponse mtopResponse) {
            this.f11148a = str;
            this.f11149b = unknownException;
            this.f11150c = mtopResponse;
        }

        @Nullable
        public final T c() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1526097020") ? (T) iSurgeon.surgeon$dispatch("-1526097020", new Object[]{this}) : (T) this.f11150c;
        }

        @Nullable
        public final Exception d() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-2042201863") ? (Exception) iSurgeon.surgeon$dispatch("-2042201863", new Object[]{this}) : this.f11149b;
        }

        @Nullable
        public final String e() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "364030645") ? (String) iSurgeon.surgeon$dispatch("364030645", new Object[]{this}) : this.f11148a;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "417461437")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("417461437", new Object[]{this, obj})).booleanValue();
            }
            if (this != obj) {
                if (obj instanceof a) {
                    a aVar = (a) obj;
                    if (i.a(this.f11148a, aVar.f11148a) && i.a(this.f11149b, aVar.f11149b) && i.a(this.f11150c, aVar.f11150c)) {
                    }
                }
                return false;
            }
            return true;
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "400622196")) {
                return ((Integer) iSurgeon.surgeon$dispatch("400622196", new Object[]{this})).intValue();
            }
            String str = this.f11148a;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            RequestHelper.UnknownException unknownException = this.f11149b;
            int iHashCode2 = (iHashCode + (unknownException == null ? 0 : unknownException.hashCode())) * 31;
            MtopResponse mtopResponse = this.f11150c;
            return iHashCode2 + (mtopResponse != null ? mtopResponse.hashCode() : 0);
        }

        @Override // com.alibaba.global.payment.sdk.request.c
        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1168078864")) {
                return (String) iSurgeon.surgeon$dispatch("1168078864", new Object[]{this});
            }
            return "Error(message=" + this.f11148a + ", exception=" + this.f11149b + ", data=" + this.f11150c + ')';
        }
    }

    public static final class b<T> extends c<T> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final MtopResponse f11151a;

        public b(@NotNull MtopResponse mtopResponse) {
            i.f(mtopResponse, AHEScrollableLayout.MSG_PROPERTY_data);
            this.f11151a = mtopResponse;
        }

        @NotNull
        public final T c() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "856816489") ? (T) iSurgeon.surgeon$dispatch("856816489", new Object[]{this}) : (T) this.f11151a;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1494592350")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-1494592350", new Object[]{this, obj})).booleanValue();
            }
            return this == obj || ((obj instanceof b) && i.a(this.f11151a, ((b) obj).f11151a));
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1789381721") ? ((Integer) iSurgeon.surgeon$dispatch("1789381721", new Object[]{this})).intValue() : this.f11151a.hashCode();
        }

        @Override // com.alibaba.global.payment.sdk.request.c
        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2023953611")) {
                return (String) iSurgeon.surgeon$dispatch("2023953611", new Object[]{this});
            }
            return "Success(data=" + this.f11151a + ')';
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public final com.alibaba.arch.i<T> a() throws NoWhenBranchMatchedException {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1201875106")) {
            return (com.alibaba.arch.i) iSurgeon.surgeon$dispatch("1201875106", new Object[]{this});
        }
        if (this instanceof b) {
            return new com.alibaba.arch.i<>(h.f9324d, ((b) this).c());
        }
        if (!(this instanceof a)) {
            throw new NoWhenBranchMatchedException();
        }
        a aVar = (a) this;
        String strE = aVar.e();
        Exception excD = aVar.d();
        Object objC = aVar.c();
        h hVar = h.f9324d;
        return new com.alibaba.arch.i<>(h.a.a(strE, excD), objC);
    }

    @NotNull
    public final <X> com.alibaba.arch.i<X> b(@NotNull l<? super T, ? extends X> lVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-230027544")) {
            return (com.alibaba.arch.i) iSurgeon.surgeon$dispatch("-230027544", new Object[]{this, lVar});
        }
        i.f(lVar, "mapper");
        if (this instanceof b) {
            return new com.alibaba.arch.i<>(h.f9324d, lVar.invoke(((b) this).c()));
        }
        if (!(this instanceof a)) {
            throw new NoWhenBranchMatchedException();
        }
        a aVar = (a) this;
        String strE = aVar.e();
        Exception excD = aVar.d();
        h hVar = h.f9324d;
        return new com.alibaba.arch.i<>(h.a.a(strE, excD), null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public String toString() throws NoWhenBranchMatchedException {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1289385524")) {
            return (String) iSurgeon.surgeon$dispatch("-1289385524", new Object[]{this});
        }
        if (this instanceof b) {
            return "Success[data=" + ((b) this).c() + ']';
        }
        if (!(this instanceof a)) {
            throw new NoWhenBranchMatchedException();
        }
        return "Error[exception=" + ((a) this).d() + ']';
    }
}
