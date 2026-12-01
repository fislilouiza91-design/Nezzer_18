package com.alibaba.aliexpresshd.push;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.SwitchCompat;
import com.alibaba.aliexpresshd.push.pojo.EdmDialogInfo;
import com.alibaba.aliexpresshd.push.pojo.NotificationSettingResult;
import com.alibaba.aliexpresshd.push.pojo.NotificationSettingResultV1;
import com.alibaba.felin.core.text.CustomTextView;
import com.alibaba.sky.exception.SkyNeedLoginException;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.common.io.net.akita.exception.AkException;
import com.aliexpress.module.message.service.IMessageService;
import com.aliexpress.service.task.task.BusinessResult;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class NotificationExtendView extends LinearLayout implements CompoundButton.OnCheckedChangeListener, b61.b, View.OnClickListener, IMessageService.NotificationSettingExtendView {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static Bundle mDataList;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public SwitchCompat f8688a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public CustomTextView f8689b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public CustomTextView f8690c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final HashMap f8691d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final HashMap f8692e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f8693f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f8694g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f8695h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f8696i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f8697j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public String f8698k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String f8699l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Context f8700m;
    protected com.aliexpress.service.task.task.async.a mTaskManager;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public String f8701n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final boolean f8702o;

    public class a implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ BusinessResult f8703a;

        public a(BusinessResult businessResult) {
            this.f8703a = businessResult;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "820147879")) {
                iSurgeon.surgeon$dispatch("820147879", new Object[]{this});
            } else {
                NotificationExtendView.access$100(NotificationExtendView.this, this.f8703a);
            }
        }
    }

    public NotificationExtendView(@NonNull Context context) {
        this(context, (AttributeSet) null);
    }

    public static void access$100(NotificationExtendView notificationExtendView, BusinessResult businessResult) {
        notificationExtendView.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-115000504")) {
            iSurgeon.surgeon$dispatch("-115000504", new Object[]{notificationExtendView, businessResult});
            return;
        }
        int i10 = businessResult.mResultCode;
        Context context = notificationExtendView.f8700m;
        if (i10 != 0) {
            if (i10 == 1) {
                AkException akException = (AkException) businessResult.getData();
                ug0.i.c(akException, (Activity) context);
                try {
                    yg0.b.a("OTHER_MODULE", "NotificationFragment", akException);
                    return;
                } catch (Exception e10) {
                    eu0.i.a("NotificationExtendView_handleGetUserSettingResult", e10);
                    com.aliexpress.service.utils.l.d("NotificationFragment", e10, new Object[0]);
                    return;
                }
            }
            return;
        }
        ArrayList<NotificationSettingResult.SettingItem> arrayList = ((NotificationSettingResult) businessResult.getData()).userSettingList;
        if (arrayList != null) {
            for (NotificationSettingResult.SettingItem settingItem : arrayList) {
                if (context == null || ((Activity) context).isFinishing()) {
                    return;
                }
                if (settingItem.messageTypeId == 30) {
                    char c10 = settingItem.status;
                    HashMap map = notificationExtendView.f8691d;
                    if (c10 == 'Y' || c10 == 'M') {
                        notificationExtendView.f8688a.setChecked(true);
                        ib0.a.c().z((String) map.get(2131366614), true);
                        if (!TextUtils.isEmpty(notificationExtendView.f8698k)) {
                            notificationExtendView.f8689b.setText(notificationExtendView.f8698k);
                        }
                        ib0.a.c().A("edm_email_status", "Y");
                    } else {
                        notificationExtendView.f8688a.setChecked(false);
                        if (notificationExtendView.f8694g && notificationExtendView.f8695h.equals("C")) {
                            if (!TextUtils.isEmpty(notificationExtendView.f8699l)) {
                                notificationExtendView.f8689b.setText(notificationExtendView.f8699l);
                            }
                        } else if (!TextUtils.isEmpty(notificationExtendView.f8698k)) {
                            notificationExtendView.f8689b.setText(notificationExtendView.f8698k);
                        }
                        ib0.a.c().z((String) map.get(2131366614), false);
                    }
                }
            }
        }
    }

    public final void a(long j10, char c10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1610259991")) {
            iSurgeon.surgeon$dispatch("1610259991", new Object[]{this, Long.valueOf(j10), Character.valueOf(c10)});
            return;
        }
        try {
            if (j61.a.b().k()) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-955335484")) {
                    iSurgeon2.surgeon$dispatch("-955335484", new Object[]{this, Long.valueOf(j10), Character.valueOf(c10)});
                } else {
                    d61.e.b().a(new k(this, j10, c10), new l(this, c10), true);
                }
            }
        } catch (Exception e10) {
            eu0.i.a("NotificationExtendView_asyncUpdateMsgReceiveSetting", e10);
            com.aliexpress.service.utils.l.a("NotificationFragment", "on asyncUpdateMsgReceiveSettingExt: ", new Object[]{e10});
        }
    }

    public final void b(BusinessResult businessResult) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "413003235")) {
            iSurgeon.surgeon$dispatch("413003235", new Object[]{this, businessResult});
            return;
        }
        if (businessResult.mResultCode != 0) {
            this.f8688a.setVisibility(0);
            return;
        }
        ArrayList<NotificationSettingResultV1.DataList> arrayList = ((NotificationSettingResultV1) businessResult.getData()).data;
        this.f8696i = false;
        if (arrayList.size() == 0) {
            this.f8688a.setVisibility(0);
            return;
        }
        this.f8688a.setVisibility(4);
        this.f8696i = true;
        Bundle bundle = new Bundle();
        mDataList = bundle;
        bundle.putSerializable("datalist", arrayList);
    }

    public final void c(BusinessResult businessResult) {
        EdmDialogInfo edmDialogInfo;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "98269755")) {
            iSurgeon.surgeon$dispatch("98269755", new Object[]{this, businessResult});
            return;
        }
        if (businessResult.mResultCode != 0 || (edmDialogInfo = (EdmDialogInfo) businessResult.getData()) == null) {
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-2118965334")) {
            iSurgeon2.surgeon$dispatch("-2118965334", new Object[]{this, edmDialogInfo});
            return;
        }
        EdmDialogInfo.CopyWrites copyWrites = edmDialogInfo.copywrites;
        if (copyWrites != null) {
            if (copyWrites.switchTxt != null) {
                ib0.a.c().A("switchTxt", copyWrites.switchTxt);
            }
            if (copyWrites.closeTips != null) {
                ib0.a.c().A("closeTips", copyWrites.closeTips);
            }
            if (copyWrites.geCloseTips != null) {
                ib0.a.c().A("geCloseTips", copyWrites.geCloseTips);
            }
            if (edmDialogInfo.regEnabled != null) {
                ib0.a.c().u("regEnabled", edmDialogInfo.regEnabled.booleanValue());
            } else {
                ib0.a.c().u("regEnabled", false);
            }
            if (edmDialogInfo.regCheckedDefault != null) {
                ib0.a.c().u("regCheckedDefault", edmDialogInfo.regCheckedDefault.booleanValue());
            } else {
                ib0.a.c().u("regCheckedDefault", false);
            }
            if (edmDialogInfo.needAddEmail != null) {
                ib0.a.c().u("edm_ge_need_add_email", edmDialogInfo.needAddEmail.booleanValue());
            } else {
                ib0.a.c().u("edm_ge_need_add_email", false);
            }
            if (edmDialogInfo.needEmailConfirm != null) {
                ib0.a.c().u("edm_ge_need_email_confirm", edmDialogInfo.needEmailConfirm.booleanValue());
            } else {
                ib0.a.c().u("edm_ge_need_email_confirm", false);
            }
            if (edmDialogInfo.status != null) {
                ib0.a.c().A("edm_email_status", edmDialogInfo.status);
            }
            e();
        }
    }

    public final void d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "181641458")) {
            iSurgeon.surgeon$dispatch("181641458", new Object[]{this});
            return;
        }
        LayoutInflater.from(getContext()).inflate(2131560924, (ViewGroup) this, true);
        this.f8688a = (SwitchCompat) findViewById(2131366614);
        this.f8689b = (CustomTextView) findViewById(2131364968);
        this.f8690c = (CustomTextView) findViewById(2131367331);
        HashMap map = this.f8691d;
        map.put(2131366614, "SP_notofication_switch_edm");
        this.f8692e.put(2131366614, 30L);
        if (this.f8702o) {
            this.f8688a.setVisibility(0);
        }
        this.f8688a.setChecked(ib0.a.c().k((String) map.get(2131366614), false));
        e();
        loadNeedShowHomePageEdmDialog();
        this.f8690c.setOnClickListener(this);
        this.f8688a.setOnCheckedChangeListener(this);
        String str = this.f8697j;
        if (str != null) {
            this.f8690c.setText(str);
        }
        if (ib0.a.c().k((String) map.get(2131366614), false)) {
            if (!TextUtils.isEmpty(this.f8698k)) {
                this.f8689b.setText(this.f8698k);
            }
        } else if (ib0.a.c().n("edm_email_status", "N").equals("C")) {
            if (!TextUtils.isEmpty(this.f8699l)) {
                this.f8689b.setText(this.f8699l);
            }
        } else if (!TextUtils.isEmpty(this.f8698k)) {
            this.f8689b.setText(this.f8698k);
        }
        try {
            if (j61.a.b().k()) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                boolean zSupport = InstrumentAPI.support(iSurgeon2, "-50987724");
                Context context = this.f8700m;
                if (zSupport) {
                    iSurgeon2.surgeon$dispatch("-50987724", new Object[]{this});
                } else if (context != null && !((Activity) context).isFinishing()) {
                    sg.a aVar = new sg.a();
                    aVar.setAppName();
                    j.a().b(this.mTaskManager, aVar, this);
                }
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "1041211407")) {
                    iSurgeon3.surgeon$dispatch("1041211407", new Object[]{this});
                    return;
                }
                if (context != null && !((Activity) context).isFinishing()) {
                    sg.b bVar = new sg.b();
                    bVar.setAppName();
                    j.a().c(this.mTaskManager, bVar, this);
                }
            }
        } catch (Exception e10) {
            eu0.i.a("NotificationExtendView", e10);
            com.aliexpress.service.utils.l.d("NotificationFragment", e10, new Object[0]);
        }
    }

    public final void e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "460010403")) {
            iSurgeon.surgeon$dispatch("460010403", new Object[]{this});
            return;
        }
        this.f8693f = ib0.a.c().a("edm_ge_need_add_email", false);
        this.f8694g = ib0.a.c().a("edm_ge_need_email_confirm", false);
        this.f8695h = ib0.a.c().n("edm_email_status", "N");
        this.f8697j = ib0.a.c().n("switchTxt", getResources().getString(2131886245));
        this.f8698k = ib0.a.c().n("closeTips", getResources().getString(2131886244));
        this.f8699l = ib0.a.c().n("geCloseTips", getResources().getString(2131887804));
    }

    public final void f(String str, Boolean bool) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1541606972")) {
            ((Boolean) iSurgeon.surgeon$dispatch("-1541606972", new Object[]{this, str, bool})).getClass();
        } else {
            ib0.a.c().z(str, bool.booleanValue());
        }
    }

    public final void g(CompoundButton compoundButton) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1005387469")) {
            iSurgeon.surgeon$dispatch("1005387469", new Object[]{this, compoundButton});
            return;
        }
        aj1.j.c("NotificationSettings", "Email_Notification_Click", (Map) null);
        boolean zIsChecked = compoundButton.isChecked();
        HashMap map = this.f8692e;
        if (!zIsChecked || !this.f8694g) {
            if (compoundButton.isChecked() || !this.f8694g) {
                return;
            }
            a(((Long) map.get(Integer.valueOf(compoundButton.getId()))).longValue(), 'N');
            String str = this.f8698k;
            if (str != null) {
                this.f8689b.setText(str);
                return;
            }
            return;
        }
        compoundButton.setChecked(false);
        AppCompatActivity appCompatActivity = (AppCompatActivity) this.f8700m;
        if (this.f8693f) {
            ag.a.b().e(appCompatActivity, appCompatActivity.getSupportFragmentManager(), 5, new m(this));
        } else {
            ag.a.b().e(appCompatActivity, appCompatActivity.getSupportFragmentManager(), 4, null);
            if (!TextUtils.isEmpty(this.f8699l)) {
                this.f8689b.setText(this.f8699l);
                ib0.a.c().A("edm_email_status", "C");
            }
        }
        a(((Long) map.get(Integer.valueOf(compoundButton.getId()))).longValue(), 'Y');
    }

    public String getPage() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1582965186") ? (String) iSurgeon.surgeon$dispatch("1582965186", new Object[]{this}) : this.f8701n;
    }

    public void loadNeedShowHomePageEdmDialog() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1804254348")) {
            iSurgeon.surgeon$dispatch("-1804254348", new Object[]{this});
            return;
        }
        try {
            bg.a.d().e(this.mTaskManager, this, String.valueOf(j61.a.b().c().memberSeq));
        } catch (SkyNeedLoginException e10) {
            eu0.i.a("NotificationExtendView_loadNeedShowHomePageEdmDialog", e10);
            e10.printStackTrace();
        }
    }

    public void onBusinessResult(BusinessResult businessResult) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2000214640")) {
            iSurgeon.surgeon$dispatch("2000214640", new Object[]{this, businessResult});
            return;
        }
        Context context = this.f8700m;
        if (context == null || ((Activity) context).isFinishing()) {
            return;
        }
        onBusinessResultImpl(businessResult);
    }

    public void onBusinessResultImpl(BusinessResult businessResult) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "258456496")) {
            iSurgeon.surgeon$dispatch("258456496", new Object[]{this, businessResult});
            return;
        }
        try {
            int i10 = businessResult.id;
            if (i10 == 3206) {
                ((Activity) this.f8700m).runOnUiThread(new a(businessResult));
            } else if (i10 == 3207) {
                b(businessResult);
            } else {
                if (i10 != 9005) {
                    return;
                }
                c(businessResult);
            }
        } catch (Exception e10) {
            eu0.i.a("NotificationExtendView_onBusinessResultImpl", e10);
            com.aliexpress.service.utils.l.d("NotificationFragment", e10, new Object[0]);
        }
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1605657610")) {
            iSurgeon.surgeon$dispatch("-1605657610", new Object[]{this, compoundButton, Boolean.valueOf(z10)});
            return;
        }
        if (compoundButton.isPressed()) {
            try {
                if (this.f8694g) {
                    g(compoundButton);
                    return;
                }
                HashMap map = this.f8692e;
                HashMap map2 = this.f8691d;
                if (z10) {
                    f((String) map2.get(Integer.valueOf(compoundButton.getId())), Boolean.TRUE);
                    a(((Long) map.get(Integer.valueOf(compoundButton.getId()))).longValue(), 'Y');
                } else {
                    f((String) map2.get(Integer.valueOf(compoundButton.getId())), Boolean.FALSE);
                    a(((Long) map.get(Integer.valueOf(compoundButton.getId()))).longValue(), 'N');
                }
                String str = this.f8698k;
                if (str != null) {
                    this.f8689b.setText(str);
                }
            } catch (Exception e10) {
                eu0.i.a("NotificationExtendView_onCheckedChanged", e10);
                com.aliexpress.service.utils.l.d("NotificationFragment", e10, new Object[0]);
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "591868504")) {
            iSurgeon.surgeon$dispatch("591868504", new Object[]{this, view});
        } else if (this.f8696i) {
            Context context = this.f8700m;
            Intent intent = new Intent(context, (Class<?>) ManageEDMsubscriptionsActivity.class);
            intent.putExtras(mDataList);
            context.startActivity(intent);
        }
    }

    public void setPage(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1534523740")) {
            iSurgeon.surgeon$dispatch("1534523740", new Object[]{this, str});
        } else {
            this.f8701n = str;
        }
    }

    public NotificationExtendView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public NotificationExtendView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f8691d = new HashMap();
        this.f8692e = new HashMap();
        this.f8694g = false;
        this.f8696i = false;
        this.mTaskManager = new com.aliexpress.service.task.task.async.a();
        this.f8702o = false;
        this.f8700m = context;
        d();
    }

    public NotificationExtendView(@NonNull Context context, boolean z10) {
        super(context, null, 0);
        this.f8691d = new HashMap();
        this.f8692e = new HashMap();
        this.f8694g = false;
        this.f8696i = false;
        this.mTaskManager = new com.aliexpress.service.task.task.async.a();
        this.f8700m = context;
        this.f8702o = z10;
        d();
    }
}
