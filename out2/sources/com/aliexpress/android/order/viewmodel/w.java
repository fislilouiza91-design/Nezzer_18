package com.aliexpress.android.order.viewmodel;

import aa0.z0;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public abstract class w {

    public static final class a extends w {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final String a;

        public a(@NotNull String str) {
            this.a = str;
        }

        @NotNull
        public final String a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "437881407") ? (String) iSurgeon.surgeon$dispatch("437881407", new Object[]{this}) : this.a;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "903893363")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("903893363", new Object[]{this, obj})).booleanValue();
            }
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && kotlin.jvm.internal.i.a(this.a, ((a) obj).a);
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1915456298") ? ((Integer) iSurgeon.surgeon$dispatch("1915456298", new Object[]{this})).intValue() : this.a.hashCode();
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-932400614") ? (String) iSurgeon.surgeon$dispatch("-932400614", new Object[]{this}) : z0.b(new StringBuilder("Error(message="), this.a, ')');
        }
    }

    public static final class b extends w {

        @NotNull
        public static final b a = new b();
    }

    public static final class c extends w {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final JSONObject a;

        public c(@NotNull JSONObject jSONObject) {
            kotlin.jvm.internal.i.f(jSONObject, AHEWrapperView.DATA);
            this.a = jSONObject;
        }

        @NotNull
        public final JSONObject a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1611782163") ? (JSONObject) iSurgeon.surgeon$dispatch("1611782163", new Object[]{this}) : this.a;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2110020568")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("2110020568", new Object[]{this, obj})).booleanValue();
            }
            if (this == obj) {
                return true;
            }
            return (obj instanceof c) && kotlin.jvm.internal.i.a(this.a, ((c) obj).a);
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1551040399") ? ((Integer) iSurgeon.surgeon$dispatch("1551040399", new Object[]{this})).intValue() : this.a.hashCode();
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "2097804373") ? (String) iSurgeon.surgeon$dispatch("2097804373", new Object[]{this}) : android.taobao.windvane.webview.c.b(new StringBuilder("Success(data="), this.a, ')');
        }
    }
}
