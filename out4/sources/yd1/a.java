package yd1;

import anet.channel.session.h;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.task.task.BusinessResult;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.i;
import kv1.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public abstract class a<T> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final C0143a a = new C0143a();

    /* JADX INFO: renamed from: yd1.a$a, reason: collision with other inner class name */
    public static final class C0143a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final <T> a<T> a(@NotNull BusinessResult businessResult, @NotNull l<? super JSONObject, ? extends T> lVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-126421826")) {
                return (a) iSurgeon.surgeon$dispatch("-126421826", new Object[]{this, businessResult, lVar});
            }
            i.f(businessResult, "businessResult");
            if (businessResult.mResultCode != 0) {
                return new b(businessResult.getResultMsg(), businessResult.getException());
            }
            Object data = businessResult.getData();
            JSONObject jSONObject = data instanceof JSONObject ? (JSONObject) data : null;
            return jSONObject != null ? new c(lVar.invoke(jSONObject)) : new b(null, null);
        }
    }

    public static final class b extends a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Nullable
        public final String b;

        @Nullable
        public final Exception c;

        public b(@Nullable String str, @Nullable Exception exc) {
            this.b = str;
            this.c = exc;
        }

        @Nullable
        public final Exception b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "846287053") ? (Exception) iSurgeon.surgeon$dispatch("846287053", new Object[]{this}) : this.c;
        }

        @Nullable
        public final String c() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "330120801") ? (String) iSurgeon.surgeon$dispatch("330120801", new Object[]{this}) : this.b;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-746856303")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-746856303", new Object[]{this, obj})).booleanValue();
            }
            if (this != obj) {
                if (obj instanceof b) {
                    b bVar = (b) obj;
                    if (i.a(this.b, bVar.b) && i.a(this.c, bVar.c)) {
                    }
                }
                return false;
            }
            return true;
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-766175672")) {
                return ((Integer) iSurgeon.surgeon$dispatch("-766175672", new Object[]{this})).intValue();
            }
            String str = this.b;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            Exception exc = this.c;
            return (iHashCode + (exc != null ? exc.hashCode() : 0)) * 31;
        }

        @Override // yd1.a
        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-566032708")) {
                return (String) iSurgeon.surgeon$dispatch("-566032708", new Object[]{this});
            }
            return "Error(message=" + this.b + ", exception=" + this.c + ", data=null)";
        }
    }

    public static final class c<T> extends a<T> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final T b;

        public c(@NotNull T t) {
            i.f(t, "data");
            this.b = t;
        }

        @NotNull
        public final T b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1361034691") ? (T) iSurgeon.surgeon$dispatch("-1361034691", new Object[]{this}) : this.b;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "582523766")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("582523766", new Object[]{this, obj})).booleanValue();
            }
            if (this == obj) {
                return true;
            }
            return (obj instanceof c) && i.a(this.b, ((c) obj).b);
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1483094829") ? ((Integer) iSurgeon.surgeon$dispatch("1483094829", new Object[]{this})).intValue() : this.b.hashCode();
        }

        @Override // yd1.a
        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1990043767") ? (String) iSurgeon.surgeon$dispatch("1990043767", new Object[]{this}) : h.c(new StringBuilder("Success(data="), this.b, ')');
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public final com.alibaba.arch.i<T> a() throws NoWhenBranchMatchedException {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "311027062")) {
            return (com.alibaba.arch.i) iSurgeon.surgeon$dispatch("311027062", new Object[]{this});
        }
        if (this instanceof c) {
            return new com.alibaba.arch.i<>(com.alibaba.arch.h.d, ((c) this).b());
        }
        if (!(this instanceof b)) {
            throw new NoWhenBranchMatchedException();
        }
        b bVar = (b) this;
        String strC = bVar.c();
        Exception excB = bVar.b();
        com.alibaba.arch.h hVar = com.alibaba.arch.h.d;
        return new com.alibaba.arch.i<>(com.alibaba.arch.h.a.a(strC, excB), (Object) null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public String toString() throws NoWhenBranchMatchedException {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "915704184")) {
            return (String) iSurgeon.surgeon$dispatch("915704184", new Object[]{this});
        }
        if (this instanceof c) {
            return "Success[data=" + ((c) this).b() + ']';
        }
        if (!(this instanceof b)) {
            throw new NoWhenBranchMatchedException();
        }
        return "Error[exception=" + ((b) this).b() + ']';
    }
}
