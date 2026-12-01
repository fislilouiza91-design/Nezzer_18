package com.aliexpress.android.aeaicart.ui;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.app.t;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.h1;
import androidx.fragment.app.FragmentManager;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import com.aliexpress.framework.base.AEBasicActivity;
import com.aliexpress.framework.inject.cart.IShoppingCartDIService;
import java.util.HashMap;
import java.util.WeakHashMap;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u0000 !2\u00020\u0001:\u0001\"B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ)\u0010\u000e\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0014¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\tH\u0014¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0010H\u0014¢\u0006\u0004\b\u0019\u0010\u0012J\u000f\u0010\u001a\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u001a\u0010\u0012J\u000f\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0019\u0010\u001f\u001a\u00020\u00062\b\u0010\u001e\u001a\u0004\u0018\u00010\fH\u0014¢\u0006\u0004\b\u001f\u0010 ¨\u0006#"}, d2 = {"Lcom/aliexpress/android/aeaicart/ui/CartEntryActivity;", "Lcom/aliexpress/framework/base/AEBasicActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "Lkotlin/l;", "onCreate", "(Landroid/os/Bundle;)V", InitSecurityBridge.BLANK_STRING, "requestCode", "resultCode", "Landroid/content/Intent;", AHEWrapperView.DATA, "onActivityResult", "(IILandroid/content/Intent;)V", InitSecurityBridge.BLANK_STRING, "needMaxStackSizeControl", "()Z", "getMaxStackSize", "()I", "Landroid/view/MenuItem;", "item", "onOptionsItemSelected", "(Landroid/view/MenuItem;)Z", "needStayInAppWhenBackPressed", "needSpmTrack", InitSecurityBridge.BLANK_STRING, "getPage", "()Ljava/lang/String;", "intent", "onNewIntent", "(Landroid/content/Intent;)V", "Companion", "a", "harness-ae-ai-cart_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class CartEntryActivity extends AEBasicActivity {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();
    public int a = -1;

    /* JADX INFO: renamed from: com.aliexpress.android.aeaicart.ui.CartEntryActivity$a, reason: from kotlin metadata */
    public static final class Companion {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @JvmStatic
        @NotNull
        public final Intent a(@NotNull Activity activity) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1381331094")) {
                return (Intent) iSurgeon.surgeon$dispatch("-1381331094", new Object[]{this, activity});
            }
            kotlin.jvm.internal.i.f(activity, "act");
            return new Intent(activity, (Class<?>) CartEntryActivity.class);
        }

        @JvmStatic
        public final void b(@Nullable Activity activity) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1367058026")) {
                iSurgeon.surgeon$dispatch("1367058026", new Object[]{this, activity});
            } else {
                if (activity == null) {
                    return;
                }
                activity.startActivity(new Intent(activity, (Class<?>) CartEntryActivity.class));
                com.aliexpress.common.util.l.a(activity);
            }
        }

        @JvmStatic
        public final void c(@Nullable Activity activity, int i) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-570844711")) {
                iSurgeon.surgeon$dispatch("-570844711", new Object[]{this, activity, Integer.valueOf(i)});
            } else {
                if (activity == null) {
                    return;
                }
                Intent intent = new Intent(activity, (Class<?>) CartEntryActivity.class);
                intent.setFlags(i);
                activity.startActivity(intent);
                com.aliexpress.common.util.l.a(activity);
            }
        }

        @JvmStatic
        public final void d(@Nullable Activity activity, @Nullable Intent intent) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1595600857")) {
                iSurgeon.surgeon$dispatch("-1595600857", new Object[]{this, activity, intent});
            } else {
                if (activity == null || intent == null) {
                    return;
                }
                activity.startActivity(intent);
                com.aliexpress.common.util.l.a(activity);
            }
        }

        @JvmStatic
        public final void e(@Nullable Context context) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-603200080")) {
                iSurgeon.surgeon$dispatch("-603200080", new Object[]{this, context});
            } else {
                if (context == null) {
                    return;
                }
                context.startActivity(new Intent(context, (Class<?>) CartEntryActivity.class));
            }
        }
    }

    public static final class b implements bg0.c {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ Bundle b;

        public b(Bundle bundle) {
            this.b = bundle;
        }

        public final void onLoginCancel() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-319138892")) {
                iSurgeon.surgeon$dispatch("-319138892", new Object[]{this});
            } else {
                CartEntryActivity.this.finish();
            }
        }

        public final void onLoginSuccess() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "370648761")) {
                iSurgeon.surgeon$dispatch("370648761", new Object[]{this});
            } else {
                CartEntryActivity.this.o(this.b);
            }
        }
    }

    @JvmStatic
    @NotNull
    public static final Intent getIntent(@NotNull Activity activity) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1652450830") ? (Intent) iSurgeon.surgeon$dispatch("-1652450830", new Object[]{activity}) : INSTANCE.a(activity);
    }

    public static WindowInsetsCompat n(View view, WindowInsetsCompat windowInsetsCompat) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1378860546")) {
            return (WindowInsetsCompat) iSurgeon.surgeon$dispatch("-1378860546", new Object[]{view, windowInsetsCompat});
        }
        kotlin.jvm.internal.i.f(view, "view");
        o1.b bVarF = windowInsetsCompat.a.f(2);
        kotlin.jvm.internal.i.e(bVarF, "windowInsets.getInsets(W…at.Type.navigationBars())");
        view.setPadding(view.getPaddingLeft(), view.getPaddingTop(), view.getPaddingRight(), bVarF.d);
        return windowInsetsCompat;
    }

    @JvmStatic
    public static final void startActivity(@Nullable Activity activity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "786421986")) {
            iSurgeon.surgeon$dispatch("786421986", new Object[]{activity});
        } else {
            INSTANCE.b(activity);
        }
    }

    public int getMaxStackSize() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-902697031")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-902697031", new Object[]{this})).intValue();
        }
        return 1;
    }

    @NotNull
    public String getPage() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2080243836") ? (String) iSurgeon.surgeon$dispatch("-2080243836", new Object[]{this}) : "Cart";
    }

    public /* bridge */ /* synthetic */ String getSPM_B() {
        return null;
    }

    public /* bridge */ /* synthetic */ boolean needContainerAutoSpmTrack() {
        return true;
    }

    public boolean needMaxStackSizeControl() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1070825725")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1070825725", new Object[]{this})).booleanValue();
        }
        return true;
    }

    public boolean needSpmTrack() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1079730468")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1079730468", new Object[]{this})).booleanValue();
        }
        return false;
    }

    public boolean needStayInAppWhenBackPressed() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "330863161")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("330863161", new Object[]{this})).booleanValue();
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
    public final void o(Bundle bundle) {
        Bundle bundle2;
        Bundle extras;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1670407520")) {
            iSurgeon.surgeon$dispatch("-1670407520", new Object[]{this, bundle});
            return;
        }
        CartPageFragment cartPageFragment = new CartPageFragment();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "472778570")) {
            bundle2 = (Bundle) iSurgeon2.surgeon$dispatch("472778570", new Object[]{this});
        } else {
            bundle2 = new Bundle();
            Intent intent = getIntent();
            Uri data = intent != null ? intent.getData() : null;
            if (data != null) {
                for (String str : data.getQueryParameterNames()) {
                    bundle2.putString(str, data.getQueryParameter(str));
                }
            }
            Intent intent2 = getIntent();
            if (intent2 != null && (extras = intent2.getExtras()) != null) {
                bundle2.putAll(extras);
            }
        }
        cartPageFragment.setArguments(bundle2);
        if (bundle == null) {
            FragmentManager supportFragmentManager = getSupportFragmentManager();
            androidx.fragment.app.b bVarA = t.a(supportFragmentManager, supportFragmentManager);
            bVarA.j(this.a, cartPageFragment, "CartPageFragment_2026");
            bVarA.o(true);
        }
    }

    public void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1271386725")) {
            iSurgeon.surgeon$dispatch("-1271386725", new Object[]{this, Integer.valueOf(requestCode), Integer.valueOf(resultCode), data});
        } else {
            super.onActivityResult(requestCode, resultCode, data);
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
        FrameLayout frameLayout;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2040104698")) {
            iSurgeon.surgeon$dispatch("-2040104698", new Object[]{this, savedInstanceState});
            return;
        }
        super.onCreate(savedInstanceState);
        com.aliexpress.service.utils.l.a("AICART", "[onCreate] start", new Object[0]);
        if (Build.VERSION.SDK_INT != 26) {
            setRequestedOrientation(1);
        }
        h1.a(getWindow(), false);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-976308287")) {
            frameLayout = (FrameLayout) iSurgeon2.surgeon$dispatch("-976308287", new Object[]{this});
        } else {
            this.a = View.generateViewId();
            frameLayout = new FrameLayout(this);
            frameLayout.setId(this.a);
            frameLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        }
        setContentView(frameLayout);
        oi.d.d(this, frameLayout);
        a aVar = new a(0);
        WeakHashMap weakHashMap = ViewCompat.a;
        ViewCompat.i.u(frameLayout, aVar);
        IShoppingCartDIService iShoppingCartDIService = (IShoppingCartDIService) com.alibaba.droid.ripper.c.getServiceInstance(IShoppingCartDIService.class);
        StringBuilder sb = new StringBuilder("[onCreate] IShoppingCartDIService=");
        sb.append(iShoppingCartDIService != null);
        com.aliexpress.service.utils.l.a("AICART", sb.toString(), new Object[0]);
        if (iShoppingCartDIService != null) {
            boolean zAddToCartNeedLogin = iShoppingCartDIService.addToCartNeedLogin();
            StringBuilder sbA = sf.g.a("[onCreate] needLogin=", ", isLogined=", zAddToCartNeedLogin);
            sbA.append(j61.a.b().k());
            com.aliexpress.service.utils.l.a("AICART", sbA.toString(), new Object[0]);
            if (!zAddToCartNeedLogin || j61.a.b().k()) {
                o(savedInstanceState);
            } else {
                bg0.a.c(this, (HashMap) null, new b(savedInstanceState));
            }
        }
    }

    public void onNewIntent(@Nullable Intent intent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-18774751")) {
            iSurgeon.surgeon$dispatch("-18774751", new Object[]{this, intent});
            return;
        }
        super.onNewIntent(intent);
        CartPageFragment cartPageFragmentB = getSupportFragmentManager().B("CartPageFragment_2026");
        if (cartPageFragmentB instanceof CartPageFragment) {
            cartPageFragmentB.U2(intent);
        }
    }

    public boolean onOptionsItemSelected(@NotNull MenuItem item) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-91045931")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-91045931", new Object[]{this, item})).booleanValue();
        }
        kotlin.jvm.internal.i.f(item, "item");
        if (item.getItemId() != 16908332) {
            return super.onOptionsItemSelected(item);
        }
        ke.i.D(getPage(), "Close");
        onBackPressed();
        return true;
    }

    public /* bridge */ /* synthetic */ boolean skipViewPagerTrack() {
        return false;
    }

    @JvmStatic
    public static final void startActivity(@Nullable Activity activity, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1390692767")) {
            iSurgeon.surgeon$dispatch("-1390692767", new Object[]{activity, Integer.valueOf(i)});
        } else {
            INSTANCE.c(activity, i);
        }
    }

    @JvmStatic
    public static final void startActivity(@Nullable Activity activity, @Nullable Intent intent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-134784353")) {
            iSurgeon.surgeon$dispatch("-134784353", new Object[]{activity, intent});
        } else {
            INSTANCE.d(activity, intent);
        }
    }

    @JvmStatic
    public static final void startActivity(@Nullable Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1796800568")) {
            iSurgeon.surgeon$dispatch("1796800568", new Object[]{context});
        } else {
            INSTANCE.e(context);
        }
    }
}
