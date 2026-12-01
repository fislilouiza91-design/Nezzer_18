package l60;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.feedback.buyershow.BuyerShowAlbumFragment;
import com.aliexpress.module.feedback_remote_service.FeedbackRemoteServiceFinder;
import java.util.Map;
import kotlin.collections.r;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final c a = new c();

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[FeedbackRemoteServiceFinder.InstallState.values().length];
            iArr[FeedbackRemoteServiceFinder.InstallState.SWITCH_DOWNGRADE.ordinal()] = 1;
            iArr[FeedbackRemoteServiceFinder.InstallState.INSTALLED.ordinal()] = 2;
            a = iArr;
        }
    }

    public final Bundle a(JSONObject jSONObject, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1476245146")) {
            return (Bundle) iSurgeon.surgeon$dispatch("1476245146", new Object[]{this, jSONObject, str});
        }
        Bundle bundleA = androidx.recyclerview.widget.c.a("productId", str);
        bundleA.putString("sellerAdminSeq", jSONObject.getString("sellerAdminSeq"));
        bundleA.putString("pageFrom", "detail");
        return bundleA;
    }

    public final void b(@NotNull AppCompatActivity appCompatActivity, @NotNull JSONObject jSONObject, @Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "891412441")) {
            iSurgeon.surgeon$dispatch("891412441", new Object[]{this, appCompatActivity, jSONObject, str});
            return;
        }
        int i = a.a[FeedbackRemoteServiceFinder.d.e(appCompatActivity).ordinal()];
        if (i == 1) {
            BuyerShowAlbumFragment buyerShowAlbumFragment = new BuyerShowAlbumFragment();
            buyerShowAlbumFragment.setArguments(a(jSONObject, str));
            c(appCompatActivity, buyerShowAlbumFragment);
        } else {
            if (i != 2) {
                FeedbackRemoteServiceFinder.d(str);
                return;
            }
            co0.a aVarB = FeedbackRemoteServiceFinder.b();
            Fragment buyerShowAlbumFragment2 = aVarB != null ? aVarB.getBuyerShowAlbumFragment((Map) null) : null;
            if (buyerShowAlbumFragment2 == null) {
                FeedbackRemoteServiceFinder.d(str);
            } else {
                buyerShowAlbumFragment2.setArguments(a(jSONObject, str));
                c(appCompatActivity, buyerShowAlbumFragment2);
            }
        }
    }

    public final void c(AppCompatActivity appCompatActivity, Fragment fragment) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1870594026")) {
            iSurgeon.surgeon$dispatch("-1870594026", new Object[]{this, appCompatActivity, fragment});
        } else {
            f.a.c(appCompatActivity, 2131363475, fragment, "BuyerShowFragment", r.g(new f.b[]{new f.b(2131366872, 14), new f.b(2131362223, 14)}), false, false, null, null);
        }
    }
}
