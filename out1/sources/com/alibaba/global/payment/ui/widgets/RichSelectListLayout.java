package com.alibaba.global.payment.ui.widgets;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import com.alibaba.global.payment.ui.pojo.RichSelectListFieldData;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\t\u0018\u00002\u00020\u00012\u00020\u0002B'\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ!\u0010\u000f\u001a\u00020\r2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0018\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0019\u0010\u0017R(\u0010 \u001a\u0004\u0018\u00010\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0013\u0010\"\u001a\u0004\u0018\u00010\u001a8F¢\u0006\u0006\u001a\u0004\b!\u0010\u001f¨\u0006#"}, d2 = {"Lcom/alibaba/global/payment/ui/widgets/RichSelectListLayout;", "Landroid/widget/FrameLayout;", CodeInputView.EMPTY_TEXT, "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", CodeInputView.EMPTY_TEXT, "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lkotlin/Function1;", "Lcom/alibaba/global/payment/ui/pojo/RichSelectListFieldData$Item;", "Lkotlin/l;", "listener", "setListener", "(Lkv1/l;)V", "Lcom/alibaba/global/payment/ui/pojo/RichSelectListFieldData;", "fieldData", "setSelectListFieldData", "(Lcom/alibaba/global/payment/ui/pojo/RichSelectListFieldData;)V", CodeInputView.EMPTY_TEXT, "checkValid", "()Z", "hasData", "isMyInputFocused", CodeInputView.EMPTY_TEXT, "<set-?>", "g", "Ljava/lang/String;", "getSelectedId", "()Ljava/lang/String;", "selectedId", "getSelectedTitle", "selectedTitle", "global-payment-ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRichSelectListLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RichSelectListLayout.kt\ncom/alibaba/global/payment/ui/widgets/RichSelectListLayout\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,164:1\n1#2:165\n1855#3:166\n1855#3,2:167\n1856#3:169\n*S KotlinDebug\n*F\n+ 1 RichSelectListLayout.kt\ncom/alibaba/global/payment/ui/widgets/RichSelectListLayout\n*L\n91#1:166\n113#1:167,2\n91#1:169\n*E\n"})
public final class RichSelectListLayout extends FrameLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public final TextView f12191a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final TextView f12192b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final TextView f12193c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public final LinearLayout f12194d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public RichSelectListFieldData f12195e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    public kv1.l<? super RichSelectListFieldData.Item, kotlin.l> f12196f;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    @Nullable
    public String selectedId;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public RichSelectListLayout(@NotNull Context context) {
        this(context, null, 0, 6, null);
        kotlin.jvm.internal.i.f(context, "context");
    }

    public static void a(RichSelectListLayout richSelectListLayout, RichSelectListFieldData.Item item, View view, View view2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-158824030")) {
            iSurgeon.surgeon$dispatch("-158824030", new Object[]{richSelectListLayout, item, view, view2});
            return;
        }
        String str = item.id;
        if (str == null) {
            str = CodeInputView.EMPTY_TEXT;
        }
        richSelectListLayout.selectedId = str;
        LinearLayout linearLayout = richSelectListLayout.f12194d;
        if (linearLayout != null) {
            RichSelectListLayout$initViewWithData$1$1$1$5$1 richSelectListLayout$initViewWithData$1$1$1$5$1 = new kv1.l<View, kotlin.l>() { // from class: com.alibaba.global.payment.ui.widgets.RichSelectListLayout$initViewWithData$1$1$1$5$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((View) obj);
                    return kotlin.l.a;
                }

                public final void invoke(@NotNull View view3) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-1482938001")) {
                        iSurgeon2.surgeon$dispatch("-1482938001", new Object[]{this, view3});
                    } else {
                        kotlin.jvm.internal.i.f(view3, "it");
                        view3.setSelected(false);
                    }
                }
            };
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-1324593914")) {
                iSurgeon2.surgeon$dispatch("-1324593914", new Object[]{richSelectListLayout, linearLayout, richSelectListLayout$initViewWithData$1$1$1$5$1});
            } else {
                int childCount = linearLayout.getChildCount();
                for (int i10 = 0; i10 < childCount; i10++) {
                    View childAt = linearLayout.getChildAt(i10);
                    kotlin.jvm.internal.i.e(childAt, "getChildAt(i)");
                    richSelectListLayout$initViewWithData$1$1$1$5$1.invoke(childAt);
                }
            }
        }
        view.setSelected(true);
        kv1.l<? super RichSelectListFieldData.Item, kotlin.l> lVar = richSelectListLayout.f12196f;
        if (lVar != null) {
            lVar.invoke(item);
        }
    }

    public boolean checkValid() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "742889007")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("742889007", new Object[]{this})).booleanValue();
        }
        String str = this.selectedId;
        return str != null && (kotlin.text.w.E(str) ^ true);
    }

    @Nullable
    public final String getSelectedId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "524893921") ? (String) iSurgeon.surgeon$dispatch("524893921", new Object[]{this}) : this.selectedId;
    }

    @Nullable
    public final String getSelectedTitle() {
        List<RichSelectListFieldData.Item> list;
        Object next;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1676404424")) {
            return (String) iSurgeon.surgeon$dispatch("1676404424", new Object[]{this});
        }
        RichSelectListFieldData richSelectListFieldData = this.f12195e;
        if (richSelectListFieldData != null && (list = richSelectListFieldData.selectItemList) != null) {
            Iterator<T> it = list.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!kotlin.jvm.internal.i.a(((RichSelectListFieldData.Item) next).id, this.selectedId));
            RichSelectListFieldData.Item item = (RichSelectListFieldData.Item) next;
            if (item != null) {
                return item.title;
            }
        }
        return null;
    }

    public boolean hasData() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1275025205")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1275025205", new Object[]{this})).booleanValue();
        }
        String str = this.selectedId;
        return str != null && (kotlin.text.w.E(str) ^ true);
    }

    public boolean isMyInputFocused() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1762624448")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1762624448", new Object[]{this})).booleanValue();
        }
        return false;
    }

    public final void setListener(@NotNull kv1.l<? super RichSelectListFieldData.Item, kotlin.l> listener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "168911995")) {
            iSurgeon.surgeon$dispatch("168911995", new Object[]{this, listener});
        } else {
            kotlin.jvm.internal.i.f(listener, "listener");
            this.f12196f = listener;
        }
    }

    public final void setSelectListFieldData(@NotNull RichSelectListFieldData fieldData) {
        kotlin.l lVar;
        dp0.f fVar;
        RichSelectListFieldData.Item item;
        LinearLayout linearLayout = this.f12194d;
        TextView textView = this.f12193c;
        TextView textView2 = this.f12192b;
        TextView textView3 = this.f12191a;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2065811196")) {
            iSurgeon.surgeon$dispatch("2065811196", new Object[]{this, fieldData});
            return;
        }
        kotlin.jvm.internal.i.f(fieldData, "fieldData");
        this.f12195e = fieldData;
        String str = fieldData.selectedId;
        if (str == null) {
            List<RichSelectListFieldData.Item> list = fieldData.selectItemList;
            str = (list == null || (item = (RichSelectListFieldData.Item) kotlin.collections.y.J(0, list)) == null) ? null : item.id;
        }
        this.selectedId = str;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1481322586")) {
            iSurgeon2.surgeon$dispatch("1481322586", new Object[]{this});
            return;
        }
        RichSelectListFieldData richSelectListFieldData = this.f12195e;
        if (richSelectListFieldData != null) {
            String str2 = richSelectListFieldData.title;
            if (str2 != null && !kotlin.text.w.E(str2)) {
                if (textView3 != null) {
                    textView3.setVisibility(0);
                }
                if (textView3 != null) {
                    textView3.setText(richSelectListFieldData.title);
                }
            } else if (textView3 != null) {
                textView3.setVisibility(8);
            }
            String str3 = richSelectListFieldData.description;
            if (str3 != null && !kotlin.text.w.E(str3)) {
                if (textView2 != null) {
                    textView2.setVisibility(0);
                }
                if (textView2 != null) {
                    textView2.setText(richSelectListFieldData.description);
                }
            } else if (textView2 != null) {
                textView2.setVisibility(8);
            }
            String str4 = richSelectListFieldData.agreement;
            if (str4 != null && !kotlin.text.w.E(str4)) {
                if (textView != null) {
                    textView.setVisibility(0);
                }
                com.alibaba.global.payment.ui.utils.e.c(textView, richSelectListFieldData.agreement);
            } else if (textView != null) {
                textView.setVisibility(8);
            }
            if (linearLayout != null) {
                linearLayout.removeAllViews();
            }
            List<RichSelectListFieldData.Item> list2 = richSelectListFieldData.selectItemList;
            if (list2 != null) {
                LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
                for (final RichSelectListFieldData.Item item2 : list2) {
                    final View viewInflate = layoutInflaterFrom.inflate(2131560421, (ViewGroup) linearLayout, false);
                    ImageView imageView = (ImageView) viewInflate.findViewById(2131364269);
                    if (imageView != null && (fVar = yj.a.f17348b) != null) {
                        fVar.b(imageView, item2.icon);
                    }
                    List<RichSelectListFieldData.Tag> list3 = item2.tags;
                    RichSelectListFieldData.Tag tag = list3 != null ? (RichSelectListFieldData.Tag) kotlin.collections.y.I(list3) : null;
                    TextView textView4 = (TextView) viewInflate.findViewById(2131368040);
                    if (tag == null) {
                        textView4.setVisibility(8);
                    } else {
                        textView4.setText(tag.text);
                        try {
                            String str5 = tag.textColor;
                            if (str5 != null) {
                                textView4.setTextColor(Color.parseColor(str5));
                            }
                            String str6 = tag.bgColor;
                            if (str6 != null) {
                                ViewCompat.r(textView4, ColorStateList.valueOf(Color.parseColor(str6)));
                                lVar = kotlin.l.a;
                            } else {
                                lVar = null;
                            }
                            Result.constructor-impl(lVar);
                        } catch (Throwable th2) {
                            Result.constructor-impl(kotlin.g.a(th2));
                        }
                    }
                    LinearLayout linearLayout2 = (LinearLayout) viewInflate.findViewById(2131363076);
                    List<RichSelectListFieldData.Detail> list4 = item2.details;
                    if (list4 != null) {
                        for (RichSelectListFieldData.Detail detail : list4) {
                            View viewInflate2 = layoutInflaterFrom.inflate(2131560422, (ViewGroup) linearLayout2, false);
                            ((TextView) viewInflate2.findViewById(2131367501)).setText(detail.title);
                            linearLayout2.addView(viewInflate2);
                        }
                    }
                    TextView textView5 = (TextView) viewInflate.findViewById(2131367280);
                    if (TextUtils.isEmpty(item2.description)) {
                        textView5.setVisibility(8);
                    } else {
                        textView5.setText(item2.description);
                    }
                    viewInflate.setSelected(kotlin.jvm.internal.i.a(this.selectedId, item2.id));
                    viewInflate.setOnClickListener(new View.OnClickListener() { // from class: com.alibaba.global.payment.ui.widgets.k1
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            RichSelectListLayout.a(this.f12369a, item2, viewInflate, view);
                        }
                    });
                    ViewGroup.LayoutParams layoutParams = viewInflate.getLayoutParams();
                    if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                        Context context = getContext();
                        kotlin.jvm.internal.i.e(context, "context");
                        ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = com.alibaba.global.payment.sdk.util.h.a(context, 12.0f);
                    }
                    if (linearLayout != null) {
                        linearLayout.addView(viewInflate, layoutParams);
                    }
                }
            }
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public RichSelectListLayout(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        kotlin.jvm.internal.i.f(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public RichSelectListLayout(@NotNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        kotlin.jvm.internal.i.f(context, "context");
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-505510161")) {
            iSurgeon.surgeon$dispatch("-505510161", new Object[]{this});
            return;
        }
        LayoutInflater.from(getContext()).inflate(2131560423, (ViewGroup) this, true);
        this.f12191a = (TextView) findViewById(2131368049);
        this.f12192b = (TextView) findViewById(2131368048);
        this.f12193c = (TextView) findViewById(2131367036);
        this.f12194d = (LinearLayout) findViewById(2131366293);
    }

    public /* synthetic */ RichSelectListLayout(Context context, AttributeSet attributeSet, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }
}
