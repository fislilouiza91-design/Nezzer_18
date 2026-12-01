package com.alibaba.global.verifysdk;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.p002lifecycle.z0;
import be1.p;
import com.ahe.android.hybridengine.widget.AHEScrollableLayout;
import com.alibaba.global.payment.ui.viewholder2.u;
import com.alibaba.global.payment.ui.viewholder2.v;
import com.alibaba.global.verifysdk.base.InitData;
import com.alibaba.global.verifysdk.base.e;
import com.alibaba.global.verifysdk.password.f;
import com.alibaba.global.verifysdk.sms.SMSOTPVerifyFragment;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.global.verifysdk.widget.CommonError;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010$\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000  2\u00020\u00012\u00020\u0002:\u0002!\"B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0014¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0004¢\u0006\u0004\b\n\u0010\u0004J\u000f\u0010\u000b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000b\u0010\u0004J\u000f\u0010\f\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\f\u0010\u0004J\u001b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0004¢\u0006\u0004\b\u0010\u0010\u0011J/\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u00122\u0016\u0010\u0015\u001a\u0012\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\r\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u001f\u001a\u00020\u001a8\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006#"}, d2 = {"Lcom/alibaba/global/verifysdk/VerifyEntryActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "Lcom/alibaba/global/verifysdk/a$a;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "Lkotlin/l;", "onCreate", "(Landroid/os/Bundle;)V", "initData", "onBackPressed", "onDestroy", CodeInputView.EMPTY_TEXT, "type", "Lcom/alibaba/global/verifysdk/base/a;", "createFragment", "(Ljava/lang/String;)Lcom/alibaba/global/verifysdk/base/a;", CodeInputView.EMPTY_TEXT, AHEScrollableLayout.MSG_PROPERTY_status, CodeInputView.EMPTY_TEXT, "params", "onResult", "(ILjava/util/Map;)V", "callback", "()Lcom/alibaba/global/verifysdk/a$a;", "Landroid/content/BroadcastReceiver;", "c", "Landroid/content/BroadcastReceiver;", "getMBroadcastReceiver", "()Landroid/content/BroadcastReceiver;", "mBroadcastReceiver", "Companion", "a", "b", "VerifySDK_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class VerifyEntryActivity extends AppCompatActivity implements com.alibaba.global.verifysdk.a.InterfaceC0101a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    @NotNull
    public static final String PAGE_DATA_KEY = "pageData";
    public static final int REQUEST_KYC = 100;

    @NotNull
    public static final String SCENE_CARD_EXP = "card_expire";

    @NotNull
    public static final String SCENE_CARD_NO = "card_no";

    @NotNull
    public static final String SCENE_LIST = "list";

    @NotNull
    public static final String SCENE_PWD = "password";

    @NotNull
    public static final String SCENE_SMS = "sms_otp";

    @NotNull
    public static final String TOKEN_KEY = "envToken";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public tk.a f12516a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public c f12517b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final VerifyEntryActivity$mBroadcastReceiver$1 f12518c = new BroadcastReceiver() { // from class: com.alibaba.global.verifysdk.VerifyEntryActivity$mBroadcastReceiver$1
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // android.content.BroadcastReceiver
        public void onReceive(@Nullable Context context, @Nullable Intent intent) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "606454430")) {
                iSurgeon.surgeon$dispatch("606454430", new Object[]{this, context, intent});
            } else {
                this.this$0.n();
            }
        }
    };

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public static final a f12515d = new a();

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f12519a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public final LinkedHashMap f12520b = new LinkedHashMap();

        public final int a(@NotNull com.aliexpress.module.global.payment.result.d dVar) {
            int i10;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1915722293")) {
                return ((Integer) iSurgeon.surgeon$dispatch("1915722293", new Object[]{this, dVar})).intValue();
            }
            synchronized (this) {
                i10 = this.f12519a;
                this.f12519a = 1 + i10;
                this.f12520b.put(Integer.valueOf(i10), dVar);
            }
            return i10;
        }

        @Nullable
        public final com.alibaba.global.verifysdk.a.InterfaceC0101a b(int i10) {
            com.alibaba.global.verifysdk.a.InterfaceC0101a interfaceC0101a;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2079849734")) {
                return (com.alibaba.global.verifysdk.a.InterfaceC0101a) iSurgeon.surgeon$dispatch("2079849734", new Object[]{this, Integer.valueOf(i10)});
            }
            synchronized (this) {
                interfaceC0101a = (com.alibaba.global.verifysdk.a.InterfaceC0101a) this.f12520b.remove(Integer.valueOf(i10));
            }
            return interfaceC0101a;
        }
    }

    /* JADX INFO: renamed from: com.alibaba.global.verifysdk.VerifyEntryActivity$b, reason: from kotlin metadata */
    public static final class Companion {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public final void a(@NotNull Context context, @NotNull String str, @Nullable Map map, @Nullable com.aliexpress.module.global.payment.result.d dVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-163059962")) {
                iSurgeon.surgeon$dispatch("-163059962", new Object[]{this, context, str, map, dVar});
                return;
            }
            i.f(context, "context");
            Intent intent = new Intent(context, (Class<?>) VerifyEntryActivity.class);
            intent.putExtra("bizIdentity", str);
            intent.putExtra("bizParam", new HashMap(map));
            intent.putExtra("callback@key", VerifyEntryActivity.f12515d.a(dVar));
            context.startActivity(intent);
        }
    }

    public static void k(VerifyEntryActivity verifyEntryActivity, InitData initData) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-675754360")) {
            iSurgeon.surgeon$dispatch("-675754360", new Object[]{verifyEntryActivity, initData});
            return;
        }
        i.e(initData, "it");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-359787101")) {
            iSurgeon2.surgeon$dispatch("-359787101", new Object[]{verifyEntryActivity, initData});
            return;
        }
        InitData.RenderData pageRenderData = initData.getPageRenderData();
        String scene = pageRenderData != null ? pageRenderData.getScene() : null;
        com.alibaba.global.verifysdk.base.a aVarCreateFragment = verifyEntryActivity.createFragment(scene);
        if (aVarCreateFragment != null) {
            aVarCreateFragment.O2(initData.getPageRenderData());
            FragmentManager supportFragmentManager = verifyEntryActivity.getSupportFragmentManager();
            supportFragmentManager.getClass();
            androidx.fragment.app.b bVar = new androidx.fragment.app.b(supportFragmentManager);
            bVar.k(2130772088, 2130772089, 0, 0);
            Bundle bundle = new Bundle();
            bundle.putSerializable(PAGE_DATA_KEY, initData.getPageRenderData());
            bundle.putString(TOKEN_KEY, initData.getToken());
            aVarCreateFragment.setArguments(bundle);
            aVarCreateFragment.N2(verifyEntryActivity);
            l lVar = l.a;
            bVar.j(2131363631, aVarCreateFragment, scene);
            if (verifyEntryActivity.getSupportFragmentManager().f2474c.f().size() > 0) {
                bVar.d(null);
            }
            bVar.o(true);
        }
    }

    public static void l(VerifyEntryActivity verifyEntryActivity, e.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "673794598")) {
            iSurgeon.surgeon$dispatch("673794598", new Object[]{verifyEntryActivity, aVar});
        } else {
            verifyEntryActivity.o(aVar);
        }
    }

    public static void m(VerifyEntryActivity verifyEntryActivity, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1989280796")) {
            iSurgeon.surgeon$dispatch("1989280796", new Object[]{verifyEntryActivity, view});
        } else {
            verifyEntryActivity.n();
        }
    }

    public static /* synthetic */ void showError$default(VerifyEntryActivity verifyEntryActivity, e.a aVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            aVar = null;
        }
        verifyEntryActivity.o(aVar);
    }

    @Nullable
    public final com.alibaba.global.verifysdk.a.InterfaceC0101a callback() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-162865282")) {
            return (com.alibaba.global.verifysdk.a.InterfaceC0101a) iSurgeon.surgeon$dispatch("-162865282", new Object[]{this});
        }
        int intExtra = getIntent().getIntExtra("callback@key", -1);
        if (intExtra >= 0) {
            return f12515d.b(intExtra);
        }
        return null;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Nullable
    public final com.alibaba.global.verifysdk.base.a createFragment(@Nullable String type) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "269708972")) {
            return (com.alibaba.global.verifysdk.base.a) iSurgeon.surgeon$dispatch("269708972", new Object[]{this, type});
        }
        if (type == null) {
            return null;
        }
        int iHashCode = type.hashCode();
        com.alibaba.global.verifysdk.card.i.a aVar = com.alibaba.global.verifysdk.card.i.f12562r;
        switch (iHashCode) {
            case -2081536187:
                if (type.equals(SCENE_SMS)) {
                    return SMSOTPVerifyFragment.f12614n.a();
                }
                return null;
            case 323808558:
                if (type.equals(SCENE_CARD_EXP)) {
                    return aVar.a("cardexpire_challenge_verification");
                }
                return null;
            case 553934160:
                if (type.equals(SCENE_CARD_NO)) {
                    return aVar.a("cardno_challenge_verification");
                }
                return null;
            case 1216985755:
                if (type.equals(SCENE_PWD)) {
                    return f.f12603l.a();
                }
                return null;
            default:
                return null;
        }
    }

    @NotNull
    public final BroadcastReceiver getMBroadcastReceiver() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1668521037") ? (BroadcastReceiver) iSurgeon.surgeon$dispatch("-1668521037", new Object[]{this}) : this.f12518c;
    }

    public final void initData() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1807929243")) {
            iSurgeon.surgeon$dispatch("1807929243", new Object[]{this});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        c cVar = InstrumentAPI.support(iSurgeon2, "1243859375") ? (c) iSurgeon2.surgeon$dispatch("1243859375", new Object[]{this}) : (c) new z0(this, new d(new com.alibaba.global.verifysdk.base.d("mtop.ae.aepay.consumer.identity.init"))).a(c.class);
        this.f12517b = cVar;
        if (cVar == null) {
            i.o("mViewModel");
            throw null;
        }
        cVar.T0().f(this, new u(this, 1));
        c cVar2 = this.f12517b;
        if (cVar2 == null) {
            i.o("mViewModel");
            throw null;
        }
        cVar2.S0().f(this, new v(this, 1));
        tk.a aVar = this.f12516a;
        if (aVar == null) {
            i.o("mBinding");
            throw null;
        }
        aVar.f16200b.getRefresh().setOnClickListener(new p(this, 2));
        n();
    }

    public final void n() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-491252870")) {
            iSurgeon.surgeon$dispatch("-491252870", new Object[]{this});
            return;
        }
        for (Fragment fragment : getSupportFragmentManager().f2474c.f()) {
            FragmentManager supportFragmentManager = getSupportFragmentManager();
            supportFragmentManager.getClass();
            androidx.fragment.app.b bVar = new androidx.fragment.app.b(supportFragmentManager);
            bVar.i(fragment);
            bVar.o(false);
        }
        tk.a aVar = this.f12516a;
        if (aVar == null) {
            i.o("mBinding");
            throw null;
        }
        CommonError.showError$default(aVar.f16200b, false, null, 2, null);
        String stringExtra = getIntent().getStringExtra("bizIdentity");
        Serializable serializableExtra = getIntent().getSerializableExtra("bizParam");
        HashMap map = serializableExtra instanceof HashMap ? (HashMap) serializableExtra : null;
        if (stringExtra == null) {
            showError$default(this, null, 1, null);
            return;
        }
        c cVar = this.f12517b;
        if (cVar == null) {
            i.o("mViewModel");
            throw null;
        }
        cVar.U0(stringExtra, map);
    }

    public final void o(e.a aVar) {
        String string;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1881786329")) {
            iSurgeon.surgeon$dispatch("1881786329", new Object[]{this, aVar});
            return;
        }
        if (aVar == null || (string = aVar.b()) == null) {
            string = getString(2131891225);
        }
        tk.a aVar2 = this.f12516a;
        if (aVar2 != null) {
            aVar2.f16200b.showError(true, string);
        } else {
            i.o("mBinding");
            throw null;
        }
    }

    @Override // androidx.p001activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1910119207")) {
            iSurgeon.surgeon$dispatch("-1910119207", new Object[]{this});
            return;
        }
        Fragment fragmentA = getSupportFragmentManager().A(2131363631);
        com.alibaba.global.verifysdk.base.a aVar = fragmentA instanceof com.alibaba.global.verifysdk.base.a ? (com.alibaba.global.verifysdk.base.a) fragmentA : null;
        if (aVar == null || true != aVar.d()) {
            com.alibaba.global.verifysdk.a.InterfaceC0101a interfaceC0101aCallback = callback();
            if (interfaceC0101aCallback != null) {
                interfaceC0101aCallback.onResult(0, null);
            }
            super.onBackPressed();
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.p001activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "480373114")) {
            iSurgeon.surgeon$dispatch("480373114", new Object[]{this, savedInstanceState});
            return;
        }
        super.onCreate(savedInstanceState);
        tk.a aVarB = tk.a.b(getLayoutInflater());
        i.e(aVarB, "inflate(layoutInflater)");
        this.f12516a = aVarB;
        setContentView(aVarB.a());
        if (Build.VERSION.SDK_INT != 26) {
            setRequestedOrientation(1);
        }
        initData();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1573010692")) {
            iSurgeon2.surgeon$dispatch("1573010692", new Object[]{this});
            return;
        }
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("wallet_change_phone_success");
        intentFilter.addAction("set_payment_password_done");
        l2.a.b(this).c(this.f12518c, intentFilter);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "957295930")) {
            iSurgeon.surgeon$dispatch("957295930", new Object[]{this});
        } else {
            super.onDestroy();
            l2.a.b(this).e(this.f12518c);
        }
    }

    @Override // com.alibaba.global.verifysdk.a.InterfaceC0101a
    public void onResult(int status, @Nullable Map<String, String> params) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-569251205")) {
            iSurgeon.surgeon$dispatch("-569251205", new Object[]{this, Integer.valueOf(status), params});
            return;
        }
        com.alibaba.global.verifysdk.a.InterfaceC0101a interfaceC0101aCallback = callback();
        if (interfaceC0101aCallback != null) {
            interfaceC0101aCallback.onResult(status, params);
        }
        finish();
    }
}
