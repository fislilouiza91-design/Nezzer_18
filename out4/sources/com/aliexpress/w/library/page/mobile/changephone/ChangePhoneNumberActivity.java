package com.aliexpress.w.library.page.mobile.changephone;

import android.content.Intent;
import android.net.Uri;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.d1;
import androidx.room.j;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.w.library.page.open.OpenWalletActivity;
import com.aliexpress.w.library.page.open.bean.OpenSourceData;
import com.aliexpress.w.library.page.open.rep.OpenWalletStartRepository;
import com.aliexpress.w.library.page.open.source.SimpleWalletStartDataSource;
import com.aliexpress.w.library.page.open.vm.n;
import com.huawei.hms.support.feature.result.CommonConstant;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.i0;
import kotlin.collections.s;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0014¢\u0006\u0004\b\u0006\u0010\u0004J\u0019\u0010\t\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0014¢\u0006\u0004\b\t\u0010\nJ/\u0010\u0010\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u000b2\u0016\u0010\u000f\u001a\u0012\u0012\u0004\u0012\u00020\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0014¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0016\u001a\u00020\u00052\b\u0010\u0015\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u000eH\u0014¢\u0006\u0004\b\u001a\u0010\u001bJ\u001b\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0\rH\u0014¢\u0006\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Lcom/aliexpress/w/library/page/mobile/changephone/ChangePhoneNumberActivity;", "Lcom/aliexpress/w/library/page/open/OpenWalletActivity;", "Lwe1/a$a;", "<init>", "()V", "Lkotlin/l;", "initData", "Landroid/content/Intent;", "newIntent", "onNewIntent", "(Landroid/content/Intent;)V", "", CommonConstant.KEY_STATUS, "", "", "params", "onResult", "(ILjava/util/Map;)V", "Lcom/aliexpress/w/library/page/open/vm/n;", "providerOpenWalletModel", "()Lcom/aliexpress/w/library/page/open/vm/n;", "msg", "onError", "(Ljava/lang/String;)V", "type", "Landroidx/fragment/app/Fragment;", "createFragment", "(Ljava/lang/String;)Landroidx/fragment/app/Fragment;", "handleInitMap", "()Ljava/util/Map;", "module-w_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nChangePhoneNumberActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChangePhoneNumberActivity.kt\ncom/aliexpress/w/library/page/mobile/changephone/ChangePhoneNumberActivity\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,120:1\n1549#2:121\n1620#2,3:122\n1#3:125\n*S KotlinDebug\n*F\n+ 1 ChangePhoneNumberActivity.kt\ncom/aliexpress/w/library/page/mobile/changephone/ChangePhoneNumberActivity\n*L\n57#1:121\n57#1:122,3\n*E\n"})
public final class ChangePhoneNumberActivity extends OpenWalletActivity implements we1.a.InterfaceC0138a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public String g;

    public static void u(ChangePhoneNumberActivity changePhoneNumberActivity, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "185100267")) {
            iSurgeon.surgeon$dispatch("185100267", new Object[]{changePhoneNumberActivity, view});
        } else {
            changePhoneNumberActivity.finish();
        }
    }

    @Override // com.aliexpress.w.library.page.open.OpenWalletActivity
    @NotNull
    public Fragment createFragment(@Nullable String type) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "756848172")) {
            return (Fragment) iSurgeon.surgeon$dispatch("756848172", new Object[]{this, type});
        }
        if (type == null) {
            throw new RuntimeException("Invalid fragment  name: null!.");
        }
        if (type.equals("phone_kyc_verify_page")) {
            return new ChangePhoneSmsFragment();
        }
        if (type.equals("phone_input_page")) {
            return new ChangePhoneNewBindPhoneFragment();
        }
        throw new RuntimeException(j.c('.', "Invalid fragment  name: ", type));
    }

    @Override // com.aliexpress.w.library.page.open.OpenWalletActivity, com.aliexpress.w.library.page.base.AEWBaseActivity
    public /* bridge */ /* synthetic */ String getSPM_B() {
        return null;
    }

    @Override // com.aliexpress.w.library.page.open.OpenWalletActivity
    @NotNull
    public Map<String, String> handleInitMap() {
        String stringExtra;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1201066903")) {
            return (Map) iSurgeon.surgeon$dispatch("1201066903", new Object[]{this});
        }
        Intent intent = getIntent();
        String stringExtra2 = intent != null ? intent.getStringExtra("pwdToken") : null;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String jSONString = new JSONObject(com.alibaba.global.payment.cards.d.a("pwdToken", stringExtra2)).toJSONString();
        i.e(jSONString, "JSONObject(\n            …to token)).toJSONString()");
        linkedHashMap.put("bizParams", jSONString);
        Intent intent2 = getIntent();
        if (intent2 != null && (stringExtra = intent2.getStringExtra("bizScene")) != null) {
            linkedHashMap.put(OpenSourceData.BIZ_SCENE_URL, stringExtra);
        }
        linkedHashMap.putAll(super.handleInitMap());
        return linkedHashMap;
    }

    @Override // com.aliexpress.w.library.page.open.OpenWalletActivity
    public void initData() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "53929706")) {
            iSurgeon.surgeon$dispatch("53929706", new Object[]{this});
            return;
        }
        String stringExtra = getIntent().getStringExtra("challengeMode");
        this.g = stringExtra;
        if (i.a(stringExtra, "pwdMode")) {
            v(getIntent());
        } else {
            super.initData();
        }
    }

    @Override // com.aliexpress.w.library.page.open.OpenWalletActivity, com.aliexpress.w.library.page.base.AEWBaseActivity
    public /* bridge */ /* synthetic */ boolean needContainerAutoSpmTrack() {
        return true;
    }

    @Override // com.aliexpress.w.library.page.open.OpenWalletActivity
    public void onError(@Nullable String msg) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "742167431")) {
            iSurgeon.surgeon$dispatch("742167431", new Object[]{this, msg});
            return;
        }
        getMBinding().c.getRefresh().setText(2131886775);
        getMBinding().c.getRefresh().setOnClickListener(new b(this, 0));
        super.onError(msg);
    }

    public void onNewIntent(@Nullable Intent newIntent) {
        Uri data;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1041887002")) {
            iSurgeon.surgeon$dispatch("-1041887002", new Object[]{this, newIntent});
            return;
        }
        super.onNewIntent(newIntent);
        setIntent(newIntent);
        if (i.a((newIntent == null || (data = newIntent.getData()) == null) ? null : data.getQueryParameter("bizScene"), "modify_new_phone_verify")) {
            v(newIntent);
        }
    }

    @Override // we1.a.InterfaceC0138a
    public void onResult(int status, @Nullable Map<String, String> params) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "887325642")) {
            iSurgeon.surgeon$dispatch("887325642", new Object[]{this, Integer.valueOf(status), params});
            return;
        }
        if (101 != status) {
            if (i.a(this.g, "pwdMode")) {
                finish();
            }
        } else {
            getIntent().putExtra("pwdToken", params != null ? params.get("token") : null);
            if (i.a(this.g, "pwdMode")) {
                super.initData();
            } else {
                parseURLParams();
                getMOpenWalletModel().T0().m(handleInitMap());
            }
        }
    }

    @Override // com.aliexpress.w.library.page.open.OpenWalletActivity
    @NotNull
    public n providerOpenWalletModel() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1690794161") ? (n) iSurgeon.surgeon$dispatch("1690794161", new Object[]{this}) : (n) d1.b(this, new le1.c(new OpenWalletStartRepository(new SimpleWalletStartDataSource()))).a(n.class);
    }

    @Override // com.aliexpress.w.library.page.open.OpenWalletActivity, com.aliexpress.w.library.page.base.AEWBaseActivity
    public /* bridge */ /* synthetic */ boolean skipViewPagerTrack() {
        return false;
    }

    public final void v(Intent intent) {
        Set<Map.Entry> setEntrySet;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-485011864")) {
            iSurgeon.surgeon$dispatch("-485011864", new Object[]{this, intent});
            return;
        }
        if (intent == null) {
            return;
        }
        LinkedHashMap linkedHashMapK = i0.k(new Pair[]{new Pair("extendInfo", "{\"kycScene\":\"modify_new_phone_verify\"}")});
        HashMap mapC = com.aliexpress.common.util.j.c(intent.getDataString());
        if (mapC != null && (setEntrySet = mapC.entrySet()) != null) {
            ArrayList arrayList = new ArrayList(s.m(setEntrySet));
            for (Map.Entry entry : setEntrySet) {
                Object key = entry.getKey();
                i.e(key, "it.key");
                String strDecode = Uri.decode((String) entry.getValue());
                i.e(strDecode, "decode(it.value)");
                arrayList.add((String) linkedHashMapK.put(key, strDecode));
            }
        }
        we1.a.a.a(this, linkedHashMapK, this);
    }
}
