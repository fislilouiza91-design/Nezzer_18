package com.alibaba.global.payment.sdk.viewmodel;

import android.os.Bundle;
import androidx.credentials.d1;
import androidx.p002lifecycle.LiveData;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public interface p extends com.alibaba.global.payment.sdk.viewmodel.a {

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final String f11215a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public final String f11216b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f11217c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @Nullable
        public final Bundle f11218d;

        public a(String str, String str2, boolean z10, Bundle bundle, int i10) {
            str2 = (i10 & 2) != 0 ? "common" : str2;
            z10 = (i10 & 4) != 0 ? false : z10;
            bundle = (i10 & 8) != 0 ? null : bundle;
            kotlin.jvm.internal.i.f(str, "url");
            kotlin.jvm.internal.i.f(str2, "type");
            this.f11215a = str;
            this.f11216b = str2;
            this.f11217c = z10;
            this.f11218d = bundle;
        }

        @Nullable
        public final Bundle a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1088000760") ? (Bundle) iSurgeon.surgeon$dispatch("1088000760", new Object[]{this}) : this.f11218d;
        }

        public final boolean b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "2090360455") ? ((Boolean) iSurgeon.surgeon$dispatch("2090360455", new Object[]{this})).booleanValue() : this.f11217c;
        }

        @NotNull
        public final String c() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1422780828") ? (String) iSurgeon.surgeon$dispatch("-1422780828", new Object[]{this}) : this.f11216b;
        }

        @NotNull
        public final String d() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1922520197") ? (String) iSurgeon.surgeon$dispatch("-1922520197", new Object[]{this}) : this.f11215a;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1597725343")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("1597725343", new Object[]{this, obj})).booleanValue();
            }
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return kotlin.jvm.internal.i.a(this.f11215a, aVar.f11215a) && kotlin.jvm.internal.i.a(this.f11216b, aVar.f11216b) && this.f11217c == aVar.f11217c && kotlin.jvm.internal.i.a(this.f11218d, aVar.f11218d);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v0 */
        /* JADX WARN: Type inference failed for: r1v1, types: [int] */
        /* JADX WARN: Type inference failed for: r1v3 */
        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-969511850")) {
                return ((Integer) iSurgeon.surgeon$dispatch("-969511850", new Object[]{this})).intValue();
            }
            int iA = d1.a(this.f11215a.hashCode() * 31, 31, this.f11216b);
            boolean z10 = this.f11217c;
            int i10 = (iA + (z10 ? 1 : z10)) * 31;
            Bundle bundle = this.f11218d;
            return i10 + (bundle != null ? bundle.hashCode() : 0);
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-898445714")) {
                return (String) iSurgeon.surgeon$dispatch("-898445714", new Object[]{this});
            }
            return "RedirectData(url=" + this.f11215a + ", type=" + this.f11216b + ", needClosePage=" + this.f11217c + ", bundle=" + this.f11218d + ')';
        }
    }

    @NotNull
    LiveData<com.alibaba.arch.lifecycle.b<a>> u();
}
