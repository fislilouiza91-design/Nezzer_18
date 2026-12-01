package com.aliexpress.module.shippingaddress.view.ultron.aer.fias.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\rB\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\f¨\u0006\u000e"}, d2 = {"Lcom/aliexpress/module/shippingaddress/view/ultron/aer/fias/view/FiasSuggestWarningView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lcom/aliexpress/module/shippingaddress/view/ultron/aer/fias/view/FiasSuggestWarningView$a;", "vm", "Lkotlin/l;", "setViewModel", "(Lcom/aliexpress/module/shippingaddress/view/ultron/aer/fias/view/FiasSuggestWarningView$a;)V", "a", "module-shipping-address_release"}, k = 1, mv = {1, 4, 2})
public final class FiasSuggestWarningView extends FrameLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public HashMap f36963a;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public static final C0329a f36964a = new C0329a();

        /* JADX INFO: renamed from: com.aliexpress.module.shippingaddress.view.ultron.aer.fias.view.FiasSuggestWarningView$a$a, reason: collision with other inner class name */
        public static final class C0329a {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @NotNull
            public final a a() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-1428766055") ? (a) iSurgeon.surgeon$dispatch("-1428766055", new Object[]{this}) : new a();
            }
        }

        public final int a() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-568697436")) {
                return ((Integer) iSurgeon.surgeon$dispatch("-568697436", new Object[]{this})).intValue();
            }
            return 2131887797;
        }
    }

    public /* synthetic */ FiasSuggestWarningView(Context context, AttributeSet attributeSet, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i12 & 2) != 0 ? null : attributeSet);
    }

    public void _$_clearFindViewByIdCache() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-775708075")) {
            iSurgeon.surgeon$dispatch("-775708075", new Object[]{this});
            return;
        }
        HashMap map = this.f36963a;
        if (map != null) {
            map.clear();
        }
    }

    public View _$_findCachedViewById(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1053033885")) {
            return (View) iSurgeon.surgeon$dispatch("1053033885", new Object[]{this, Integer.valueOf(i12)});
        }
        if (this.f36963a == null) {
            this.f36963a = new HashMap();
        }
        View view = (View) this.f36963a.get(Integer.valueOf(i12));
        if (view != null) {
            return view;
        }
        View viewFindViewById = findViewById(i12);
        this.f36963a.put(Integer.valueOf(i12), viewFindViewById);
        return viewFindViewById;
    }

    public final void setViewModel(@NotNull a vm2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-120363406")) {
            iSurgeon.surgeon$dispatch("-120363406", new Object[]{this, vm2});
            return;
        }
        i.f(vm2, "vm");
        TextView fias_suggest_warning_test = (TextView) _$_findCachedViewById(2131363439);
        i.e(fias_suggest_warning_test, "fias_suggest_warning_test");
        fias_suggest_warning_test.setText(getContext().getString(vm2.a()));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FiasSuggestWarningView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        i.f(context, "context");
        View.inflate(context, 2131559989, this);
    }
}
