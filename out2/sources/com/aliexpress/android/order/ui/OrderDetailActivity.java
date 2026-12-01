package com.aliexpress.android.order.ui;

import android.R;
import android.content.BroadcastReceiver;
import android.net.Uri;
import android.os.Bundle;
import android.view.MenuItem;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.FragmentManager;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.framework.api.pojo.TrafficLandingBizType;
import com.aliexpress.framework.base.AEBasicActivity;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u001a2\u00020\u00012\u00020\u0002:\u0001\u001bB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\nJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0018\u0010\u0004J\u000f\u0010\u0019\u001a\u00020\u0011H\u0014¢\u0006\u0004\b\u0019\u0010\u0004¨\u0006\u001c"}, d2 = {"Lcom/aliexpress/android/order/ui/OrderDetailActivity;", "Lcom/aliexpress/framework/base/AEBasicActivity;", "Lke/f;", "<init>", "()V", InitSecurityBridge.BLANK_STRING, "needTrack", "()Z", InitSecurityBridge.BLANK_STRING, "getPage", "()Ljava/lang/String;", "getSPM_B", "Lcom/aliexpress/framework/api/pojo/TrafficLandingBizType;", "getBizType", "()Lcom/aliexpress/framework/api/pojo/TrafficLandingBizType;", "Landroid/os/Bundle;", "savedInstanceState", "Lkotlin/l;", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/MenuItem;", "item", "onOptionsItemSelected", "(Landroid/view/MenuItem;)Z", "onBackPressed", "onDestroy", "Companion", "a", "harness-order_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class OrderDetailActivity extends AEBasicActivity {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    @NotNull
    public static final String PAGE_NAME = "OrderDetail";

    @NotNull
    public static final String SPM_B = "orderdetail";

    @Nullable
    public BroadcastReceiver a;

    @NotNull
    public TrafficLandingBizType getBizType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1470626209") ? (TrafficLandingBizType) iSurgeon.surgeon$dispatch("-1470626209", new Object[]{this}) : TrafficLandingBizType.OrderDetail;
    }

    @NotNull
    public String getPage() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-773656419") ? (String) iSurgeon.surgeon$dispatch("-773656419", new Object[]{this}) : PAGE_NAME;
    }

    @NotNull
    public String getSPM_B() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "938529371") ? (String) iSurgeon.surgeon$dispatch("938529371", new Object[]{this}) : SPM_B;
    }

    public final boolean n() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "737048122")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("737048122", new Object[]{this})).booleanValue();
        }
        d dVarA = getSupportFragmentManager().A(2131362021);
        d dVar = dVarA instanceof d ? dVarA : null;
        if (dVar != null) {
            return dVar.d();
        }
        return false;
    }

    public /* bridge */ /* synthetic */ boolean needContainerAutoSpmTrack() {
        return true;
    }

    public boolean needTrack() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-224042921")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-224042921", new Object[]{this})).booleanValue();
        }
        return true;
    }

    public void onBackPressed() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "716316140")) {
            iSurgeon.surgeon$dispatch("716316140", new Object[]{this});
        } else {
            if (n()) {
                return;
            }
            super.onBackPressed();
        }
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
        String stringExtra;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1511998797")) {
            iSurgeon.surgeon$dispatch("1511998797", new Object[]{this, savedInstanceState});
            return;
        }
        super.onCreate(savedInstanceState);
        setContentView(2131558624);
        Toolbar toolbar = (Toolbar) findViewById(2131362024);
        setSupportActionBar(toolbar);
        ActionBar supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.setDisplayShowHomeEnabled(false);
            supportActionBar.setDisplayHomeAsUpEnabled(true);
        }
        kotlin.jvm.internal.i.e(toolbar, "toolbarActionbar");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "972100136")) {
            iSurgeon2.surgeon$dispatch("972100136", new Object[]{this, toolbar});
        } else {
            if (dh0.f.d()) {
                oi.d.f(this);
            } else {
                oi.d.g(this);
            }
            com.aliexpress.android.order.ui.toolbar.b.a.a(this, toolbar);
            com.aliexpress.android.order.ui.widget.e eVar = com.aliexpress.android.order.ui.widget.e.a;
            if (eVar.g()) {
                eVar.e(findViewById(R.id.content), toolbar.getPaddingTop(), toolbar);
            } else {
                toolbar.setPadding(toolbar.getPaddingLeft(), toolbar.getPaddingTop() + oi.d.b(this), toolbar.getPaddingRight(), toolbar.getPaddingBottom());
            }
        }
        this.a = com.aliexpress.android.order.ui.toolbar.b.a.c(this, new kv1.a<kotlin.l>() { // from class: com.aliexpress.android.order.ui.OrderDetailActivity.onCreate.2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m838invoke();
                return kotlin.l.a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m838invoke() {
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "-432874559")) {
                    iSurgeon3.surgeon$dispatch("-432874559", new Object[]{this});
                    return;
                }
                Toolbar toolbarFindViewById = OrderDetailActivity.this.findViewById(2131362024);
                if (toolbarFindViewById != null) {
                    com.aliexpress.android.order.ui.toolbar.b.a.a(OrderDetailActivity.this, toolbarFindViewById);
                }
            }
        });
        if (savedInstanceState == null) {
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "-2104495319")) {
                stringExtra = (String) iSurgeon3.surgeon$dispatch("-2104495319", new Object[]{this});
            } else {
                stringExtra = getIntent().getStringExtra("tradeOrderId");
                if (stringExtra == null && (stringExtra = getIntent().getStringExtra("orderId")) == null) {
                    Uri data = getIntent().getData();
                    stringExtra = data != null ? data.getQueryParameter("tradeOrderId") : null;
                    if (stringExtra == null) {
                        Uri data2 = getIntent().getData();
                        stringExtra = data2 != null ? data2.getQueryParameter("orderId") : null;
                    }
                }
            }
            if (stringExtra == null) {
                com.aliexpress.service.utils.l.c("OrderDetailActivity", "tradeOrderId/orderId is missing, delegate to Fragment onError", new Object[0]);
            }
            FragmentManager supportFragmentManager = getSupportFragmentManager();
            androidx.fragment.app.b bVarA = androidx.appcompat.app.t.a(supportFragmentManager, supportFragmentManager);
            bVarA.j(2131362021, OrderDetailFragment.i.a(stringExtra), (String) null);
            bVarA.o(false);
        }
    }

    public void onDestroy() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1760618445")) {
            iSurgeon.surgeon$dispatch("1760618445", new Object[]{this});
            return;
        }
        BroadcastReceiver broadcastReceiver = this.a;
        if (broadcastReceiver != null) {
            com.aliexpress.android.order.ui.toolbar.b.a.d(this, broadcastReceiver);
        }
        this.a = null;
        super.onDestroy();
    }

    public boolean onOptionsItemSelected(@NotNull MenuItem item) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-763286930")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-763286930", new Object[]{this, item})).booleanValue();
        }
        kotlin.jvm.internal.i.f(item, "item");
        if (item.getItemId() != 16908332) {
            return super.onOptionsItemSelected(item);
        }
        if (!n()) {
            finish();
        }
        return true;
    }

    public /* bridge */ /* synthetic */ boolean skipViewPagerTrack() {
        return false;
    }
}
