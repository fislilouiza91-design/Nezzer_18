package l60;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.framework.base.AEBasicActivity;
import com.aliexpress.module.feedback.region.us.NewFeedbackFragment;
import com.aliexpress.module.feedback_remote_service.FeedbackRemoteServiceFinder;
import java.util.Map;
import kotlin.collections.q;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final d a = new d();

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[FeedbackRemoteServiceFinder.InstallState.values().length];
            iArr[FeedbackRemoteServiceFinder.InstallState.SWITCH_DOWNGRADE.ordinal()] = 1;
            iArr[FeedbackRemoteServiceFinder.InstallState.INSTALLED.ordinal()] = 2;
            a = iArr;
        }
    }

    public final Bundle a(AppCompatActivity appCompatActivity, JSONObject jSONObject, String str) {
        String string;
        boolean z = false;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "817305461")) {
            return (Bundle) iSurgeon.surgeon$dispatch("817305461", new Object[]{this, appCompatActivity, jSONObject, str});
        }
        Bundle bundle = new Bundle();
        Object obj = jSONObject.get("productId");
        bundle.putString("productId", obj != null ? obj.toString() : null);
        Object obj2 = jSONObject.get("filterType");
        bundle.putString("feedbackFilter", obj2 != null ? obj2.toString() : null);
        AEBasicActivity aEBasicActivity = appCompatActivity instanceof AEBasicActivity ? (AEBasicActivity) appCompatActivity : null;
        bundle.putString("pageFrom", aEBasicActivity != null ? aEBasicActivity.fromPage : null);
        Object obj3 = jSONObject.get("pageFrom");
        bundle.putString("sellerAdminSeq", obj3 != null ? obj3.toString() : null);
        Object obj4 = jSONObject.get("isCloth");
        if (obj4 != null && (string = obj4.toString()) != null) {
            z = Boolean.parseBoolean(string);
        }
        bundle.putBoolean("clothesReview", z);
        String string2 = jSONObject.getString("filterId");
        if (string2 != null) {
            bundle.putString("filterId", string2);
        }
        String string3 = jSONObject.getString("filterType");
        if (string3 != null) {
            bundle.putString("filterType", string3);
        }
        String string4 = jSONObject.getString("hitReviewGalleryExp");
        if (string4 != null) {
            bundle.putString("hitReviewGalleryExp", string4);
        }
        Boolean bool = jSONObject.getBoolean("useNewGalleryStyle");
        if (bool != null) {
            bundle.putBoolean("useNewGalleryStyle", bool.booleanValue());
        }
        if (str != null) {
            bundle.putString("pdpReviewParams", str);
        }
        bundle.putString("params", jSONObject.toJSONString());
        return bundle;
    }

    public final void b(@NotNull AppCompatActivity appCompatActivity, @NotNull JSONObject jSONObject, @Nullable String str, @Nullable String str2, @NotNull kv1.a<l> aVar, @NotNull kv1.a<l> aVar2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1825633427")) {
            iSurgeon.surgeon$dispatch("1825633427", new Object[]{this, appCompatActivity, jSONObject, str, str2, aVar, aVar2});
            return;
        }
        int i = a.a[FeedbackRemoteServiceFinder.d.e(appCompatActivity).ordinal()];
        if (i == 1) {
            NewFeedbackFragment newFeedbackFragment = new NewFeedbackFragment();
            newFeedbackFragment.setArguments(a(appCompatActivity, jSONObject, str2));
            c(appCompatActivity, newFeedbackFragment, aVar, aVar2);
        } else {
            if (i != 2) {
                FeedbackRemoteServiceFinder.d(str);
                return;
            }
            co0.a aVarB = FeedbackRemoteServiceFinder.b();
            Fragment newFeedbackFragment2 = aVarB != null ? aVarB.getNewFeedbackFragment((Map) null) : null;
            if (newFeedbackFragment2 == null) {
                FeedbackRemoteServiceFinder.d(str);
            } else {
                newFeedbackFragment2.setArguments(a(appCompatActivity, jSONObject, str2));
                c(appCompatActivity, newFeedbackFragment2, aVar, aVar2);
            }
        }
    }

    public final void c(AppCompatActivity appCompatActivity, Fragment fragment, kv1.a<l> aVar, kv1.a<l> aVar2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "683544524")) {
            iSurgeon.surgeon$dispatch("683544524", new Object[]{this, appCompatActivity, fragment, aVar, aVar2});
        } else {
            f.a.c(appCompatActivity, 2131363523, fragment, "FeedbackFragment", q.b(new f.b(2131366872, 14)), false, false, aVar, aVar2);
        }
    }
}
