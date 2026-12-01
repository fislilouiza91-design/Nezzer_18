package com.aliexpress.android.aesearch.category.usecase;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public abstract class d0 {

    public static final class a extends d0 {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final String a = "20007";

        @NotNull
        public final ArrayList b;

        public a(@NotNull ArrayList arrayList) {
            this.b = arrayList;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-251045267")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-251045267", new Object[]{this, obj})).booleanValue();
            }
            if (this != obj) {
                if (obj instanceof a) {
                    a aVar = (a) obj;
                    if (kotlin.jvm.internal.i.a(this.a, aVar.a) && kotlin.jvm.internal.i.a(this.b, aVar.b)) {
                    }
                }
                return false;
            }
            return true;
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-748042204") ? ((Integer) iSurgeon.surgeon$dispatch("-748042204", new Object[]{this})).intValue() : this.b.hashCode() + (this.a.hashCode() * 31);
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1919207520")) {
                return (String) iSurgeon.surgeon$dispatch("1919207520", new Object[]{this});
            }
            return "Error(code=" + this.a + ", missing=" + this.b + ')';
        }
    }

    public static final class b extends d0 {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final LinkedHashMap a;

        public b(@NotNull LinkedHashMap linkedHashMap) {
            this.a = linkedHashMap;
        }

        @NotNull
        public final Map<String, String> a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1462299602") ? (Map) iSurgeon.surgeon$dispatch("1462299602", new Object[]{this}) : this.a;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "315559506")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("315559506", new Object[]{this, obj})).booleanValue();
            }
            return this == obj || ((obj instanceof b) && kotlin.jvm.internal.i.a(this.a, ((b) obj).a));
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1729488393") ? ((Integer) iSurgeon.surgeon$dispatch("1729488393", new Object[]{this})).intValue() : this.a.hashCode();
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1990880997")) {
                return (String) iSurgeon.surgeon$dispatch("-1990880997", new Object[]{this});
            }
            return "Success(params=" + this.a + ')';
        }
    }
}
