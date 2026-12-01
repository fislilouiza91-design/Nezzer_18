package com.aliexpress.android.aesearch.category.usecase;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public interface c1 {

    public static final class a implements c1 {

        @NotNull
        public static final a a = new a();
    }

    public static final class b implements c1 {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final String a;

        @NotNull
        public final String b;

        @Nullable
        public final JSONObject c;

        public b(@NotNull String str, @NotNull String str2, @Nullable JSONObject jSONObject) {
            kotlin.jvm.internal.i.f(str, "itemTabId");
            kotlin.jvm.internal.i.f(str2, "filterLabel");
            this.a = str;
            this.b = str2;
            this.c = jSONObject;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "807188757")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("807188757", new Object[]{this, obj})).booleanValue();
            }
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return kotlin.jvm.internal.i.a(this.a, bVar.a) && kotlin.jvm.internal.i.a(this.b, bVar.b) && kotlin.jvm.internal.i.a(this.c, bVar.c);
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1205897524")) {
                return ((Integer) iSurgeon.surgeon$dispatch("-1205897524", new Object[]{this})).intValue();
            }
            int iA = androidx.credentials.d1.a(this.a.hashCode() * 31, 31, this.b);
            JSONObject jSONObject = this.c;
            return iA + (jSONObject != null ? jSONObject.hashCode() : 0);
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "364723896")) {
                return (String) iSurgeon.surgeon$dispatch("364723896", new Object[]{this});
            }
            StringBuilder sb = new StringBuilder("Refresh(itemTabId=");
            sb.append(this.a);
            sb.append(", filterLabel=");
            sb.append(this.b);
            sb.append(", appUrlParams=");
            return android.taobao.windvane.webview.c.b(sb, this.c, ')');
        }
    }

    public static final class c implements c1 {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final hx.d a;

        @NotNull
        public final hx.c b;

        public c(@NotNull hx.d dVar, @NotNull hx.c cVar) {
            kotlin.jvm.internal.i.f(dVar, "item");
            kotlin.jvm.internal.i.f(cVar, "floorModel");
            this.a = dVar;
            this.b = cVar;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1885800535")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-1885800535", new Object[]{this, obj})).booleanValue();
            }
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return kotlin.jvm.internal.i.a(this.a, cVar.a) && kotlin.jvm.internal.i.a(this.b, cVar.b);
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-571253408") ? ((Integer) iSurgeon.surgeon$dispatch("-571253408", new Object[]{this})).intValue() : this.b.hashCode() + (this.a.hashCode() * 31);
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1513565532")) {
                return (String) iSurgeon.surgeon$dispatch("-1513565532", new Object[]{this});
            }
            return "ShowPanel(item=" + this.a + ", floorModel=" + this.b + ')';
        }
    }
}
