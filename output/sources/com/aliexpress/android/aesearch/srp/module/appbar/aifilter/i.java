package com.aliexpress.android.aesearch.srp.module.appbar.aifilter;

import aa0.z0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public abstract class i {

    public static final class a extends i {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final String f19541a;

        public a(@NotNull String text) {
            kotlin.jvm.internal.i.f(text, "text");
            this.f19541a = text;
        }

        @NotNull
        public final String a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1779013389") ? (String) iSurgeon.surgeon$dispatch("1779013389", new Object[]{this}) : this.f19541a;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-120677163")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-120677163", new Object[]{this, obj})).booleanValue();
            }
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && kotlin.jvm.internal.i.a(this.f19541a, ((a) obj).f19541a);
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1385224844") ? ((Integer) iSurgeon.surgeon$dispatch("1385224844", new Object[]{this})).intValue() : this.f19541a.hashCode();
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1665651448") ? (String) iSurgeon.surgeon$dispatch("1665651448", new Object[]{this}) : z0.b(new StringBuilder("Term(text="), this.f19541a, ')');
        }
    }

    public static final class b extends i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public static final b f19542a = new b();
    }
}
