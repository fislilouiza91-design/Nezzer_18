package com.aliexpress.android.aesearch.srp.module.appbar.aifilter;

import aa0.z0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.component.ahe.pojo.AEDetailRichTextBannerItem;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public abstract class i {

    public static final class a extends i {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final String a;

        public a(@NotNull String str) {
            kotlin.jvm.internal.i.f(str, AEDetailRichTextBannerItem.TYPE_TEXT);
            this.a = str;
        }

        @NotNull
        public final String a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1779013389") ? (String) iSurgeon.surgeon$dispatch("1779013389", new Object[]{this}) : this.a;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-120677163")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-120677163", new Object[]{this, obj})).booleanValue();
            }
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && kotlin.jvm.internal.i.a(this.a, ((a) obj).a);
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1385224844") ? ((Integer) iSurgeon.surgeon$dispatch("1385224844", new Object[]{this})).intValue() : this.a.hashCode();
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1665651448") ? (String) iSurgeon.surgeon$dispatch("1665651448", new Object[]{this}) : z0.b(new StringBuilder("Term(text="), this.a, ')');
        }
    }

    public static final class b extends i {

        @NotNull
        public static final b a = new b();
    }
}
