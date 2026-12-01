package com.alibaba.global.payment.ui.widgets;

import android.content.Context;
import android.content.DialogInterface;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.appcompat.app.AlertDialog;
import com.ahe.android.hybridengine.feature.snapshot.model.AHESnapshotModel;
import com.alibaba.global.payment.ui.pojo.SelectInputFieldData;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.ktx.arch.AppKtKt;
import com.aliexpress.android.moduleaisku.legacy.detail.data.sku.GalaxySKUPropertyValue;
import com.aliexpress.module.global.payment.floor.widgets.BillAddressView;
import com.aliexpress.w.counter.signup.components2.submitBtmButton.SubmitButtonWithCheckVH;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\t\u0018\u00002\u00020\u00012\u00020\u0002B'\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ!\u0010\u000f\u001a\u00020\r2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0018\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0019\u0010\u0017R)\u0010 \u001a\u0010\u0012\f\u0012\n \u001b*\u0004\u0018\u00010\f0\f0\u001a8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR$\u0010'\u001a\u00020!2\u0006\u0010\"\u001a\u00020!8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u0013\u0010)\u001a\u0004\u0018\u00010!8F¢\u0006\u0006\u001a\u0004\b(\u0010&¨\u0006*"}, d2 = {"Lcom/alibaba/global/payment/ui/widgets/SelectInputLayout;", "Landroid/widget/FrameLayout;", CodeInputView.EMPTY_TEXT, "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", CodeInputView.EMPTY_TEXT, "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lkotlin/Function1;", "Lcom/alibaba/global/payment/ui/pojo/SelectInputFieldData$SelectItem;", "Lkotlin/l;", "listener", "setListener", "(Lkv1/l;)V", "Lcom/alibaba/global/payment/ui/pojo/SelectInputFieldData;", "fieldData", "setSelectInputFieldData", "(Lcom/alibaba/global/payment/ui/pojo/SelectInputFieldData;)V", CodeInputView.EMPTY_TEXT, "checkValid", "()Z", "hasData", "isMyInputFocused", "Landroid/widget/ArrayAdapter;", "kotlin.jvm.PlatformType", AHESnapshotModel.KEY_H, "Lkotlin/e;", "getSpinnerAdapter", "()Landroid/widget/ArrayAdapter;", "spinnerAdapter", CodeInputView.EMPTY_TEXT, "<set-?>", "j", "Ljava/lang/String;", "getSelectedId", "()Ljava/lang/String;", "selectedId", "getSelectedTitle", "selectedTitle", "global-payment-ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSelectInputLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SelectInputLayout.kt\ncom/alibaba/global/payment/ui/widgets/SelectInputLayout\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,134:1\n1#2:135\n350#3,7:136\n350#3,7:143\n*S KotlinDebug\n*F\n+ 1 SelectInputLayout.kt\ncom/alibaba/global/payment/ui/widgets/SelectInputLayout\n*L\n85#1:136,7\n93#1:143,7\n*E\n"})
public final class SelectInputLayout extends FrameLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public final TextView f12198a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final TextView f12199b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final TextView f12200c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public final TextView f12201d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public final View f12202e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    public SelectInputFieldData f12203f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    public List<? extends SelectInputFieldData.SelectItem> f12204g;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final kotlin.e spinnerAdapter;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    public kv1.l<? super SelectInputFieldData.SelectItem, kotlin.l> f12206i;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public String selectedId;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SelectInputLayout(@NotNull Context context) {
        this(context, null, 0, 6, null);
        kotlin.jvm.internal.i.f(context, "context");
    }

    public static void a(final List list, final SelectInputLayout selectInputLayout, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "903216500")) {
            iSurgeon.surgeon$dispatch("903216500", new Object[]{list, selectInputLayout, view});
            return;
        }
        kotlin.jvm.internal.i.f(list, "$list");
        Iterator it = list.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            if (kotlin.jvm.internal.i.a(selectInputLayout.selectedId, ((SelectInputFieldData.SelectItem) it.next()).id)) {
                view.setFocusable(true);
                view.setFocusableInTouchMode(true);
                view.requestFocus();
                view.setFocusable(false);
                view.setFocusableInTouchMode(false);
                new AlertDialog.Builder(selectInputLayout.getContext()).setSingleChoiceItems(selectInputLayout.getSpinnerAdapter(), i10, new DialogInterface.OnClickListener() { // from class: com.alibaba.global.payment.ui.widgets.o1
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i11) {
                        SelectInputLayout.b(this.f12415a, list, dialogInterface, i11);
                    }
                }).create().show();
            }
            i10++;
        }
        i10 = -1;
        view.setFocusable(true);
        view.setFocusableInTouchMode(true);
        view.requestFocus();
        view.setFocusable(false);
        view.setFocusableInTouchMode(false);
        new AlertDialog.Builder(selectInputLayout.getContext()).setSingleChoiceItems(selectInputLayout.getSpinnerAdapter(), i10, new DialogInterface.OnClickListener() { // from class: com.alibaba.global.payment.ui.widgets.o1
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i11) {
                SelectInputLayout.b(this.f12415a, list, dialogInterface, i11);
            }
        }).create().show();
    }

    public static void b(SelectInputLayout selectInputLayout, List list, DialogInterface dialogInterface, int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1036909104")) {
            iSurgeon.surgeon$dispatch("-1036909104", new Object[]{selectInputLayout, list, dialogInterface, Integer.valueOf(i10)});
            return;
        }
        kotlin.jvm.internal.i.f(list, "$list");
        String str = ((SelectInputFieldData.SelectItem) list.get(i10)).id;
        if (str == null) {
            str = CodeInputView.EMPTY_TEXT;
        }
        selectInputLayout.selectedId = str;
        TextView textView = selectInputLayout.f12201d;
        if (textView != null) {
            textView.setText(((SelectInputFieldData.SelectItem) list.get(i10)).title);
        }
        kv1.l<? super SelectInputFieldData.SelectItem, kotlin.l> lVar = selectInputLayout.f12206i;
        if (lVar != null) {
            Object obj = list.get(i10);
            kotlin.jvm.internal.i.e(obj, "list[which]");
            lVar.invoke(obj);
        }
        dialogInterface.dismiss();
    }

    private final ArrayAdapter<SelectInputFieldData.SelectItem> getSpinnerAdapter() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-583197955") ? (ArrayAdapter) iSurgeon.surgeon$dispatch("-583197955", new Object[]{this}) : (ArrayAdapter) this.spinnerAdapter.getValue();
    }

    public boolean checkValid() {
        TextView textView = this.f12200c;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1401061023")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1401061023", new Object[]{this})).booleanValue();
        }
        if (kotlin.text.w.E(this.selectedId)) {
            if (textView != null) {
                textView.setVisibility(0);
            }
            return false;
        }
        if (textView != null) {
            textView.setVisibility(8);
        }
        return true;
    }

    @NotNull
    public final String getSelectedId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1379638547") ? (String) iSurgeon.surgeon$dispatch("1379638547", new Object[]{this}) : this.selectedId;
    }

    @Nullable
    public final String getSelectedTitle() {
        List<SelectInputFieldData.SelectItem> list;
        Object next;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "512459606")) {
            return (String) iSurgeon.surgeon$dispatch("512459606", new Object[]{this});
        }
        SelectInputFieldData selectInputFieldData = this.f12203f;
        if (selectInputFieldData != null && (list = selectInputFieldData.selectList) != null) {
            Iterator<T> it = list.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!kotlin.jvm.internal.i.a(((SelectInputFieldData.SelectItem) next).id, this.selectedId));
            SelectInputFieldData.SelectItem selectItem = (SelectInputFieldData.SelectItem) next;
            if (selectItem != null) {
                return selectItem.title;
            }
        }
        return null;
    }

    public boolean hasData() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-961815847") ? ((Boolean) iSurgeon.surgeon$dispatch("-961815847", new Object[]{this})).booleanValue() : true ^ kotlin.text.w.E(this.selectedId);
    }

    public boolean isMyInputFocused() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "146913778")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("146913778", new Object[]{this})).booleanValue();
        }
        return false;
    }

    public final void setListener(@NotNull kv1.l<? super SelectInputFieldData.SelectItem, kotlin.l> listener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1035544457")) {
            iSurgeon.surgeon$dispatch("1035544457", new Object[]{this, listener});
        } else {
            kotlin.jvm.internal.i.f(listener, "listener");
            this.f12206i = listener;
        }
    }

    public final void setSelectInputFieldData(@NotNull SelectInputFieldData fieldData) {
        TextView textView = this.f12201d;
        TextView textView2 = this.f12199b;
        TextView textView3 = this.f12198a;
        final int i10 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1954101446")) {
            iSurgeon.surgeon$dispatch("1954101446", new Object[]{this, fieldData});
            return;
        }
        kotlin.jvm.internal.i.f(fieldData, "fieldData");
        this.f12203f = fieldData;
        String str = fieldData.selectId;
        if (str == null) {
            str = CodeInputView.EMPTY_TEXT;
        }
        this.selectedId = str;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-904106484")) {
            iSurgeon2.surgeon$dispatch("-904106484", new Object[]{this});
            return;
        }
        SelectInputFieldData selectInputFieldData = this.f12203f;
        if (selectInputFieldData != null) {
            String str2 = selectInputFieldData.title;
            if (str2 != null && !kotlin.text.w.E(str2)) {
                if (textView3 != null) {
                    textView3.setVisibility(0);
                }
                if (textView3 != null) {
                    textView3.setText(selectInputFieldData.title);
                }
            } else if (textView3 != null) {
                textView3.setVisibility(8);
            }
            String str3 = selectInputFieldData.description;
            if (str3 != null && !kotlin.text.w.E(str3)) {
                if (textView2 != null) {
                    textView2.setVisibility(0);
                }
                if (textView2 != null) {
                    textView2.setText(selectInputFieldData.description);
                }
            } else if (textView2 != null) {
                textView2.setVisibility(8);
            }
            TextView textView4 = this.f12200c;
            if (textView4 != null) {
                textView4.setText(selectInputFieldData.emptyMsg);
            }
            if (textView != null) {
                textView.setHint(selectInputFieldData.hint);
            }
            final List<SelectInputFieldData.SelectItem> list = selectInputFieldData.selectList;
            if (list != null) {
                this.f12204g = list;
                Iterator<SelectInputFieldData.SelectItem> it = list.iterator();
                int i11 = 0;
                while (true) {
                    if (!it.hasNext()) {
                        i11 = -1;
                        break;
                    } else if (kotlin.jvm.internal.i.a(this.selectedId, it.next().id)) {
                        break;
                    } else {
                        i11++;
                    }
                }
                if (i11 >= 0 && textView != null) {
                    textView.setText(list.get(i11).title);
                }
                View view = this.f12202e;
                if (view != null) {
                    view.setOnClickListener(new View.OnClickListener() { // from class: com.alibaba.global.payment.ui.widgets.n1
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            switch (i10) {
                                case 0:
                                    SelectInputLayout.a((List) list, (SelectInputLayout) this, view2);
                                    break;
                                case 1:
                                    com.aliexpress.android.moduleaisku.ui.component.propview.horizonalns.d.b.W((com.aliexpress.android.moduleaisku.ui.component.propview.horizonalns.d) list, (GalaxySKUPropertyValue) this, view2);
                                    break;
                                case 2:
                                    SubmitButtonWithCheckVH.V((com.aliexpress.w.counter.signup.components2.submitBtmButton.c) list, (SubmitButtonWithCheckVH) this, view2);
                                    break;
                                default:
                                    BillAddressView.k((Context) list, (BillAddressView) this, view2);
                                    break;
                            }
                        }
                    });
                }
            }
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SelectInputLayout(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        kotlin.jvm.internal.i.f(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SelectInputLayout(@NotNull final Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        kotlin.jvm.internal.i.f(context, "context");
        this.spinnerAdapter = AppKtKt.a(new kv1.a<ArrayAdapter<SelectInputFieldData.SelectItem>>() { // from class: com.alibaba.global.payment.ui.widgets.SelectInputLayout$spinnerAdapter$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final ArrayAdapter<SelectInputFieldData.SelectItem> m234invoke() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "1295976647")) {
                    return (ArrayAdapter) iSurgeon.surgeon$dispatch("1295976647", new Object[]{this});
                }
                Context context2 = context;
                EmptyList emptyList = this.f12204g;
                if (emptyList == null) {
                    emptyList = EmptyList.INSTANCE;
                }
                return new ArrayAdapter<>(context2, 2131560435, (List) emptyList);
            }
        });
        this.selectedId = CodeInputView.EMPTY_TEXT;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1897316447")) {
            iSurgeon.surgeon$dispatch("-1897316447", new Object[]{this});
            return;
        }
        LayoutInflater.from(getContext()).inflate(2131560427, (ViewGroup) this, true);
        this.f12198a = (TextView) findViewById(2131368049);
        this.f12199b = (TextView) findViewById(2131368048);
        this.f12200c = (TextView) findViewById(2131368050);
        this.f12201d = (TextView) findViewById(2131366296);
        this.f12202e = findViewById(2131366295);
    }

    public /* synthetic */ SelectInputLayout(Context context, AttributeSet attributeSet, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }
}
