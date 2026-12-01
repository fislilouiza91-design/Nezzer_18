package com.aliexpress.android.order.ui.widget;

import aa0.z0;
import android.content.Context;
import android.os.Bundle;
import android.text.method.LinkMovementMethod;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006"}, d2 = {"Lcom/aliexpress/android/order/ui/widget/o;", "Lcom/aliexpress/android/order/ui/widget/v;", "<init>", "()V", "a", "b", "harness-order_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class o extends v {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final b b = new b();

    @NotNull
    public a a = a.c.a();

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public static final C0073a c = new C0073a();

        @NotNull
        public static final a d = new a(InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING);

        @NotNull
        public final String a;

        @NotNull
        public final String b;

        /* JADX INFO: renamed from: com.aliexpress.android.order.ui.widget.o$a$a, reason: collision with other inner class name */
        public static final class C0073a {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @NotNull
            public final a a() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "1652378082") ? (a) iSurgeon.surgeon$dispatch("1652378082", new Object[]{this}) : a.d;
            }
        }

        public a(@NotNull String str, @NotNull String str2) {
            this.a = str;
            this.b = str2;
        }

        @NotNull
        public final String a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-927943332") ? (String) iSurgeon.surgeon$dispatch("-927943332", new Object[]{this}) : this.b;
        }

        @NotNull
        public final String b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "882869179") ? (String) iSurgeon.surgeon$dispatch("882869179", new Object[]{this}) : this.a;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1590409816")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-1590409816", new Object[]{this, obj})).booleanValue();
            }
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return kotlin.jvm.internal.i.a(this.a, aVar.a) && kotlin.jvm.internal.i.a(this.b, aVar.b);
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-401569441") ? ((Integer) iSurgeon.surgeon$dispatch("-401569441", new Object[]{this})).intValue() : this.b.hashCode() + (this.a.hashCode() * 31);
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-946387835")) {
                return (String) iSurgeon.surgeon$dispatch("-946387835", new Object[]{this});
            }
            StringBuilder sb = new StringBuilder("BottomSheetModel(title=");
            sb.append(this.a);
            sb.append(", content=");
            return z0.b(sb, this.b, ')');
        }
    }

    public static final class b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public final void a(@Nullable TextView textView, @Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-98372811")) {
                iSurgeon.surgeon$dispatch("-98372811", new Object[]{this, textView, str});
                return;
            }
            textView.setMovementMethod(LinkMovementMethod.getInstance());
            if (str == null) {
                str = InitSecurityBridge.BLANK_STRING;
            }
            textView.setText(com.aliexpress.htmlspannable.a.a(textView, str));
        }

        @NotNull
        public final o b(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1453965426")) {
                return (o) iSurgeon.surgeon$dispatch("1453965426", new Object[]{this, str});
            }
            o oVar = new o();
            Bundle bundle = new Bundle();
            bundle.putString("om_data_for_dialog", str);
            oVar.setArguments(bundle);
            return oVar;
        }

        @NotNull
        public final a c(@Nullable String str) {
            Object obj;
            a aVar;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1491119762")) {
                return (a) iSurgeon.surgeon$dispatch("-1491119762", new Object[]{this, str});
            }
            if (str == null || str.length() == 0) {
                return a.c.a();
            }
            try {
                JSONObject object = JSON.parseObject(str);
                if (object == null) {
                    aVar = a.c.a();
                } else {
                    String string = object.getString("titleText");
                    if (string == null) {
                        string = object.getString("title");
                    }
                    String str2 = InitSecurityBridge.BLANK_STRING;
                    if (string == null) {
                        string = InitSecurityBridge.BLANK_STRING;
                    }
                    String string2 = object.getString("HTMLText");
                    if (string2 == null) {
                        string2 = object.getString("content");
                    }
                    if (string2 != null) {
                        str2 = string2;
                    }
                    aVar = new a(string, str2);
                }
                obj = Result.constructor-impl(aVar);
            } catch (Throwable th) {
                obj = Result.constructor-impl(kotlin.g.a(th));
            }
            Throwable th2 = Result.exceptionOrNull-impl(obj);
            if (th2 != null) {
                b bVar = o.b;
                try {
                    com.aliexpress.service.utils.l.c("OrderBottomSheetDialogFragment", "parseDialogModel failed: " + th2.getMessage(), new Object[0]);
                    HashMap map = new HashMap();
                    map.put("print", th2.toString());
                    map.put("tag", "BottomSheet_parseDialogModel");
                    ke.i.u("OrderJSONParseError", map);
                    Result.constructor-impl(kotlin.l.a);
                } catch (Throwable th3) {
                    Result.constructor-impl(kotlin.g.a(th3));
                }
            }
            a aVarA = a.c.a();
            if (Result.isFailure-impl(obj)) {
                obj = aVarA;
            }
            return (a) obj;
        }
    }

    @Override // com.aliexpress.android.order.ui.widget.v
    @Nullable
    public final View H2(@NotNull Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-789546796")) {
            return (View) iSurgeon.surgeon$dispatch("-789546796", new Object[]{this, context});
        }
        View viewInflate = LayoutInflater.from(context).inflate(2131558618, (ViewGroup) null);
        TextView textView = (TextView) viewInflate.findViewById(2131362020);
        if (textView != null) {
            b.a(textView, this.a.a());
        }
        return viewInflate;
    }

    @Override // com.aliexpress.android.order.ui.widget.v
    @Nullable
    public final CharSequence J2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1574981185") ? (CharSequence) iSurgeon.surgeon$dispatch("1574981185", new Object[]{this}) : this.a.b();
    }

    public final void onCreate(@Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1487168729")) {
            iSurgeon.surgeon$dispatch("-1487168729", new Object[]{this, bundle});
            return;
        }
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        this.a = b.c(arguments != null ? arguments.getString("om_data_for_dialog") : null);
    }
}
