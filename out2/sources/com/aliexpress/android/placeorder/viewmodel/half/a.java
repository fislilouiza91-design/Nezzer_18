package com.aliexpress.android.placeorder.viewmodel.half;

import android.taobao.windvane.webview.c;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public abstract class a {

    /* JADX INFO: renamed from: com.aliexpress.android.placeorder.viewmodel.half.a$a, reason: collision with other inner class name */
    public static final class C0080a extends a {

        @NotNull
        public static final C0080a a = new C0080a();
    }

    public static final class b extends a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final JSONObject a;

        public b(@NotNull JSONObject jSONObject) {
            i.f(jSONObject, "response");
            this.a = jSONObject;
        }

        @NotNull
        public final JSONObject a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1271351018") ? (JSONObject) iSurgeon.surgeon$dispatch("1271351018", new Object[]{this}) : this.a;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1092869066")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("1092869066", new Object[]{this, obj})).booleanValue();
            }
            if (this == obj) {
                return true;
            }
            return (obj instanceof b) && i.a(this.a, ((b) obj).a);
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1192975487") ? ((Integer) iSurgeon.surgeon$dispatch("-1192975487", new Object[]{this})).intValue() : this.a.hashCode();
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "630878883") ? (String) iSurgeon.surgeon$dispatch("630878883", new Object[]{this}) : c.b(new StringBuilder("RenderFromCache(response="), this.a, ')');
        }
    }
}
