package com.aliexpress.android.placeorder.ui.half;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\r\u0010\u000eR*\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"Lcom/aliexpress/android/placeorder/ui/half/SemiNavigationView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", InitSecurityBridge.BLANK_STRING, "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", InitSecurityBridge.BLANK_STRING, "title", "Lkotlin/l;", "bindTitle", "(Ljava/lang/String;)V", "Lkotlin/Function0;", "b", "Lkv1/a;", "getOnCloseClickListener", "()Lkv1/a;", "setOnCloseClickListener", "(Lkv1/a;)V", "onCloseClickListener", "harness-placeorder_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class SemiNavigationView extends FrameLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final TextView a;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @Nullable
    public kv1.a<kotlin.l> onCloseClickListener;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SemiNavigationView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        kotlin.jvm.internal.i.f(context, "context");
    }

    public static void a(SemiNavigationView semiNavigationView, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1458857052")) {
            iSurgeon.surgeon$dispatch("1458857052", new Object[]{semiNavigationView, view});
            return;
        }
        kv1.a<kotlin.l> aVar = semiNavigationView.onCloseClickListener;
        if (aVar != null) {
            aVar.invoke();
        }
    }

    public final void bindTitle(@Nullable String title) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-464661674")) {
            iSurgeon.surgeon$dispatch("-464661674", new Object[]{this, title});
            return;
        }
        if (title == null) {
            title = getContext().getString(2131891316);
        }
        this.a.setText(title);
    }

    @Nullable
    public final kv1.a<kotlin.l> getOnCloseClickListener() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "409732111") ? (kv1.a) iSurgeon.surgeon$dispatch("409732111", new Object[]{this}) : this.onCloseClickListener;
    }

    public final void setOnCloseClickListener(@Nullable kv1.a<kotlin.l> aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1167770441")) {
            iSurgeon.surgeon$dispatch("1167770441", new Object[]{this, aVar});
        } else {
            this.onCloseClickListener = aVar;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SemiNavigationView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        kotlin.jvm.internal.i.f(context, "context");
    }

    public /* synthetic */ SemiNavigationView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SemiNavigationView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        kotlin.jvm.internal.i.f(context, "context");
        View viewInflate = LayoutInflater.from(context).inflate(2131559537, (ViewGroup) this, true);
        View viewFindViewById = viewInflate.findViewById(2131365448);
        kotlin.jvm.internal.i.e(viewFindViewById, "findViewById(R.id.placeorder_semi_nav_title)");
        this.a = (TextView) viewFindViewById;
        AppCompatTextView appCompatTextViewFindViewById = viewInflate.findViewById(2131365446);
        kotlin.jvm.internal.i.e(appCompatTextViewFindViewById, "findViewById(R.id.placeorder_semi_nav_close_btn)");
        final int i2 = 0;
        appCompatTextViewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.android.placeorder.ui.half.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (i2) {
                    case 0:
                        SemiNavigationView.a((SemiNavigationView) this, view);
                        break;
                    default:
                        ht0.b.c((ht0.b) this, view);
                        break;
                }
            }
        });
    }
}
