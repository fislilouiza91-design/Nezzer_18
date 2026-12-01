package com.alibaba.aliexpresshd.home.ui;

import android.content.Context;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatTextView;
import com.alibaba.analytics.core.model.Log;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.text.MessageFormat;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/alibaba/aliexpresshd/home/ui/CountDownView;", "Landroidx/appcompat/widget/AppCompatTextView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", CodeInputView.EMPTY_TEXT, "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", Log.FIELD_NAME_TIME, "Lkotlin/l;", "startCountDown", "(I)V", "cancel", "()V", "home-entrance_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class CountDownView extends AppCompatTextView {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public a f8470a;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public CountDownView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        kotlin.jvm.internal.i.f(context, "context");
    }

    public static void a(CountDownView countDownView, int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-49685074")) {
            iSurgeon.surgeon$dispatch("-49685074", new Object[]{countDownView, Integer.valueOf(i10)});
        } else {
            countDownView.startCountDown(i10 - 1);
        }
    }

    public void _$_clearFindViewByIdCache() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1455030545")) {
            iSurgeon.surgeon$dispatch("1455030545", new Object[]{this});
        }
    }

    public final void cancel() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1710588192")) {
            iSurgeon.surgeon$dispatch("1710588192", new Object[]{this});
            return;
        }
        a aVar = this.f8470a;
        if (aVar == null) {
            return;
        }
        getHandler().removeCallbacks(aVar);
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [com.alibaba.aliexpresshd.home.ui.a, java.lang.Runnable] */
    public final void startCountDown(final int time) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-336749064")) {
            iSurgeon.surgeon$dispatch("-336749064", new Object[]{this, Integer.valueOf(time)});
            return;
        }
        if (time <= 0) {
            setVisibility(8);
            return;
        }
        setText(MessageFormat.format(com.aidc.immortal.a.f6247a.getString(2131891156), Integer.valueOf(time)));
        setVisibility(0);
        ?? r1 = new Runnable() { // from class: com.alibaba.aliexpresshd.home.ui.a
            @Override // java.lang.Runnable
            public final void run() {
                CountDownView.a(this.f8496a, time);
            }
        };
        this.f8470a = r1;
        kotlin.l lVar = kotlin.l.a;
        postDelayed(r1, 1000L);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public CountDownView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        kotlin.jvm.internal.i.f(context, "context");
    }

    public /* synthetic */ CountDownView(Context context, AttributeSet attributeSet, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public CountDownView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        kotlin.jvm.internal.i.f(context, "context");
    }
}
