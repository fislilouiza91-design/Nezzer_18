package l60;

import android.os.Bundle;
import android.os.Parcelable;
import androidx.fragment.app.Fragment;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.moduleaidetail.ui.AIProductDetailActivity;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.module.feedback.region.us.NewFeedbackFragment;
import com.aliexpress.module.feedback_remote_service.FeedbackRemoteServiceFinder;
import com.aliexpress.service.nav.Nav;
import com.aliexpress.service.utils.l;
import java.util.ArrayList;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final e a = new e();

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[FeedbackRemoteServiceFinder.InstallState.values().length];
            iArr[FeedbackRemoteServiceFinder.InstallState.SWITCH_DOWNGRADE.ordinal()] = 1;
            iArr[FeedbackRemoteServiceFinder.InstallState.INSTALLED.ordinal()] = 2;
            a = iArr;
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
    public final void a(@NotNull AIProductDetailActivity aIProductDetailActivity, @Nullable String str, int i, @Nullable String[] strArr, @Nullable String[] strArr2, @Nullable String str2) {
        co0.a aVarB;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-628984039")) {
            iSurgeon.surgeon$dispatch("-628984039", new Object[]{this, aIProductDetailActivity, str, Integer.valueOf(i), strArr, strArr2, str2});
            return;
        }
        Fragment fragmentB = aIProductDetailActivity.getSupportFragmentManager().B("FeedbackFragment");
        if (fragmentB == null) {
            return;
        }
        int i2 = a.a[FeedbackRemoteServiceFinder.d.f(false).ordinal()];
        ArrayList<? extends Parcelable> arrayListD3 = null;
        String strE3 = InitSecurityBridge.BLANK_STRING;
        if (i2 != 1) {
            if (i2 == 2 && (aVarB = FeedbackRemoteServiceFinder.b()) != null) {
                String strNewFeedbackFrg_GetCurfilterId = aVarB.newFeedbackFrg_GetCurfilterId(fragmentB);
                if (strNewFeedbackFrg_GetCurfilterId != null) {
                    strE3 = strNewFeedbackFrg_GetCurfilterId;
                }
                ArrayList<? extends Parcelable> arrayListNewFeedbackFrg_GetAlreadyObtainedPicViewList = aVarB.newFeedbackFrg_GetAlreadyObtainedPicViewList(fragmentB);
                if (arrayListNewFeedbackFrg_GetAlreadyObtainedPicViewList != null) {
                    arrayListD3 = arrayListNewFeedbackFrg_GetAlreadyObtainedPicViewList;
                }
            }
        } else if (fragmentB instanceof NewFeedbackFragment) {
            NewFeedbackFragment newFeedbackFragment = (NewFeedbackFragment) fragmentB;
            strE3 = newFeedbackFragment.e3();
            arrayListD3 = newFeedbackFragment.d3();
        }
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList("inputPicViewList", arrayListD3);
        bundle.putInt("originModule", 257);
        bundle.putString("productId", str);
        bundle.putString("filterValue", strE3);
        bundle.putInt("position", i);
        bundle.putStringArray("imgUrls", strArr2);
        bundle.putStringArray("thumbnails", strArr);
        bundle.putBoolean("needTrack", true);
        bundle.putString("titleText", str2);
        bundle.putString("page", "ProductFullImg");
        try {
            Nav.d(aIProductDetailActivity).C(bundle).z("https://m.aliexpress.com/app/pic_view.html");
        } catch (Exception e) {
            l.d("EvaluationPicViewJump", e, new Object[0]);
        }
    }
}
