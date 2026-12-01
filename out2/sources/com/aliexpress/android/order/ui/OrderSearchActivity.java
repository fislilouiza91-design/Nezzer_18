package com.aliexpress.android.order.ui;

import android.R;
import android.content.BroadcastReceiver;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.text.Editable;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.framework.base.AEBasicActivity;
import com.aliexpress.service.nav.Nav;
import kotlin.Metadata;
import kotlin.Pair;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u00122\u00020\u00012\u00020\u0002:\u0001\u0013B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\nJ\u0019\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u0011\u0010\u0004¨\u0006\u0014"}, d2 = {"Lcom/aliexpress/android/order/ui/OrderSearchActivity;", "Lcom/aliexpress/framework/base/AEBasicActivity;", "Lke/f;", "<init>", "()V", InitSecurityBridge.BLANK_STRING, "needTrack", "()Z", InitSecurityBridge.BLANK_STRING, "getPage", "()Ljava/lang/String;", "getSPM_B", "Landroid/os/Bundle;", "savedInstanceState", "Lkotlin/l;", "onCreate", "(Landroid/os/Bundle;)V", "onDestroy", "Companion", "a", "harness-order_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class OrderSearchActivity extends AEBasicActivity {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    @NotNull
    public static final String CLICK_CONTROL = "Search";

    @NotNull
    public static final String CLICK_CONTROL_SPM = "search";

    @NotNull
    public static final String PAGE_NAME = "OrderSearch";

    @NotNull
    public static final String SPM_B = "ordersearch";

    @Nullable
    public EditText a;

    @Nullable
    public View b;

    @Nullable
    public ImageView c;

    @Nullable
    public ImageView d;

    @Nullable
    public View e;

    @Nullable
    public String f;

    @Nullable
    public BroadcastReceiver g;

    public static void n(OrderSearchActivity orderSearchActivity, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2018431966")) {
            iSurgeon.surgeon$dispatch("-2018431966", new Object[]{orderSearchActivity, view});
        } else {
            orderSearchActivity.s();
        }
    }

    public static void o(OrderSearchActivity orderSearchActivity, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1086185689")) {
            iSurgeon.surgeon$dispatch("-1086185689", new Object[]{orderSearchActivity, view});
            return;
        }
        EditText editText = orderSearchActivity.a;
        if (editText != null) {
            editText.setText(InitSecurityBridge.BLANK_STRING);
            editText.requestFocus();
        }
    }

    public static boolean p(OrderSearchActivity orderSearchActivity, TextView textView, int i, KeyEvent keyEvent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1119711954")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1119711954", new Object[]{orderSearchActivity, textView, Integer.valueOf(i), keyEvent})).booleanValue();
        }
        if (i != 3) {
            return false;
        }
        orderSearchActivity.s();
        return true;
    }

    public static void q(OrderSearchActivity orderSearchActivity, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "22629510")) {
            iSurgeon.surgeon$dispatch("22629510", new Object[]{orderSearchActivity, view});
        } else {
            orderSearchActivity.finish();
        }
    }

    @NotNull
    public String getPage() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1585577382") ? (String) iSurgeon.surgeon$dispatch("1585577382", new Object[]{this}) : PAGE_NAME;
    }

    @NotNull
    public String getSPM_B() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1060333170") ? (String) iSurgeon.surgeon$dispatch("1060333170", new Object[]{this}) : SPM_B;
    }

    public /* bridge */ /* synthetic */ boolean needContainerAutoSpmTrack() {
        return true;
    }

    public boolean needTrack() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1574370706")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1574370706", new Object[]{this})).booleanValue();
        }
        return true;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public void onCreate(@Nullable Bundle savedInstanceState) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1693634652")) {
            iSurgeon.surgeon$dispatch("-1693634652", new Object[]{this, savedInstanceState});
            return;
        }
        super.onCreate(savedInstanceState);
        overridePendingTransition(0, 0);
        setContentView(2131558613);
        EditText editText = (EditText) findViewById(2131362040);
        this.a = editText;
        if (editText != null) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "254743126")) {
                iSurgeon2.surgeon$dispatch("254743126", new Object[]{this, editText});
            } else {
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setColor(getResources().getColor(2131099831));
                gradientDrawable.setCornerRadius(r(12));
                gradientDrawable.setStroke(r(2), getResources().getColor(2131099836));
                editText.setBackground(gradientDrawable);
            }
        }
        this.b = findViewById(2131362039);
        this.c = (ImageView) findViewById(2131362038);
        this.d = (ImageView) findViewById(2131362037);
        this.e = findViewById(2131362041);
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "1821214382")) {
            iSurgeon3.surgeon$dispatch("1821214382", new Object[]{this});
        } else {
            if (dh0.f.d()) {
                oi.d.f(this);
            } else {
                oi.d.g(this);
            }
            com.aliexpress.android.order.ui.toolbar.b.a.b(this);
            View viewFindViewById = this.e;
            if (viewFindViewById == null) {
                viewFindViewById = findViewById(R.id.content);
            }
            if (viewFindViewById != null) {
                com.aliexpress.android.order.ui.widget.e eVar = com.aliexpress.android.order.ui.widget.e.a;
                if (eVar.g()) {
                    eVar.f(viewFindViewById);
                } else {
                    viewFindViewById.setPadding(viewFindViewById.getPaddingLeft(), viewFindViewById.getPaddingTop() + oi.d.b(this), viewFindViewById.getPaddingRight(), viewFindViewById.getPaddingBottom());
                }
            }
        }
        this.f = getIntent().getStringExtra("TIME_OPTION");
        EditText editText2 = this.a;
        if (editText2 != null) {
            String stringExtra = getIntent().getStringExtra("SEARCH_HINT");
            if (stringExtra != null) {
                if (kotlin.text.w.E(stringExtra)) {
                    stringExtra = null;
                }
                if (stringExtra != null) {
                    editText2.setHint(stringExtra);
                }
            }
            String stringExtra2 = getIntent().getStringExtra("SEARCH_KEYWORD");
            if (stringExtra2 != null) {
                if (stringExtra2.length() <= 0) {
                    stringExtra2 = null;
                }
                if (stringExtra2 != null) {
                    editText2.setText(stringExtra2);
                    editText2.setSelection(stringExtra2.length());
                }
            }
            Editable text = editText2.getText();
            t(text != null ? text.toString() : null);
            editText2.requestFocus();
        }
        ISurgeon iSurgeon4 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon4, "1224627741")) {
            iSurgeon4.surgeon$dispatch("1224627741", new Object[]{this});
        } else {
            EditText editText3 = this.a;
            if (editText3 != null) {
                editText3.addTextChangedListener(new g0(this));
            }
            EditText editText4 = this.a;
            if (editText4 != null) {
                editText4.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: com.aliexpress.android.order.ui.f0
                    @Override // android.widget.TextView.OnEditorActionListener
                    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                        return OrderSearchActivity.p(this.a, textView, i, keyEvent);
                    }
                });
            }
            ImageView imageView = this.d;
            if (imageView != null) {
                imageView.setOnClickListener(new com.alibaba.global.payment.ui.widgets.s(this, 2));
            }
            View view = this.b;
            if (view != null) {
                view.setOnClickListener(new com.alibaba.aliexpress.android.search.core.pop.feedback.m(this, 4));
            }
            ImageView imageView2 = this.c;
            if (imageView2 != null) {
                imageView2.setOnClickListener(new com.alibaba.aliexpress.android.search.core.pop.feedback.n(this, 1));
            }
        }
        this.g = com.aliexpress.android.order.ui.toolbar.b.a.c(this, new kv1.a<kotlin.l>() { // from class: com.aliexpress.android.order.ui.OrderSearchActivity.onCreate.3
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m852invoke();
                return kotlin.l.a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m852invoke() {
                ISurgeon iSurgeon5 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon5, "181148727")) {
                    iSurgeon5.surgeon$dispatch("181148727", new Object[]{this});
                } else {
                    com.aliexpress.android.order.ui.toolbar.b.a.b(OrderSearchActivity.this);
                }
            }
        });
    }

    public void onDestroy() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "410290660")) {
            iSurgeon.surgeon$dispatch("410290660", new Object[]{this});
            return;
        }
        BroadcastReceiver broadcastReceiver = this.g;
        if (broadcastReceiver != null) {
            com.aliexpress.android.order.ui.toolbar.b.a.d(this, broadcastReceiver);
        }
        this.g = null;
        super.onDestroy();
    }

    public final int r(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1962500890") ? ((Integer) iSurgeon.surgeon$dispatch("1962500890", new Object[]{this, Integer.valueOf(i)})).intValue() : (int) TypedValue.applyDimension(1, i, getResources().getDisplayMetrics());
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void s() {
        Editable text;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-692981146")) {
            iSurgeon.surgeon$dispatch("-692981146", new Object[]{this});
            return;
        }
        EditText editText = this.a;
        String string = (editText == null || (text = editText.getText()) == null) ? null : text.toString();
        if (h0.a.a(string)) {
            if (string == null) {
                string = InitSecurityBridge.BLANK_STRING;
            }
            String string2 = kotlin.text.w.X(string).toString();
            ke.i.E(PAGE_NAME, CLICK_CONTROL, ke.i.j(this, (String) null, CLICK_CONTROL_SPM, (String) null), kotlin.collections.h0.b(new Pair("searchWord", string2)));
            String strC = android.taobao.windvane.embed.a.c("https://m.aliexpress.com/orderList/orderList_2022.htm?BAR_ONLY_TITLE=false&searchKeywords=", Uri.encode(string2));
            String str = this.f;
            if (str != null) {
                if (kotlin.text.w.E(str)) {
                    str = null;
                }
                if (str != null) {
                    StringBuilder sbB = android.taobao.windvane.extra.uc.v.b(strC, "&filterTime=");
                    sbB.append(Uri.encode(str));
                    strC = sbB.toString();
                }
            }
            Bundle bundleA = androidx.recyclerview.widget.c.a("searchKeywords", string2);
            String str2 = this.f;
            if (str2 != null) {
                String str3 = kotlin.text.w.E(str2) ? null : str2;
                if (str3 != null) {
                    bundleA.putString("filterTime", str3);
                }
            }
            Nav.d(this).C(bundleA).z(strC);
        }
    }

    public /* bridge */ /* synthetic */ boolean skipViewPagerTrack() {
        return false;
    }

    public final void t(String str) {
        boolean z = true;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "504780403")) {
            iSurgeon.surgeon$dispatch("504780403", new Object[]{this, str});
            return;
        }
        if (str != null && str.length() != 0) {
            z = false;
        }
        View view = this.b;
        if (view != null) {
            view.setVisibility(z ? 8 : 0);
        }
        int i = !z ? 84 : 48;
        EditText editText = this.a;
        if (editText != null) {
            editText.setPadding(editText.getPaddingStart(), editText.getPaddingTop(), r(i), editText.getPaddingBottom());
        }
    }
}
