package com.alibaba.aliexpresshd.push;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.moduleaidetail.ui.bottombar.BottomBarView;
import com.aliexpress.framework.base.AEBasicActivity;
import com.aliexpress.framework.base.AEBasicFragment;
import com.aliexpress.module.push.service.pojo.NotificationDialogConfig;
import com.aliexpress.sky.user.ui.fragments.login.SkySMSLoginVerifyFragment;
import com.aliexpress.sky.user.util.c0;
import com.aliexpress.sky.user.widgets.SkyEditTextForEmailOrPhone;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/alibaba/aliexpresshd/push/NotificationSubscribeDialogFragment;", "Lcom/aliexpress/framework/base/AEBasicFragment;", "<init>", "()V", "a", "module-push_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class NotificationSubscribeDialogFragment extends AEBasicFragment {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public static final a f8740c = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public NotificationDialogConfig f8741a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public String f8742b;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final HashMap<String, String> a(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-36313339")) {
                return (HashMap) iSurgeon.surgeon$dispatch("-36313339", new Object[]{this, str});
            }
            HashMap<String, String> map = new HashMap<>();
            if (!TextUtils.isEmpty(str)) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                String str2 = InstrumentAPI.support(iSurgeon2, "1659944748") ? (String) iSurgeon2.surgeon$dispatch("1659944748", new Object[]{this}) : "bizCode";
                kotlin.jvm.internal.i.c(str);
                map.put(str2, str);
            }
            return map;
        }

        @NotNull
        public final String b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "59944360") ? (String) iSurgeon.surgeon$dispatch("59944360", new Object[]{this}) : "biz_code";
        }

        @NotNull
        public final String c() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1736964676") ? (String) iSurgeon.surgeon$dispatch("-1736964676", new Object[]{this}) : "dialog_cfg";
        }

        @NotNull
        public final String d() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "971054767") ? (String) iSurgeon.surgeon$dispatch("971054767", new Object[]{this}) : "NotificationSubscribeDialogFragment";
        }
    }

    public static void E2(NotificationSubscribeDialogFragment notificationSubscribeDialogFragment, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1087702916")) {
            iSurgeon.surgeon$dispatch("-1087702916", new Object[]{notificationSubscribeDialogFragment, view});
            return;
        }
        aj1.j.c(notificationSubscribeDialogFragment.G2(), "Notification_Pop_Cross_Click", f8740c.a(notificationSubscribeDialogFragment.f8742b));
        LayoutInflater.Factory activity = notificationSubscribeDialogFragment.getActivity();
        z zVar = activity instanceof z ? (z) activity : null;
        if (zVar == null) {
            return;
        }
        zVar.onCloseClicked();
    }

    public static void F2(NotificationSubscribeDialogFragment notificationSubscribeDialogFragment, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1330201150")) {
            iSurgeon.surgeon$dispatch("1330201150", new Object[]{notificationSubscribeDialogFragment, view});
            return;
        }
        aj1.j.c(notificationSubscribeDialogFragment.G2(), "Notification_Pop_Go_Click", f8740c.a(notificationSubscribeDialogFragment.f8742b));
        LayoutInflater.Factory activity = notificationSubscribeDialogFragment.getActivity();
        z zVar = activity instanceof z ? (z) activity : null;
        if (zVar == null) {
            return;
        }
        zVar.onGotoSettingClicked();
    }

    public final String G2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1366621598")) {
            return (String) iSurgeon.surgeon$dispatch("1366621598", new Object[]{this});
        }
        AEBasicActivity activity = getActivity();
        AEBasicActivity aEBasicActivity = activity instanceof AEBasicActivity ? activity : null;
        if (aEBasicActivity == null) {
            return null;
        }
        return aEBasicActivity.getPage();
    }

    public final String H2(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "360453039")) {
            return (String) iSurgeon.surgeon$dispatch("360453039", new Object[]{this, str, str2});
        }
        if (TextUtils.isEmpty(str)) {
            return str2;
        }
        kotlin.jvm.internal.i.c(str);
        return str;
    }

    public final void onActivityCreated(@Nullable Bundle bundle) {
        final int i10 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1191354236")) {
            iSurgeon.surgeon$dispatch("-1191354236", new Object[]{this, bundle});
            return;
        }
        super.onActivityCreated(bundle);
        NotificationDialogConfig notificationDialogConfig = this.f8741a;
        String title = notificationDialogConfig == null ? null : notificationDialogConfig.getTitle();
        String string = getString(2131889300);
        kotlin.jvm.internal.i.e(string, "getString(R.string.m_push_subscribe_title)");
        String strH2 = H2(title, string);
        NotificationDialogConfig notificationDialogConfig2 = this.f8741a;
        String desc = notificationDialogConfig2 == null ? null : notificationDialogConfig2.getDesc();
        String string2 = getString(2131889299);
        kotlin.jvm.internal.i.e(string2, "getString(R.string.m_push_subscribe_content)");
        String strH3 = H2(desc, string2);
        NotificationDialogConfig notificationDialogConfig3 = this.f8741a;
        String btnText = notificationDialogConfig3 == null ? null : notificationDialogConfig3.getBtnText();
        String string3 = getString(2131889298);
        kotlin.jvm.internal.i.e(string3, "getString(R.string.m_push_subscribe_btn_content)");
        String strH4 = H2(btnText, string3);
        NotificationDialogConfig notificationDialogConfig4 = this.f8741a;
        String img = notificationDialogConfig4 == null ? null : notificationDialogConfig4.getImg();
        if (TextUtils.isEmpty(img)) {
            View view = getView();
            ((RemoteImageView) (view == null ? null : view.findViewById(2131365881))).setVisibility(8);
            View view2 = getView();
            ((ImageView) (view2 == null ? null : view2.findViewById(2131365882))).setVisibility(0);
            View view3 = getView();
            ((ImageView) (view3 == null ? null : view3.findViewById(2131365882))).setImageResource(2131232400);
        } else {
            View view4 = getView();
            ((RemoteImageView) (view4 == null ? null : view4.findViewById(2131365881))).setVisibility(0);
            View view5 = getView();
            ((RemoteImageView) (view5 == null ? null : view5.findViewById(2131365881))).load(img);
            View view6 = getView();
            ((ImageView) (view6 == null ? null : view6.findViewById(2131365882))).setVisibility(8);
        }
        View view7 = getView();
        ((TextView) (view7 == null ? null : view7.findViewById(2131368062))).setText(strH2);
        View view8 = getView();
        ((TextView) (view8 == null ? null : view8.findViewById(2131367211))).setText(strH3);
        View view9 = getView();
        ((TextView) (view9 == null ? null : view9.findViewById(2131367441))).setText(strH4);
        View view10 = getView();
        ((TextView) (view10 == null ? null : view10.findViewById(2131367441))).setOnClickListener(new View.OnClickListener() { // from class: com.alibaba.aliexpresshd.push.x
            @Override // android.view.View.OnClickListener
            public final void onClick(View view11) {
                switch (i10) {
                    case 0:
                        NotificationSubscribeDialogFragment.F2((NotificationSubscribeDialogFragment) this, view11);
                        break;
                    case 1:
                        BottomBarView.m(view11, (BottomBarView) this);
                        break;
                    case 2:
                        SkyEditTextForEmailOrPhone.j((SkyEditTextForEmailOrPhone) this, view11);
                        break;
                    default:
                        SkySMSLoginVerifyFragment skySMSLoginVerifyFragment = (SkySMSLoginVerifyFragment) this;
                        String inputContent = skySMSLoginVerifyFragment.n.getInputContent();
                        if (com.aliexpress.service.utils.x.f(inputContent) && inputContent.length() == 6) {
                            skySMSLoginVerifyFragment.q.setVisibility(8);
                            c0.f("Register_DoCellPhoneCreateAccount", (Map) null);
                            yl.d.c().f(skySMSLoginVerifyFragment.h + "-" + skySMSLoginVerifyFragment.i, new u61.b(skySMSLoginVerifyFragment, inputContent));
                            break;
                        }
                        break;
                }
            }
        });
        View view11 = getView();
        ((ImageView) (view11 != null ? view11.findViewById(2131364161) : null)).setOnClickListener(new y(this, 0));
    }

    public final void onCreate(@Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1880888177")) {
            iSurgeon.surgeon$dispatch("-1880888177", new Object[]{this, bundle});
            return;
        }
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        Serializable serializable = arguments == null ? null : arguments.getSerializable("dialog_cfg");
        this.f8741a = serializable instanceof NotificationDialogConfig ? (NotificationDialogConfig) serializable : null;
        Bundle arguments2 = getArguments();
        this.f8742b = arguments2 != null ? arguments2.getString("biz_code") : null;
    }

    @Nullable
    public final View onCreateView(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "545987477")) {
            return (View) iSurgeon.surgeon$dispatch("545987477", new Object[]{this, layoutInflater, viewGroup, bundle});
        }
        kotlin.jvm.internal.i.f(layoutInflater, "inflater");
        return layoutInflater.inflate(2131558450, viewGroup, false);
    }
}
