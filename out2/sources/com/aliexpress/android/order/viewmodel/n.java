package com.aliexpress.android.order.viewmodel;

import aa0.z0;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public abstract class n {

    public static final class a extends n {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final String a;

        public a(@NotNull String str) {
            this.a = str;
        }

        @NotNull
        public final String a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "286666668") ? (String) iSurgeon.surgeon$dispatch("286666668", new Object[]{this}) : this.a;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1118672090")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-1118672090", new Object[]{this, obj})).booleanValue();
            }
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && kotlin.jvm.internal.i.a(this.a, ((a) obj).a);
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1282763485") ? ((Integer) iSurgeon.surgeon$dispatch("1282763485", new Object[]{this})).intValue() : this.a.hashCode();
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "792579783") ? (String) iSurgeon.surgeon$dispatch("792579783", new Object[]{this}) : z0.b(new StringBuilder("Error(message="), this.a, ')');
        }
    }

    public static final class b extends n {

        @NotNull
        public static final b a = new b();
    }

    public static final class c extends n {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final JSONObject a;

        public c(@NotNull JSONObject jSONObject) {
            kotlin.jvm.internal.i.f(jSONObject, AHEWrapperView.DATA);
            this.a = jSONObject;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-250161973")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-250161973", new Object[]{this, obj})).booleanValue();
            }
            if (this == obj) {
                return true;
            }
            return (obj instanceof c) && kotlin.jvm.internal.i.a(this.a, ((c) obj).a);
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-876364158") ? ((Integer) iSurgeon.surgeon$dispatch("-876364158", new Object[]{this})).intValue() : this.a.hashCode();
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1946589634") ? (String) iSurgeon.surgeon$dispatch("1946589634", new Object[]{this}) : android.taobao.windvane.webview.c.b(new StringBuilder("Success(data="), this.a, ')');
        }
    }
}
