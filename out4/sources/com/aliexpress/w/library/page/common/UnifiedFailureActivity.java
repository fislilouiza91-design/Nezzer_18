package com.aliexpress.w.library.page.common;

import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import androidx.appcompat.app.t;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.b;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.w.library.page.base.AEWBaseActivity;
import com.aliexpress.w.library.page.common.bean.Navigation;
import com.aliexpress.w.library.page.open.fragment.UnifiedFailureFragment;
import hd1.e;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u0000 \u000f2\u00020\u0001:\u0001\u0010B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u0011"}, d2 = {"Lcom/aliexpress/w/library/page/common/UnifiedFailureActivity;", "Lcom/aliexpress/w/library/page/base/AEWBaseActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "Lkotlin/l;", "onCreate", "(Landroid/os/Bundle;)V", "", "needTrack", "()Z", "", "getPage", "()Ljava/lang/String;", "Companion", "a", "module-w_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nUnifiedFailureActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UnifiedFailureActivity.kt\ncom/aliexpress/w/library/page/common/UnifiedFailureActivity\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,74:1\n1#2:75\n*E\n"})
public final class UnifiedFailureActivity extends AEWBaseActivity {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    @NotNull
    public static final String BUTTON_TEXT = "buttonText";

    @NotNull
    public static final String ERROR_CODE = "errorCode";

    @NotNull
    public static final String ERROR_MSG = "errorMsg";

    @NotNull
    public static final String ERROR_SOURCE = "errorSource";

    @NotNull
    public static final String ERROR_TITLE = "errorTitle";

    @NotNull
    public static final String ICON = "icon";
    public e b;

    @NotNull
    public String getPage() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "349705339") ? (String) iSurgeon.surgeon$dispatch("349705339", new Object[]{this}) : "CommonResult";
    }

    @Override // com.aliexpress.w.library.page.base.AEWBaseActivity
    public /* bridge */ /* synthetic */ String getSPM_B() {
        return null;
    }

    @Override // com.aliexpress.w.library.page.base.AEWBaseActivity
    public /* bridge */ /* synthetic */ boolean needContainerAutoSpmTrack() {
        return true;
    }

    public boolean needTrack() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-193676231")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-193676231", new Object[]{this})).booleanValue();
        }
        return true;
    }

    @Override // com.aliexpress.w.library.page.base.AEWBaseActivity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1196960943")) {
            iSurgeon.surgeon$dispatch("1196960943", new Object[]{this, savedInstanceState});
            return;
        }
        super.onCreate(savedInstanceState);
        e eVarB = e.b(getLayoutInflater());
        i.e(eVarB, "inflate(layoutInflater)");
        this.b = eVarB;
        setContentView(eVarB.a());
        if (Build.VERSION.SDK_INT != 26) {
            setRequestedOrientation(1);
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "587896454")) {
            iSurgeon2.surgeon$dispatch("587896454", new Object[]{this});
            return;
        }
        UnifiedFailureFragment unifiedFailureFragmentA = UnifiedFailureFragment.q.a();
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        b bVarA = t.a(supportFragmentManager, supportFragmentManager);
        JSONObject jSONObject = new JSONObject();
        Intent intent = getIntent();
        jSONObject.put("errorCode", intent.getStringExtra("errorCode"));
        jSONObject.put(ERROR_TITLE, intent.getStringExtra(ERROR_TITLE));
        jSONObject.put("errorMsg", intent.getStringExtra("errorMsg"));
        jSONObject.put(ERROR_SOURCE, intent.getStringExtra(ERROR_SOURCE));
        jSONObject.put(BUTTON_TEXT, getString(2131891577));
        jSONObject.put("icon", "https://ae-pic-a1.aliexpress-media.com/kf/Se4ea5e9edd58466f956afed21d1a3376g.png");
        Bundle bundle = new Bundle();
        bundle.putSerializable("pageData", jSONObject);
        Navigation navigation = new Navigation();
        navigation.setTitle("State");
        l lVar = l.a;
        bundle.putSerializable("navigation", navigation);
        unifiedFailureFragmentA.setArguments(bundle);
        bVarA.g(2131363631, unifiedFailureFragmentA, (String) null, 1);
        bVarA.o(true);
        e eVar = this.b;
        if (eVar != null) {
            eVar.d.setVisibility(8);
        } else {
            i.o("mBinding");
            throw null;
        }
    }

    @Override // com.aliexpress.w.library.page.base.AEWBaseActivity
    public /* bridge */ /* synthetic */ boolean skipViewPagerTrack() {
        return false;
    }
}
