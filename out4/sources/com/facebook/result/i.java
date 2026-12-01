package com.facebook.result;

import android.content.ComponentName;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.d;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.alibaba.global.payment.ui.widgets.n0;
import com.facebook.internal.CallbackManagerImpl;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kv1.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/facebook/login/i;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "facebook-common_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public class i extends Fragment {

    @Nullable
    public String a;

    @Nullable
    public LoginClient.Request b;
    public LoginClient c;
    public d<Intent> d;
    public View e;

    public static final class a implements LoginClient.a {
        public a() {
        }

        @Override // com.facebook.login.LoginClient.a
        public final void a() {
            View view = i.this.e;
            if (view != null) {
                view.setVisibility(0);
            } else {
                kotlin.jvm.internal.i.o("progressBar");
                throw null;
            }
        }

        @Override // com.facebook.login.LoginClient.a
        public final void b() {
            View view = i.this.e;
            if (view != null) {
                view.setVisibility(8);
            } else {
                kotlin.jvm.internal.i.o("progressBar");
                throw null;
            }
        }
    }

    @NotNull
    public final LoginClient E2() {
        LoginClient loginClient = this.c;
        if (loginClient != null) {
            return loginClient;
        }
        kotlin.jvm.internal.i.o("loginClient");
        throw null;
    }

    public final void onActivityResult(int i, int i2, @Nullable Intent intent) {
        super.onActivityResult(i, i2, intent);
        E2().onActivityResult(i, i2, intent);
    }

    public final void onCreate(@Nullable Bundle bundle) {
        Bundle bundleExtra;
        super.onCreate(bundle);
        LoginClient loginClient = bundle == null ? null : (LoginClient) bundle.getParcelable("loginClient");
        if (loginClient != null) {
            loginClient.setFragment(this);
        } else {
            loginClient = new LoginClient(this);
        }
        this.c = loginClient;
        E2().setOnCompletedListener(new n0(this));
        final FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        ComponentName callingActivity = activity.getCallingActivity();
        if (callingActivity != null) {
            this.a = callingActivity.getPackageName();
        }
        Intent intent = activity.getIntent();
        if (intent != null && (bundleExtra = intent.getBundleExtra("com.facebook.LoginFragment:Request")) != null) {
            this.b = (LoginClient.Request) bundleExtra.getParcelable(ProtocolConst.KEY_REQUEST);
        }
        d<Intent> dVarRegisterForActivityResult = registerForActivityResult(new e1.d(), new com.alibaba.aliexpresshd.home.ui.i(new l<ActivityResult, kotlin.l>() { // from class: com.facebook.login.LoginFragment$getLoginMethodHandlerCallback$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((androidx.activity.result.ActivityResult) obj);
                return kotlin.l.a;
            }

            public final void invoke(@NotNull androidx.activity.result.ActivityResult activityResult) {
                i.f(activityResult, "result");
                if (activityResult.getResultCode() != -1) {
                    activity.finish();
                    return;
                }
                LoginClient loginClientE2 = this.this$0.E2();
                LoginClient.INSTANCE.getClass();
                loginClientE2.onActivityResult(CallbackManagerImpl.RequestCodeOffset.Login.toRequestCode(), activityResult.getResultCode(), activityResult.getData());
            }
        }));
        kotlin.jvm.internal.i.e(dVarRegisterForActivityResult, "registerForActivityResult(\n            ActivityResultContracts.StartActivityForResult(),\n            getLoginMethodHandlerCallback(activity))");
        this.d = dVarRegisterForActivityResult;
    }

    @Nullable
    public final View onCreateView(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        kotlin.jvm.internal.i.f(layoutInflater, "inflater");
        View viewInflate = layoutInflater.inflate(2131558974, viewGroup, false);
        View viewFindViewById = viewInflate.findViewById(2131362838);
        kotlin.jvm.internal.i.e(viewFindViewById, "view.findViewById<View>(R.id.com_facebook_login_fragment_progress_bar)");
        this.e = viewFindViewById;
        E2().setBackgroundProcessingListener(new a());
        return viewInflate;
    }

    public final void onDestroy() {
        E2().cancelCurrentHandler();
        super.onDestroy();
    }

    public final void onPause() {
        super.onPause();
        View view = getView();
        View viewFindViewById = view == null ? null : view.findViewById(2131362838);
        if (viewFindViewById != null) {
            viewFindViewById.setVisibility(8);
        }
    }

    public final void onResume() {
        super.onResume();
        if (this.a != null) {
            E2().startOrContinueAuth(this.b);
            return;
        }
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        activity.finish();
    }

    public final void onSaveInstanceState(@NotNull Bundle bundle) {
        kotlin.jvm.internal.i.f(bundle, "outState");
        super.onSaveInstanceState(bundle);
        bundle.putParcelable("loginClient", E2());
    }
}
