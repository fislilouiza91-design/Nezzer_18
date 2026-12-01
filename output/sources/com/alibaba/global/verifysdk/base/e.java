package com.alibaba.global.verifysdk.base;

import aa0.z0;
import androidx.p004lifecycle.e0;
import androidx.p004lifecycle.v0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class e extends v0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final String f14649a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        public final String f14650b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @Nullable
        public final Throwable f14651c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @Nullable
        public final String f14652d;

        public a(@NotNull String str, @Nullable String str2, @Nullable String str3, @Nullable Throwable th2) {
            this.f14649a = str;
            this.f14650b = str2;
            this.f14651c = th2;
            this.f14652d = str3;
        }

        @Nullable
        public final String a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1736981818") ? (String) iSurgeon.surgeon$dispatch("1736981818", new Object[]{this}) : this.f14652d;
        }

        @Nullable
        public final String b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "318812710") ? (String) iSurgeon.surgeon$dispatch("318812710", new Object[]{this}) : this.f14650b;
        }

        @NotNull
        public final String c() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "252864491") ? (String) iSurgeon.surgeon$dispatch("252864491", new Object[]{this}) : this.f14649a;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1021596634")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-1021596634", new Object[]{this, obj})).booleanValue();
            }
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return i.a(this.f14649a, aVar.f14649a) && i.a(this.f14650b, aVar.f14650b) && i.a(this.f14651c, aVar.f14651c) && i.a(this.f14652d, aVar.f14652d);
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1726000093")) {
                return ((Integer) iSurgeon.surgeon$dispatch("1726000093", new Object[]{this})).intValue();
            }
            int iHashCode = this.f14649a.hashCode() * 31;
            String str = this.f14650b;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            Throwable th2 = this.f14651c;
            int iHashCode3 = (iHashCode2 + (th2 == null ? 0 : th2.hashCode())) * 31;
            String str2 = this.f14652d;
            return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-493048377")) {
                return (String) iSurgeon.surgeon$dispatch("-493048377", new Object[]{this});
            }
            StringBuilder sb2 = new StringBuilder("ErrorState(type=");
            sb2.append(this.f14649a);
            sb2.append(", msg=");
            sb2.append(this.f14650b);
            sb2.append(", exception=");
            sb2.append(this.f14651c);
            sb2.append(", errorCode=");
            return z0.b(sb2, this.f14652d, ')');
        }
    }

    @NotNull
    public final e0<Integer> H0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1389235914")) {
            return (e0) iSurgeon.surgeon$dispatch("1389235914", new Object[]{this});
        }
        return null;
    }

    @Override // androidx.p004lifecycle.v0
    public final void onCleared() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1846567033")) {
            iSurgeon.surgeon$dispatch("-1846567033", new Object[]{this});
        } else {
            super.onCleared();
            throw null;
        }
    }
}
