package com.aliexpress.module.shippingaddress.view.ultron.aer.fias.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.alibaba.aliexpress.android.search.util.event.SearchEventType;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001\u0011B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u001b\u0010\u000f\u001a\u00020\n2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\n0\r¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"Lcom/aliexpress/module/shippingaddress/view/ultron/aer/fias/view/FiasSuggestEmptyView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lcom/aliexpress/module/shippingaddress/view/ultron/aer/fias/view/FiasSuggestEmptyView$a;", "vm", "Lkotlin/l;", "setViewModel", "(Lcom/aliexpress/module/shippingaddress/view/ultron/aer/fias/view/FiasSuggestEmptyView$a;)V", "Lkotlin/Function0;", SearchEventType.BUS_CARD_ON_CLICK, "setOnActionClickListener", "(Lkv1/a;)V", "a", "module-shipping-address_release"}, k = 1, mv = {1, 4, 2})
public final class FiasSuggestEmptyView extends FrameLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public HashMap f36958a;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @NotNull
        public static final C0328a f36959d = new C0328a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f36960a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f36961b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @Nullable
        public final Integer f36962c;

        /* JADX INFO: renamed from: com.aliexpress.module.shippingaddress.view.ultron.aer.fias.view.FiasSuggestEmptyView$a$a, reason: collision with other inner class name */
        public static final class C0328a {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @NotNull
            public final a a() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-1403445344") ? (a) iSurgeon.surgeon$dispatch("-1403445344", new Object[]{this}) : new a(2131887796, 2131887794, 2131887795);
            }

            @NotNull
            public final a b() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "300322869") ? (a) iSurgeon.surgeon$dispatch("300322869", new Object[]{this}) : new a(2131887785, 2131887784, 2131887791);
            }

            @NotNull
            public final a c() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "174436513") ? (a) iSurgeon.surgeon$dispatch("174436513", new Object[]{this}) : new a(2131887796, 2131887787, null);
            }

            @NotNull
            public final a d() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-800988767") ? (a) iSurgeon.surgeon$dispatch("-800988767", new Object[]{this}) : new a(2131887789, 2131887788, 2131887791);
            }
        }

        public a(int i12, int i13, @Nullable Integer num) {
            this.f36960a = i12;
            this.f36961b = i13;
            this.f36962c = num;
        }

        @Nullable
        public final Integer a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "2011341043") ? (Integer) iSurgeon.surgeon$dispatch("2011341043", new Object[]{this}) : this.f36962c;
        }

        public final int b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1853636490") ? ((Integer) iSurgeon.surgeon$dispatch("1853636490", new Object[]{this})).intValue() : this.f36961b;
        }

        public final int c() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-292319978") ? ((Integer) iSurgeon.surgeon$dispatch("-292319978", new Object[]{this})).intValue() : this.f36960a;
        }
    }

    public /* synthetic */ FiasSuggestEmptyView(Context context, AttributeSet attributeSet, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i12 & 2) != 0 ? null : attributeSet);
    }

    public void _$_clearFindViewByIdCache() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1310596346")) {
            iSurgeon.surgeon$dispatch("-1310596346", new Object[]{this});
            return;
        }
        HashMap map = this.f36958a;
        if (map != null) {
            map.clear();
        }
    }

    public View _$_findCachedViewById(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-868733748")) {
            return (View) iSurgeon.surgeon$dispatch("-868733748", new Object[]{this, Integer.valueOf(i12)});
        }
        if (this.f36958a == null) {
            this.f36958a = new HashMap();
        }
        View view = (View) this.f36958a.get(Integer.valueOf(i12));
        if (view != null) {
            return view;
        }
        View viewFindViewById = findViewById(i12);
        this.f36958a.put(Integer.valueOf(i12), viewFindViewById);
        return viewFindViewById;
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [com.aliexpress.module.shippingaddress.view.ultron.aer.fias.view.FiasSuggestEmptyView$setOnActionClickListener$1] */
    public final void setOnActionClickListener(@NotNull final kv1.a<l> onClick) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1765573927")) {
            iSurgeon.surgeon$dispatch("1765573927", new Object[]{this, onClick});
            return;
        }
        i.f(onClick, "onClick");
        TextView fias_empty_result_apply_current_input = (TextView) _$_findCachedViewById(2131363436);
        i.e(fias_empty_result_apply_current_input, "fias_empty_result_apply_current_input");
        com.aliexpress.module.shippingaddress.view.ultron.aer.fias.autocomplete.l.b(fias_empty_result_apply_current_input, new kv1.a<l>() { // from class: com.aliexpress.module.shippingaddress.view.ultron.aer.fias.view.FiasSuggestEmptyView.setOnActionClickListener.1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(0);
            }

            @Override // kv1.a
            public /* bridge */ /* synthetic */ l invoke() {
                invoke2();
                return l.f58020a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-1197941931")) {
                    iSurgeon2.surgeon$dispatch("-1197941931", new Object[]{this});
                } else {
                    onClick.invoke();
                }
            }
        });
    }

    public final void setViewModel(@NotNull a vm2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2145773744")) {
            iSurgeon.surgeon$dispatch("-2145773744", new Object[]{this, vm2});
            return;
        }
        i.f(vm2, "vm");
        TextView fias_empty_result_title = (TextView) _$_findCachedViewById(2131363438);
        i.e(fias_empty_result_title, "fias_empty_result_title");
        fias_empty_result_title.setText(getContext().getString(vm2.c()));
        TextView fias_empty_result_description = (TextView) _$_findCachedViewById(2131363437);
        i.e(fias_empty_result_description, "fias_empty_result_description");
        fias_empty_result_description.setText(getContext().getString(vm2.b()));
        Integer numA = vm2.a();
        String string = numA != null ? getContext().getString(numA.intValue()) : null;
        if (string == null || string.length() <= 0) {
            TextView fias_empty_result_apply_current_input = (TextView) _$_findCachedViewById(2131363436);
            i.e(fias_empty_result_apply_current_input, "fias_empty_result_apply_current_input");
            fias_empty_result_apply_current_input.setVisibility(8);
        } else {
            TextView fias_empty_result_apply_current_input2 = (TextView) _$_findCachedViewById(2131363436);
            i.e(fias_empty_result_apply_current_input2, "fias_empty_result_apply_current_input");
            fias_empty_result_apply_current_input2.setVisibility(0);
            TextView fias_empty_result_apply_current_input3 = (TextView) _$_findCachedViewById(2131363436);
            i.e(fias_empty_result_apply_current_input3, "fias_empty_result_apply_current_input");
            fias_empty_result_apply_current_input3.setText(string);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FiasSuggestEmptyView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        i.f(context, "context");
        View.inflate(context, 2131559986, this);
    }
}
