package com.aliexpress.w.library.widget;

import android.app.Activity;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.alibaba.aliexpress.aeui.iconfont.AEIconFontView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.android.abilitykit.ability.LoadingAbility;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u000f\u001a\u00020\n2\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0011\u001a\u00020\n2\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\r¢\u0006\u0004\b\u0011\u0010\u0010J\u0015\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0016\u001a\u00020\n2\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\r¢\u0006\u0004\b\u0016\u0010\u0010J\u0015\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0017\u0010\u0015¨\u0006\u0018"}, d2 = {"Lcom/aliexpress/w/library/widget/AliExpressWalletActionBar;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "str", "Lkotlin/l;", "setTitle", "(Ljava/lang/String;)V", "Lkotlin/Function0;", "listener", "setSettingOnClickListener", "(Lkv1/a;)V", "setBackOnClickListener", "", LoadingAbility.API_SHOW, "showSetting", "(Z)V", "setHelpCenterOnClickListener", "showHelpCenter", "module-w_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class AliExpressWalletActionBar extends FrameLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final hd1.f a;

    @Nullable
    public kv1.a<kotlin.l> b;

    @Nullable
    public kv1.a<kotlin.l> c;
    public final boolean d;

    public static final class a implements View.OnClickListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ Context b;

        public a(Context context) {
            this.b = context;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(@Nullable View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1222494635")) {
                iSurgeon.surgeon$dispatch("-1222494635", new Object[]{this, view});
                return;
            }
            AliExpressWalletActionBar aliExpressWalletActionBar = AliExpressWalletActionBar.this;
            if (aliExpressWalletActionBar.c != null) {
                kv1.a aVar = aliExpressWalletActionBar.c;
                kotlin.jvm.internal.i.c(aVar);
                aVar.invoke();
            } else {
                Context context = this.b;
                if (context instanceof Activity) {
                    ((Activity) context).finish();
                }
            }
        }
    }

    public static final class b implements View.OnClickListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(@Nullable View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1384253528")) {
                iSurgeon.surgeon$dispatch("1384253528", new Object[]{this, view});
                return;
            }
            kv1.a aVar = AliExpressWalletActionBar.this.b;
            if (aVar != null) {
                aVar.invoke();
            }
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    @JvmOverloads
    public AliExpressWalletActionBar(@NotNull Context context) {
        kotlin.jvm.internal.i.f(context, "context");
        AttributeSet attributeSet = null;
        this(context, attributeSet, 2, attributeSet);
    }

    public static void a(View view, kv1.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-507773834")) {
            iSurgeon.surgeon$dispatch("-507773834", new Object[]{aVar, view});
        } else if (aVar != null) {
            aVar.invoke();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void setHelpCenterOnClickListener$default(AliExpressWalletActionBar aliExpressWalletActionBar, kv1.a aVar, int i, Object obj) {
        if ((i & 1) != 0) {
            aVar = null;
        }
        aliExpressWalletActionBar.setHelpCenterOnClickListener(aVar);
    }

    public final void setBackOnClickListener(@Nullable kv1.a<kotlin.l> listener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2082611862")) {
            iSurgeon.surgeon$dispatch("2082611862", new Object[]{this, listener});
        } else {
            this.c = listener;
        }
    }

    public final void setHelpCenterOnClickListener(@Nullable kv1.a<kotlin.l> listener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "84226789")) {
            iSurgeon.surgeon$dispatch("84226789", new Object[]{this, listener});
        } else {
            this.a.c.setOnClickListener(new com.aliexpress.android.moduleaidetail.ui.description.a(listener, 3));
        }
    }

    public final void setSettingOnClickListener(@Nullable kv1.a<kotlin.l> listener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1508322017")) {
            iSurgeon.surgeon$dispatch("-1508322017", new Object[]{this, listener});
        } else {
            this.b = listener;
        }
    }

    public final void setTitle(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1216619255")) {
            iSurgeon.surgeon$dispatch("1216619255", new Object[]{this, str});
            return;
        }
        boolean zIsEmpty = TextUtils.isEmpty(str);
        hd1.f fVar = this.a;
        if (!zIsEmpty) {
            fVar.e.setText(str);
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        boolean zSupport = InstrumentAPI.support(iSurgeon2, "-1188763698");
        boolean z = this.d;
        if (zSupport) {
            iSurgeon2.surgeon$dispatch("-1188763698", new Object[]{this, Boolean.valueOf(z)});
        } else if (z) {
            fVar.a.setVisibility(0);
            fVar.e.setTextSize(1, 15.0f);
        } else {
            fVar.a.setVisibility(8);
            fVar.e.setTextSize(1, 18.0f);
        }
    }

    public final void showHelpCenter(boolean show) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1927254212")) {
            iSurgeon.surgeon$dispatch("1927254212", new Object[]{this, Boolean.valueOf(show)});
            return;
        }
        hd1.f fVar = this.a;
        if (show) {
            fVar.c.setVisibility(0);
        } else {
            fVar.c.setVisibility(4);
        }
    }

    public final void showSetting(boolean show) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1336103904")) {
            iSurgeon.surgeon$dispatch("1336103904", new Object[]{this, Boolean.valueOf(show)});
            return;
        }
        hd1.f fVar = this.a;
        if (show) {
            fVar.d.setVisibility(0);
        } else {
            fVar.d.setVisibility(8);
        }
    }

    public /* synthetic */ AliExpressWalletActionBar(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public AliExpressWalletActionBar(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        kotlin.jvm.internal.i.f(context, "context");
        hd1.f fVarA = hd1.f.a(LayoutInflater.from(context), this);
        kotlin.jvm.internal.i.e(fVarA, "inflate(LayoutInflater.from(context),this,true)");
        this.a = fVarA;
        b bVar = new b();
        a aVar = new a(context);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, com.aliexpress.app.d.o);
        boolean z = typedArrayObtainStyledAttributes.getBoolean(3, true);
        this.d = typedArrayObtainStyledAttributes.getBoolean(2, true);
        showHelpCenter(typedArrayObtainStyledAttributes.getBoolean(1, false));
        showSetting(z);
        String string = typedArrayObtainStyledAttributes.getString(0);
        string = string == null ? "" : string;
        v7.a.c.getClass();
        Typeface typefaceD = v7.a.a.d(context, 0, "bold");
        TextView textView = fVarA.e;
        if (typefaceD == null) {
            textView.setTypeface(Typeface.DEFAULT_BOLD);
        } else {
            textView.setTypeface(typefaceD);
        }
        boolean zP = com.aliexpress.service.utils.a.p(context);
        AEIconFontView aEIconFontView = fVarA.b;
        if (zP) {
            aEIconFontView.setText(context.getString(2131888392));
        } else {
            aEIconFontView.setText(context.getString(2131888390));
        }
        textView.setText(string);
        fVarA.d.setOnClickListener(bVar);
        aEIconFontView.setOnClickListener(aVar);
        typedArrayObtainStyledAttributes.recycle();
    }
}
