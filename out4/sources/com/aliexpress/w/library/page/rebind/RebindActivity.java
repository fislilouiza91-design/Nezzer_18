package com.aliexpress.w.library.page.rebind;

import android.content.Intent;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.d1;
import androidx.room.j;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.w.library.page.open.OpenWalletActivity;
import com.aliexpress.w.library.page.open.bean.OpenSourceData;
import com.aliexpress.w.library.page.open.rep.OpenWalletStartRepository;
import com.aliexpress.w.library.page.open.vm.n;
import com.aliexpress.w.library.page.rebind.fragment.RebindCPFFragment;
import com.aliexpress.w.library.page.rebind.fragment.RebindResultFragment;
import com.aliexpress.w.library.page.rebind.fragment.RebindVerifyFragment;
import com.aliexpress.w.library.page.rebind.rep.RebindWalletStartDataSource;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.i0;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import le1.c;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pe1.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u000f2\u00020\u0001:\u0001\u0010B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0004H\u0014¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0014¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005H\u0014¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u0011"}, d2 = {"Lcom/aliexpress/w/library/page/rebind/RebindActivity;", "Lcom/aliexpress/w/library/page/open/OpenWalletActivity;", "<init>", "()V", "", "", "handleInitMap", "()Ljava/util/Map;", "Lcom/aliexpress/w/library/page/open/vm/n;", "providerOpenWalletModel", "()Lcom/aliexpress/w/library/page/open/vm/n;", "type", "Landroidx/fragment/app/Fragment;", "createFragment", "(Ljava/lang/String;)Landroidx/fragment/app/Fragment;", "Companion", "a", "module-w_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRebindActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RebindActivity.kt\ncom/aliexpress/w/library/page/rebind/RebindActivity\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,70:1\n1#2:71\n*E\n"})
public final class RebindActivity extends OpenWalletActivity {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    @NotNull
    public static final String PAGE_TAG = "RefundContainerFragment";

    @Override // com.aliexpress.w.library.page.open.OpenWalletActivity
    @NotNull
    public Fragment createFragment(@Nullable String type) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "169259587")) {
            return (Fragment) iSurgeon.surgeon$dispatch("169259587", new Object[]{this, type});
        }
        if (type == null) {
            throw new RuntimeException("Invalid fragment  name: null!.");
        }
        int iHashCode = type.hashCode();
        if (iHashCode != -1851541875) {
            if (iHashCode != 1929179130) {
                if (iHashCode == 1929194426 && type.equals("refund_verify_sms")) {
                    return new RebindVerifyFragment();
                }
            } else if (type.equals("refund_verify_cpf")) {
                return new RebindCPFFragment();
            }
        } else if (type.equals("refund_check_page")) {
            return new RebindResultFragment();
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
        if (InstrumentAPI.support(iSurgeon, "-47927506")) {
            return (Map) iSurgeon.surgeon$dispatch("-47927506", new Object[]{this});
        }
        LinkedHashMap linkedHashMapS = i0.s(super.handleInitMap());
        JSONObject jSONObjectB = a.a.b();
        if (jSONObjectB != null) {
            String jSONString = jSONObjectB.toJSONString();
            i.e(jSONString, "it.toJSONString()");
            linkedHashMapS.put("bizParams", jSONString);
        }
        Intent intent = getIntent();
        if (intent != null && (stringExtra = intent.getStringExtra("bizScene")) != null) {
            linkedHashMapS.put(OpenSourceData.BIZ_SCENE_URL, stringExtra);
        }
        return linkedHashMapS;
    }

    @Override // com.aliexpress.w.library.page.open.OpenWalletActivity, com.aliexpress.w.library.page.base.AEWBaseActivity
    public /* bridge */ /* synthetic */ boolean needContainerAutoSpmTrack() {
        return true;
    }

    @Override // com.aliexpress.w.library.page.open.OpenWalletActivity
    @NotNull
    public n providerOpenWalletModel() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1582412474") ? (n) iSurgeon.surgeon$dispatch("1582412474", new Object[]{this}) : (n) d1.b(this, new c(new OpenWalletStartRepository(new RebindWalletStartDataSource()))).a(n.class);
    }

    @Override // com.aliexpress.w.library.page.open.OpenWalletActivity, com.aliexpress.w.library.page.base.AEWBaseActivity
    public /* bridge */ /* synthetic */ boolean skipViewPagerTrack() {
        return false;
    }
}
