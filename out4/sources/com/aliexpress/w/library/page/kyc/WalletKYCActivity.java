package com.aliexpress.w.library.page.kyc;

import android.os.Bundle;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.b;
import androidx.lifecycle.d1;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.moduleaisku.viewmodel.a1;
import com.aliexpress.w.library.page.base.AEWBaseActivity;
import com.aliexpress.w.library.page.open.bean.OpenWalletData;
import com.aliexpress.w.library.page.open.fragment.PasswordVerifyFragment;
import com.aliexpress.w.library.page.open.rep.OpenWalletStartRepository;
import com.aliexpress.w.library.page.open.source.OpenWalletStartDataSource;
import com.aliexpress.w.library.page.open.vm.n;
import hd1.e;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import kotlin.l;
import le1.c;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0014¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\f\u0010\u0003¨\u0006\r"}, d2 = {"Lcom/aliexpress/w/library/page/kyc/WalletKYCActivity;", "Lcom/aliexpress/w/library/page/base/AEWBaseActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "Lkotlin/l;", "onCreate", "(Landroid/os/Bundle;)V", "Lcom/aliexpress/w/library/page/open/vm/n;", "providerOpenWalletModel", "()Lcom/aliexpress/w/library/page/open/vm/n;", "onBackPressed", "module-w_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nWalletKYCActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WalletKYCActivity.kt\ncom/aliexpress/w/library/page/kyc/WalletKYCActivity\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,82:1\n1855#2,2:83\n*S KotlinDebug\n*F\n+ 1 WalletKYCActivity.kt\ncom/aliexpress/w/library/page/kyc/WalletKYCActivity\n*L\n53#1:83,2\n*E\n"})
public final class WalletKYCActivity extends AEWBaseActivity {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public e b;

    public static void o(WalletKYCActivity walletKYCActivity, OpenWalletData openWalletData) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-251659902")) {
            iSurgeon.surgeon$dispatch("-251659902", new Object[]{walletKYCActivity, openWalletData});
        } else {
            walletKYCActivity.finish();
        }
    }

    @Override // com.aliexpress.w.library.page.base.AEWBaseActivity
    public /* bridge */ /* synthetic */ String getSPM_B() {
        return null;
    }

    @Override // com.aliexpress.w.library.page.base.AEWBaseActivity
    public /* bridge */ /* synthetic */ boolean needContainerAutoSpmTrack() {
        return true;
    }

    public void onBackPressed() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-118474090")) {
            iSurgeon.surgeon$dispatch("-118474090", new Object[]{this});
        } else {
            setResult(0);
            super.onBackPressed();
        }
    }

    @Override // com.aliexpress.w.library.page.base.AEWBaseActivity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        Set<String> setKeySet;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "254865527")) {
            iSurgeon.surgeon$dispatch("254865527", new Object[]{this, savedInstanceState});
            return;
        }
        super.onCreate(savedInstanceState);
        e eVarB = e.b(getLayoutInflater());
        i.e(eVarB, "inflate(layoutInflater)");
        this.b = eVarB;
        setContentView(eVarB.a());
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-22601759")) {
            iSurgeon2.surgeon$dispatch("-22601759", new Object[]{this, Boolean.FALSE});
        } else {
            e eVar = this.b;
            if (eVar == null) {
                i.o("mBinding");
                throw null;
            }
            eVar.d.setVisibility(8);
        }
        n nVarProviderOpenWalletModel = providerOpenWalletModel();
        if (nVarProviderOpenWalletModel == null) {
            i.o("mOpenWalletModel");
            throw null;
        }
        nVarProviderOpenWalletModel.O0().f(this, new a1(this, 3));
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        supportFragmentManager.getClass();
        b bVar = new b(supportFragmentManager);
        PasswordVerifyFragment passwordVerifyFragment = new PasswordVerifyFragment();
        Bundle bundle = new Bundle();
        JSONObject jSONObject = new JSONObject();
        Bundle extras = getIntent().getExtras();
        if (extras != null && (setKeySet = extras.keySet()) != null) {
            for (String str : setKeySet) {
                Bundle extras2 = getIntent().getExtras();
                i.c(extras2);
                jSONObject.put(str, extras2.get(str));
            }
        }
        bundle.putSerializable("pageData", jSONObject);
        passwordVerifyFragment.setArguments(bundle);
        l lVar = l.a;
        bVar.j(2131363631, passwordVerifyFragment, "password_verify_page");
        bVar.o(false);
    }

    @NotNull
    public n providerOpenWalletModel() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "385287813") ? (n) iSurgeon.surgeon$dispatch("385287813", new Object[]{this}) : (n) d1.b(this, new c(new OpenWalletStartRepository(new OpenWalletStartDataSource()))).a(n.class);
    }

    @Override // com.aliexpress.w.library.page.base.AEWBaseActivity
    public /* bridge */ /* synthetic */ boolean skipViewPagerTrack() {
        return false;
    }
}
