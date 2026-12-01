package com.aliexpress.w.library.widget;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.w.library.page.home.bean.CreditCardOperations;
import com.aliexpress.w.library.page.home.component.card2.CardViewHolder$onBindImpl$1$3$1;
import java.util.List;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@SourceDebugExtension({"SMAP\nCardManagerPopupWindow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CardManagerPopupWindow.kt\ncom/aliexpress/w/library/widget/CardManagerPopupWindow\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,60:1\n1855#2,2:61\n*S KotlinDebug\n*F\n+ 1 CardManagerPopupWindow.kt\ncom/aliexpress/w/library/widget/CardManagerPopupWindow\n*L\n35#1:61,2\n*E\n"})
public final class b extends PopupWindow {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final Context a;

    @NotNull
    public final hd1.g b;

    @Nullable
    public CardViewHolder$onBindImpl$1$3$1 c;

    public b(@NotNull Context context, @NotNull List<CreditCardOperations> list) {
        TextView textView;
        this.a = context;
        setContentView(LayoutInflater.from(context).inflate(2131560035, (ViewGroup) null, false));
        hd1.g gVarA = hd1.g.a(getContentView());
        kotlin.jvm.internal.i.e(gVarA, "bind(contentView)");
        this.b = gVarA;
        getContentView().setLayoutParams(new ViewGroup.LayoutParams(com.aliexpress.service.utils.a.a(context, 100.0f), -2));
        setOutsideTouchable(true);
        for (final CreditCardOperations creditCardOperations : list) {
            String text = creditCardOperations.getText();
            text = text == null ? "" : text;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-514233092")) {
                textView = (TextView) iSurgeon.surgeon$dispatch("-514233092", new Object[]{this, text});
            } else {
                Context context2 = this.a;
                TextView textView2 = new TextView(context2);
                textView2.setLayoutParams(new ViewGroup.LayoutParams(-1, com.aliexpress.service.utils.a.a(context2, 40.0f)));
                textView2.setGravity(17);
                textView2.setTextSize(12.0f);
                textView2.setTextColor(Color.parseColor("#222222"));
                textView2.setText(text);
                textView = textView2;
            }
            textView.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.w.library.widget.a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    b.a(this.a, creditCardOperations, view);
                }
            });
            this.b.a.addView(textView);
        }
    }

    public static void a(b bVar, CreditCardOperations creditCardOperations, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "816493273")) {
            iSurgeon.surgeon$dispatch("816493273", new Object[]{bVar, creditCardOperations, view});
            return;
        }
        kotlin.jvm.internal.i.f(bVar, "this$0");
        CardViewHolder$onBindImpl$1$3$1 cardViewHolder$onBindImpl$1$3$1 = bVar.c;
        if (cardViewHolder$onBindImpl$1$3$1 != null) {
            cardViewHolder$onBindImpl$1$3$1.invoke(creditCardOperations);
        }
    }

    public final void b(@NotNull CardViewHolder$onBindImpl$1$3$1 cardViewHolder$onBindImpl$1$3$1) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "72898995")) {
            iSurgeon.surgeon$dispatch("72898995", new Object[]{this, cardViewHolder$onBindImpl$1$3$1});
        } else {
            this.c = cardViewHolder$onBindImpl$1$3$1;
        }
    }
}
