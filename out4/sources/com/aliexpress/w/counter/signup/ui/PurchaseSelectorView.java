package com.aliexpress.w.counter.signup.ui;

import android.content.Context;
import android.graphics.Color;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import bd1.a;
import bd1.b;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.cart.anc.biz.components.uni_productitem.f;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.i;
import kv1.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J?\u0010\u0010\u001a\u00020\f2\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\u0014\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/aliexpress/w/counter/signup/ui/PurchaseSelectorView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "Lcom/aliexpress/w/counter/signup/ui/DTO4PurchaseSelectorItem;", "data", "Lkotlin/Function1;", "Lkotlin/l;", "action", "", "selectKey", "setData", "(Ljava/util/List;Lkv1/l;Ljava/lang/String;)V", "module_counter_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class PurchaseSelectorView extends FrameLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final a a;

    @Nullable
    public l<? super DTO4PurchaseSelectorItem, kotlin.l> b;

    /* JADX WARN: Illegal instructions before constructor call */
    @JvmOverloads
    public PurchaseSelectorView(@NotNull Context context) {
        i.f(context, "context");
        AttributeSet attributeSet = null;
        this(context, attributeSet, 2, attributeSet);
    }

    public static void a(PurchaseSelectorView purchaseSelectorView, DTO4PurchaseSelectorItem dTO4PurchaseSelectorItem, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-612737482")) {
            iSurgeon.surgeon$dispatch("-612737482", new Object[]{purchaseSelectorView, dTO4PurchaseSelectorItem, view});
            return;
        }
        i.f(purchaseSelectorView, "this$0");
        i.f(dTO4PurchaseSelectorItem, "$dto");
        l<? super DTO4PurchaseSelectorItem, kotlin.l> lVar = purchaseSelectorView.b;
        if (lVar != null) {
        }
    }

    public static /* synthetic */ void setData$default(PurchaseSelectorView purchaseSelectorView, List list, l lVar, String str, int i, Object obj) {
        if ((i & 4) != 0) {
            str = null;
        }
        purchaseSelectorView.setData(list, lVar, str);
    }

    public final void b(b bVar, DTO4PurchaseSelectorItem dTO4PurchaseSelectorItem) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1328440054")) {
            iSurgeon.surgeon$dispatch("1328440054", new Object[]{this, bVar, dTO4PurchaseSelectorItem});
            return;
        }
        bVar.b.load(dTO4PurchaseSelectorItem.getBgImgUrl());
        bVar.f.load(dTO4PurchaseSelectorItem.getTipImgUrl());
        bVar.e.setText(dTO4PurchaseSelectorItem.getTip());
        String title = dTO4PurchaseSelectorItem.getTitle();
        TextView textView = bVar.g;
        textView.setText(title);
        String desc = dTO4PurchaseSelectorItem.getDesc();
        TextView textView2 = bVar.d;
        textView2.setText(desc);
        String content = dTO4PurchaseSelectorItem.getContent();
        TextView textView3 = bVar.c;
        textView3.setText(content);
        try {
            obj = Result.constructor-impl(Integer.valueOf(Color.parseColor(dTO4PurchaseSelectorItem.getTextColor())));
        } catch (Throwable th) {
            obj = Result.constructor-impl(g.a(th));
        }
        if (Result.isFailure-impl(obj)) {
            obj = null;
        }
        Integer num = (Integer) obj;
        if (num != null) {
            textView.setTextColor(num.intValue());
            textView2.setTextColor(num.intValue());
            textView3.setTextColor(num.intValue());
        }
        bVar.b().setOnClickListener(new f(this, dTO4PurchaseSelectorItem, 4));
    }

    public final void setData(@Nullable List<DTO4PurchaseSelectorItem> data, @Nullable l<? super DTO4PurchaseSelectorItem, kotlin.l> action, @Nullable String selectKey) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-191459620")) {
            iSurgeon.surgeon$dispatch("-191459620", new Object[]{this, data, action, selectKey});
            return;
        }
        if (data == null || data.size() < 2) {
            setVisibility(8);
            return;
        }
        setVisibility(0);
        a aVar = this.a;
        b bVar = aVar.a;
        i.e(bVar, "mBinding.selectOne");
        b(bVar, data.get(0));
        b bVar2 = aVar.b;
        i.e(bVar2, "mBinding.selectTwo");
        b(bVar2, data.get(1));
        this.b = action;
    }

    public /* synthetic */ PurchaseSelectorView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public PurchaseSelectorView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        i.f(context, "context");
        a aVarA = a.a(LayoutInflater.from(context), this);
        i.e(aVarA, "inflate(LayoutInflater.from(context), this, true)");
        this.a = aVarA;
    }
}
