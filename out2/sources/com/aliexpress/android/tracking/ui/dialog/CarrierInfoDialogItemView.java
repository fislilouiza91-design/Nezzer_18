package com.aliexpress.android.tracking.ui.dialog;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aeaicart.ui.dialog.a0;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.i;
import kv1.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0014B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ-\u0010\u0012\u001a\u00020\u00112\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"Lcom/aliexpress/android/tracking/ui/dialog/CarrierInfoDialogItemView;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", InitSecurityBridge.BLANK_STRING, "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", InitSecurityBridge.BLANK_STRING, "img", InitSecurityBridge.BLANK_STRING, "Lcom/aliexpress/android/tracking/ui/dialog/CarrierInfoDialogItemView$a;", "content", InitSecurityBridge.BLANK_STRING, "showDivider", "Lkotlin/l;", "setData", "(Ljava/lang/String;Ljava/util/List;Z)V", "a", "harness-tracking_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class CarrierInfoDialogItemView extends LinearLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final RemoteImageView a;

    @NotNull
    public final LinearLayout b;

    @NotNull
    public final View c;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Nullable
        public String a;

        @Nullable
        public String b;

        @Nullable
        public CarrierInfoDialog$addTelInfo$btnAction$1 c;

        @Nullable
        public final String a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1691264206") ? (String) iSurgeon.surgeon$dispatch("-1691264206", new Object[]{this}) : this.b;
        }

        @Nullable
        public final l<String, kotlin.l> b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-901138172") ? (l) iSurgeon.surgeon$dispatch("-901138172", new Object[]{this}) : this.c;
        }

        @Nullable
        public final String c() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "956699246") ? (String) iSurgeon.surgeon$dispatch("956699246", new Object[]{this}) : this.a;
        }

        public final void d(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "528965252")) {
                iSurgeon.surgeon$dispatch("528965252", new Object[]{this, str});
            } else {
                this.b = str;
            }
        }

        public final void e(@Nullable CarrierInfoDialog$addTelInfo$btnAction$1 carrierInfoDialog$addTelInfo$btnAction$1) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1240411350")) {
                iSurgeon.surgeon$dispatch("-1240411350", new Object[]{this, carrierInfoDialog$addTelInfo$btnAction$1});
            } else {
                this.c = carrierInfoDialog$addTelInfo$btnAction$1;
            }
        }

        public final void f(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2084273096")) {
                iSurgeon.surgeon$dispatch("2084273096", new Object[]{this, str});
            } else {
                this.a = str;
            }
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public CarrierInfoDialogItemView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        i.f(context, "context");
    }

    public static void a(a aVar, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "847384712")) {
            iSurgeon.surgeon$dispatch("847384712", new Object[]{aVar, view});
            return;
        }
        l<String, kotlin.l> lVarB = aVar.b();
        if (lVarB != null) {
            lVarB.invoke(aVar.c());
        }
    }

    public final void setData(@Nullable String img, @NotNull List<a> content, boolean showDivider) {
        View view;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1325379726")) {
            iSurgeon.surgeon$dispatch("1325379726", new Object[]{this, img, content, Boolean.valueOf(showDivider)});
            return;
        }
        i.f(content, "content");
        this.a.load(img);
        LinearLayout linearLayout = this.b;
        linearLayout.removeAllViews();
        for (a aVar : content) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-81925203")) {
                view = (View) iSurgeon2.surgeon$dispatch("-81925203", new Object[]{this, aVar});
            } else {
                View viewInflate = LayoutInflater.from(getContext()).inflate(2131558783, (ViewGroup) null);
                TextView textView = (TextView) viewInflate.findViewById(2131366744);
                String strC = aVar.c();
                if (strC == null || strC.length() == 0) {
                    textView.setVisibility(8);
                } else {
                    textView.setVisibility(0);
                    textView.setText(aVar.c());
                }
                TextView textView2 = (TextView) viewInflate.findViewById(2131362470);
                String strA = aVar.a();
                if (strA == null || strA.length() == 0) {
                    textView2.setVisibility(8);
                } else {
                    textView2.setVisibility(0);
                    textView2.setText(aVar.a());
                    textView2.setOnClickListener(new a0(aVar, 3));
                }
                view = viewInflate;
            }
            linearLayout.addView(view);
        }
        this.c.setVisibility(showDivider ? 0 : 8);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public CarrierInfoDialogItemView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        i.f(context, "context");
    }

    public /* synthetic */ CarrierInfoDialogItemView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public CarrierInfoDialogItemView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        i.f(context, "context");
        setOrientation(1);
        LayoutInflater.from(context).inflate(2131558784, this);
        RemoteImageView remoteImageViewFindViewById = findViewById(2131363849);
        i.e(remoteImageViewFindViewById, "findViewById(R.id.icon)");
        this.a = remoteImageViewFindViewById;
        View viewFindViewById = findViewById(2131362901);
        i.e(viewFindViewById, "findViewById(R.id.container)");
        this.b = (LinearLayout) viewFindViewById;
        View viewFindViewById2 = findViewById(2131363136);
        i.e(viewFindViewById2, "findViewById(R.id.divider)");
        this.c = viewFindViewById2;
    }
}
