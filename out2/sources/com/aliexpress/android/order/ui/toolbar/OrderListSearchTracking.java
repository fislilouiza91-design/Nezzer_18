package com.aliexpress.android.order.ui.toolbar;

import android.taobao.windvane.extra.uc.m;
import androidx.credentials.d1;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.collections.i0;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class OrderListSearchTracking {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final OrderListSearchTracking a = new OrderListSearchTracking();

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/aliexpress/android/order/ui/toolbar/OrderListSearchTracking$ClickSource;", InitSecurityBridge.BLANK_STRING, "(Ljava/lang/String;I)V", "BAR", "BUTTON", "harness-order_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public enum ClickSource {
        BAR,
        BUTTON
    }

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final String a;

        @NotNull
        public final String b;

        @NotNull
        public final Map<String, String> c;

        public a(@NotNull String str, @NotNull String str2, @NotNull Map<String, String> map) {
            i.f(map, "args");
            this.a = str;
            this.b = str2;
            this.c = map;
        }

        @NotNull
        public final Map<String, String> a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-194762358") ? (Map) iSurgeon.surgeon$dispatch("-194762358", new Object[]{this}) : this.c;
        }

        @NotNull
        public final String b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-129874597") ? (String) iSurgeon.surgeon$dispatch("-129874597", new Object[]{this}) : this.a;
        }

        @NotNull
        public final String c() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-300920351") ? (String) iSurgeon.surgeon$dispatch("-300920351", new Object[]{this}) : this.b;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2042319683")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("2042319683", new Object[]{this, obj})).booleanValue();
            }
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return i.a(this.a, aVar.a) && i.a(this.b, aVar.b) && i.a(this.c, aVar.c);
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-949736198") ? ((Integer) iSurgeon.surgeon$dispatch("-949736198", new Object[]{this})).intValue() : this.c.hashCode() + d1.a(this.a.hashCode() * 31, 31, this.b);
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-923062")) {
                return (String) iSurgeon.surgeon$dispatch("-923062", new Object[]{this});
            }
            StringBuilder sb = new StringBuilder("SearchBarTrackEvent(clickName=");
            sb.append(this.a);
            sb.append(", spmC=");
            sb.append(this.b);
            sb.append(", args=");
            return m.b(sb, this.c, ')');
        }
    }

    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[ClickSource.values().length];
            iArr[ClickSource.BUTTON.ordinal()] = 1;
            iArr[ClickSource.BAR.ordinal()] = 2;
            a = iArr;
        }
    }

    public final Map<String, String> a(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "369554246") ? (Map) iSurgeon.surgeon$dispatch("369554246", new Object[]{this, str}) : i0.i(new Pair[]{new Pair("osf", "orderList"), new Pair("spmc", str)});
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public final a b(@NotNull ClickSource clickSource) throws NoWhenBranchMatchedException {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1897920399")) {
            return (a) iSurgeon.surgeon$dispatch("-1897920399", new Object[]{this, clickSource});
        }
        i.f(clickSource, "source");
        int i = b.a[clickSource.ordinal()];
        if (i == 1) {
            return new a("OrderList_Search_Icon_Click", "searchbtn", a("searchbtn"));
        }
        if (i == 2) {
            return new a("OrderList_Search_Bar_Click", "searchbar", a("searchbar"));
        }
        throw new NoWhenBranchMatchedException();
    }

    @NotNull
    public final a c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "86013663") ? (a) iSurgeon.surgeon$dispatch("86013663", new Object[]{this}) : new a("OrderList_Search_Bar_Exposure", "searchbar", a("searchbar"));
    }

    public final boolean d(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1225256971")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1225256971", new Object[]{this, Boolean.TRUE, Boolean.valueOf(z)})).booleanValue();
        }
        return !z;
    }
}
