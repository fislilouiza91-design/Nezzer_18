package com.alibaba.aliexpresshd.push;

import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.ahe.android.hybridengine.widget.AHEScrollableLayout;
import com.alibaba.aliexpresshd.push.pojo.SubscribePush;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.framework.base.AEBasicActivity;
import com.aliexpress.framework.base.AEBasicFragment;
import com.aliexpress.module.push.service.INotificationService;
import com.aliexpress.module.push.service.pojo.NotificationDialogConfig;
import com.aliexpress.module.push.service.pojo.SubscribeConfig;
import com.aliexpress.module.push.service.subscribe.CallbackHolder;
import com.aliexpress.module.push.service.subscribe.NotificationStatusCallback;
import com.aliexpress.module.push.service.subscribe.SubscribeCallback;
import com.aliexpress.module.push.service.subscribe.SubscribeCallbackHolder;
import com.aliexpress.service.task.task.BusinessResult;
import java.io.Serializable;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u0000 C2\u00020\u00012\u00020\u0002:\u0001\u001eB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u0004J\u0019\u0010\r\u001a\u00020\u00072\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014¢\u0006\u0004\b\r\u0010\u000eJ)\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000f2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0014¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0016\u0010\u0004J\u000f\u0010\u0017\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0017\u0010\u0004J\u000f\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dR\u001a\u0010\"\u001a\u00020\u000f8\u0006X\u0086D¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u001a\u0010%\u001a\u00020\u000f8\u0006X\u0086D¢\u0006\f\n\u0004\b#\u0010\u001f\u001a\u0004\b$\u0010!R\"\u0010'\u001a\u00020&8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R$\u00104\u001a\u0004\u0018\u00010-8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R$\u0010<\u001a\u0004\u0018\u0001058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b6\u00107\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R$\u0010B\u001a\u0004\u0018\u00010\u001b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b=\u0010>\u001a\u0004\b?\u0010\u001d\"\u0004\b@\u0010A¨\u0006D"}, d2 = {"Lcom/alibaba/aliexpresshd/push/NotificationSubscribeActivity;", "Lcom/aliexpress/framework/base/AEBasicActivity;", "Lcom/alibaba/aliexpresshd/push/z;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "Lkotlin/l;", "onCreate", "(Landroid/os/Bundle;)V", "onBackPressed", "Lcom/aliexpress/service/task/task/BusinessResult;", "result", "onBusinessResultImpl", "(Lcom/aliexpress/service/task/task/BusinessResult;)V", CodeInputView.EMPTY_TEXT, "requestCode", "resultCode", "Landroid/content/Intent;", AHEScrollableLayout.MSG_PROPERTY_data, "onActivityResult", "(IILandroid/content/Intent;)V", "onCloseClicked", "onGotoSettingClicked", CodeInputView.EMPTY_TEXT, "needTrack", "()Z", CodeInputView.EMPTY_TEXT, "getPage", "()Ljava/lang/String;", "a", "I", "getREQ_CODE", "()I", "REQ_CODE", "b", "getNET_REQ_ID", "NET_REQ_ID", "Landroid/view/View;", "loadingView", "Landroid/view/View;", "getLoadingView", "()Landroid/view/View;", "setLoadingView", "(Landroid/view/View;)V", "Lcom/aliexpress/module/push/service/pojo/NotificationDialogConfig;", "c", "Lcom/aliexpress/module/push/service/pojo/NotificationDialogConfig;", "getMNotificationDialogConfig", "()Lcom/aliexpress/module/push/service/pojo/NotificationDialogConfig;", "setMNotificationDialogConfig", "(Lcom/aliexpress/module/push/service/pojo/NotificationDialogConfig;)V", "mNotificationDialogConfig", "Lcom/aliexpress/module/push/service/pojo/SubscribeConfig;", "d", "Lcom/aliexpress/module/push/service/pojo/SubscribeConfig;", "getMSubscribeConfig", "()Lcom/aliexpress/module/push/service/pojo/SubscribeConfig;", "setMSubscribeConfig", "(Lcom/aliexpress/module/push/service/pojo/SubscribeConfig;)V", "mSubscribeConfig", "e", "Ljava/lang/String;", "getMBizCode", "setMBizCode", "(Ljava/lang/String;)V", "mBizCode", "Companion", "module-push_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class NotificationSubscribeActivity extends AEBasicActivity implements z {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public final int REQ_CODE = 100;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    public final int NET_REQ_ID = 10;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @Nullable
    public NotificationDialogConfig mNotificationDialogConfig;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @Nullable
    public SubscribeConfig mSubscribeConfig;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @Nullable
    public String mBizCode;
    public View loadingView;

    /* JADX INFO: renamed from: com.alibaba.aliexpresshd.push.NotificationSubscribeActivity$a, reason: from kotlin metadata */
    public static final class Companion {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final String a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1115211738") ? (String) iSurgeon.surgeon$dispatch("-1115211738", new Object[]{this}) : NotificationSubscribeActivity.access$getBIZ_CODE$cp();
        }

        @NotNull
        public final String b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1751497618") ? (String) iSurgeon.surgeon$dispatch("-1751497618", new Object[]{this}) : NotificationSubscribeActivity.access$getNOTIFICATION_CALLBACK_ID$cp();
        }

        @NotNull
        public final String c() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1683562934") ? (String) iSurgeon.surgeon$dispatch("-1683562934", new Object[]{this}) : NotificationSubscribeActivity.access$getNOTIFICATION_DIALOG_CONFIG_OBJ$cp();
        }

        @NotNull
        public final String d() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1534669225") ? (String) iSurgeon.surgeon$dispatch("1534669225", new Object[]{this}) : NotificationSubscribeActivity.access$getSUBSCRIBE_CALLBACK_ID$cp();
        }

        @NotNull
        public final String e() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1742233348") ? (String) iSurgeon.surgeon$dispatch("-1742233348", new Object[]{this}) : NotificationSubscribeActivity.access$getSUBSCRIBE_CONFIG_OBJ$cp();
        }
    }

    public static final /* synthetic */ String access$getBIZ_CODE$cp() {
        return "biz_code";
    }

    public static final /* synthetic */ String access$getNOTIFICATION_CALLBACK_ID$cp() {
        return "notification_callback_id";
    }

    public static final /* synthetic */ String access$getNOTIFICATION_DIALOG_CONFIG_OBJ$cp() {
        return "notification_dialog_config_obj";
    }

    public static final /* synthetic */ String access$getSUBSCRIBE_CALLBACK_ID$cp() {
        return "subscribe_callback_id";
    }

    public static final /* synthetic */ String access$getSUBSCRIBE_CONFIG_OBJ$cp() {
        return "subscribe_config_obj";
    }

    public void _$_clearFindViewByIdCache() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1352273214")) {
            iSurgeon.surgeon$dispatch("-1352273214", new Object[]{this});
        }
    }

    @NotNull
    public final View getLoadingView() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "345879520")) {
            return (View) iSurgeon.surgeon$dispatch("345879520", new Object[]{this});
        }
        View view = this.loadingView;
        if (view != null) {
            return view;
        }
        kotlin.jvm.internal.i.o("loadingView");
        throw null;
    }

    @Nullable
    public final String getMBizCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1299188360") ? (String) iSurgeon.surgeon$dispatch("1299188360", new Object[]{this}) : this.mBizCode;
    }

    @Nullable
    public final NotificationDialogConfig getMNotificationDialogConfig() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "283136259") ? (NotificationDialogConfig) iSurgeon.surgeon$dispatch("283136259", new Object[]{this}) : this.mNotificationDialogConfig;
    }

    @Nullable
    public final SubscribeConfig getMSubscribeConfig() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "230992225") ? (SubscribeConfig) iSurgeon.surgeon$dispatch("230992225", new Object[]{this}) : this.mSubscribeConfig;
    }

    public final int getNET_REQ_ID() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-35748160") ? ((Integer) iSurgeon.surgeon$dispatch("-35748160", new Object[]{this})).intValue() : this.NET_REQ_ID;
    }

    @NotNull
    public String getPage() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1003367332") ? (String) iSurgeon.surgeon$dispatch("1003367332", new Object[]{this}) : "NotificationSubscribe";
    }

    public final int getREQ_CODE() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-333063504") ? ((Integer) iSurgeon.surgeon$dispatch("-333063504", new Object[]{this})).intValue() : this.REQ_CODE;
    }

    public /* bridge */ /* synthetic */ String getSPM_B() {
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [com.alibaba.aliexpress.gundam.ocean.netscene.GdmOceanNetScene, com.alibaba.aliexpresshd.push.pojo.SubscribePush] */
    public final void n() {
        CallbackHolder andRemove;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1741138238")) {
            iSurgeon.surgeon$dispatch("-1741138238", new Object[]{this});
            return;
        }
        String stringExtra = getIntent().getStringExtra("notification_callback_id");
        if (stringExtra != null && (andRemove = SubscribeCallbackHolder.INSTANCE.getAndRemove(stringExtra)) != null) {
            NotificationStatusCallback notificationStatusCallback = andRemove instanceof NotificationStatusCallback ? (NotificationStatusCallback) andRemove : null;
            if (notificationStatusCallback != null) {
                com.aliexpress.service.utils.l.e(((AEBasicActivity) this).LOG_TAG, "handleUserDenied, onStatusGet:true", new Object[0]);
                notificationStatusCallback.onStatusGet(true);
            }
        }
        SubscribeConfig subscribeConfig = this.mSubscribeConfig;
        if (subscribeConfig == null) {
            finish();
            return;
        }
        Fragment fragmentB = getSupportFragmentManager().B(NotificationSubscribeDialogFragment.f8740c.d());
        if (fragmentB != null) {
            FragmentManager supportFragmentManager = getSupportFragmentManager();
            supportFragmentManager.getClass();
            androidx.fragment.app.b bVar = new androidx.fragment.app.b(supportFragmentManager);
            bVar.i(fragmentB);
            bVar.o(true);
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1965136958")) {
            iSurgeon2.surgeon$dispatch("-1965136958", new Object[]{this});
        } else {
            getLoadingView().setVisibility(0);
        }
        ?? subscribePush = new SubscribePush();
        String subCode = subscribeConfig.getSubCode();
        String str = CodeInputView.EMPTY_TEXT;
        if (subCode == null) {
            subCode = CodeInputView.EMPTY_TEXT;
        }
        subscribePush.setCode(subCode);
        String subGroupCode = subscribeConfig.getSubGroupCode();
        if (subGroupCode != null) {
            str = subGroupCode;
        }
        subscribePush.setGroupCode(str);
        subscribePush.setContext(subscribeConfig.getContext());
        fb0.a.a().executeRequest(getNET_REQ_ID(), getTaskManager(), subscribePush, this);
        com.aliexpress.service.utils.l.e(((AEBasicActivity) this).LOG_TAG, "execute SubscribePush req", new Object[0]);
    }

    public /* bridge */ /* synthetic */ boolean needContainerAutoSpmTrack() {
        return true;
    }

    public boolean needTrack() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1728948176")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1728948176", new Object[]{this})).booleanValue();
        }
        return true;
    }

    public final void o() {
        CallbackHolder andRemove;
        CallbackHolder andRemove2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1794795397")) {
            iSurgeon.surgeon$dispatch("-1794795397", new Object[]{this});
            return;
        }
        com.aliexpress.service.utils.l.e(((AEBasicActivity) this).LOG_TAG, "handleUserDenied", new Object[0]);
        String stringExtra = getIntent().getStringExtra("notification_callback_id");
        if (stringExtra != null && (andRemove2 = SubscribeCallbackHolder.INSTANCE.getAndRemove(stringExtra)) != null) {
            NotificationStatusCallback notificationStatusCallback = andRemove2 instanceof NotificationStatusCallback ? (NotificationStatusCallback) andRemove2 : null;
            if (notificationStatusCallback != null) {
                com.aliexpress.service.utils.l.e(((AEBasicActivity) this).LOG_TAG, "handleUserDenied, onStatusGet:false", new Object[0]);
                notificationStatusCallback.onStatusGet(false);
            }
        }
        String stringExtra2 = getIntent().getStringExtra("subscribe_callback_id");
        if (stringExtra2 != null && (andRemove = SubscribeCallbackHolder.INSTANCE.getAndRemove(stringExtra2)) != null) {
            SubscribeCallback subscribeCallback = andRemove instanceof SubscribeCallback ? (SubscribeCallback) andRemove : null;
            if (subscribeCallback != null) {
                com.aliexpress.service.utils.l.e(((AEBasicActivity) this).LOG_TAG, "handleUserDenied, onFailed: NOTIFICATION_DISABLE", new Object[0]);
                subscribeCallback.onFailed("NOTIFICATION_DISABLE", (String) null);
            }
        }
        finish();
    }

    public void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1893887557")) {
            iSurgeon.surgeon$dispatch("-1893887557", new Object[]{this, Integer.valueOf(requestCode), Integer.valueOf(resultCode), data});
            return;
        }
        super.onActivityResult(requestCode, resultCode, data);
        if (this.REQ_CODE == requestCode) {
            if (!((INotificationService) com.alibaba.droid.ripper.c.getServiceInstance(INotificationService.class)).isSystemPushEnabled(this)) {
                com.aliexpress.service.utils.l.e(((AEBasicActivity) this).LOG_TAG, "onActivityResult isSystemPushEnabled: false", new Object[0]);
                o();
            } else {
                com.aliexpress.service.utils.l.e(((AEBasicActivity) this).LOG_TAG, "onActivityResult isSystemPushEnabled: true", new Object[0]);
                aj1.j.c(getPage(), "Notification_Pop_Guide_Success", NotificationSubscribeDialogFragment.f8740c.a(this.mBizCode));
                n();
            }
        }
    }

    public void onBackPressed() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1872593221")) {
            iSurgeon.surgeon$dispatch("1872593221", new Object[]{this});
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0063  */
    public void onBusinessResultImpl(@Nullable BusinessResult result) {
        CallbackHolder andRemove;
        SubscribeCallback subscribeCallback;
        String string;
        String string2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1845057806")) {
            iSurgeon.surgeon$dispatch("1845057806", new Object[]{this, result});
            return;
        }
        super.onBusinessResultImpl(result);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-131918905")) {
            iSurgeon2.surgeon$dispatch("-131918905", new Object[]{this});
        } else {
            getLoadingView().setVisibility(8);
        }
        if (result != null && result.id == getNET_REQ_ID()) {
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "-1394881671")) {
                iSurgeon3.surgeon$dispatch("-1394881671", new Object[]{this, result});
                return;
            }
            String stringExtra = getIntent().getStringExtra("subscribe_callback_id");
            if (stringExtra == null || (andRemove = SubscribeCallbackHolder.INSTANCE.getAndRemove(stringExtra)) == null) {
                subscribeCallback = null;
            } else {
                subscribeCallback = andRemove instanceof SubscribeCallback ? (SubscribeCallback) andRemove : null;
                if (subscribeCallback == null) {
                    subscribeCallback = null;
                }
            }
            if (subscribeCallback != null) {
                int i10 = result.mResultCode;
                String str = CodeInputView.EMPTY_TEXT;
                if (i10 == 0) {
                    Object data = result.getData();
                    String str2 = data instanceof String ? (String) data : null;
                    if (str2 != null) {
                        str = str2;
                    }
                    com.aliexpress.service.utils.l.e(((AEBasicActivity) this).LOG_TAG, kotlin.jvm.internal.i.l(str, "handleSubscribeResult, suc result:"), new Object[0]);
                    subscribeCallback.onSuc(str);
                } else {
                    String str3 = ((AEBasicActivity) this).LOG_TAG;
                    Exception exception = result.getException();
                    if (exception == null || (string = exception.toString()) == null) {
                        string = CodeInputView.EMPTY_TEXT;
                    }
                    com.aliexpress.service.utils.l.e(str3, kotlin.jvm.internal.i.l(string, "handleSubscribeResult, failed: "), new Object[0]);
                    Exception exception2 = result.getException();
                    if (exception2 != null && (string2 = exception2.toString()) != null) {
                        str = string2;
                    }
                    subscribeCallback.onFailed("NETWORK_ERROR", str);
                }
            }
            finish();
        }
    }

    @Override // com.alibaba.aliexpresshd.push.z
    public void onCloseClicked() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "377755259")) {
            iSurgeon.surgeon$dispatch("377755259", new Object[]{this});
        } else {
            com.aliexpress.service.utils.l.e(((AEBasicActivity) this).LOG_TAG, "onCloseClicked", new Object[0]);
            o();
        }
    }

    public void onCreate(@Nullable Bundle savedInstanceState) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1059674342")) {
            iSurgeon.surgeon$dispatch("1059674342", new Object[]{this, savedInstanceState});
            return;
        }
        super.onCreate(savedInstanceState);
        setContentView(2131558449);
        View viewFindViewById = findViewById(2131364734);
        kotlin.jvm.internal.i.e(viewFindViewById, "findViewById(R.id.ll_loading)");
        setLoadingView(viewFindViewById);
        Serializable serializableExtra = getIntent().getSerializableExtra("notification_dialog_config_obj");
        this.mNotificationDialogConfig = serializableExtra instanceof NotificationDialogConfig ? (NotificationDialogConfig) serializableExtra : null;
        Serializable serializableExtra2 = getIntent().getSerializableExtra("subscribe_config_obj");
        this.mSubscribeConfig = serializableExtra2 instanceof SubscribeConfig ? (SubscribeConfig) serializableExtra2 : null;
        this.mBizCode = getIntent().getStringExtra("biz_code");
        boolean zIsSystemPushEnabled = ((INotificationService) com.alibaba.droid.ripper.c.getServiceInstance(INotificationService.class)).isSystemPushEnabled(this);
        boolean zA = ah.a.f113a.a();
        com.aliexpress.service.utils.l.e(((AEBasicActivity) this).LOG_TAG, "isSystemPushEnabled:" + zIsSystemPushEnabled + ",isNeedCheckNotificationStatus:" + zA, new Object[0]);
        if (zIsSystemPushEnabled || !zA) {
            n();
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-327601696")) {
            iSurgeon2.surgeon$dispatch("-327601696", new Object[]{this});
            return;
        }
        com.aliexpress.service.utils.l.e(((AEBasicActivity) this).LOG_TAG, "showPushOpenDialog", new Object[0]);
        AEBasicFragment notificationSubscribeDialogFragment = new NotificationSubscribeDialogFragment();
        Bundle bundle = new Bundle();
        NotificationDialogConfig notificationDialogConfig = this.mNotificationDialogConfig;
        NotificationSubscribeDialogFragment.a aVar = NotificationSubscribeDialogFragment.f8740c;
        if (notificationDialogConfig != null) {
            bundle.putSerializable(aVar.c(), notificationDialogConfig);
        }
        if (!TextUtils.isEmpty(this.mBizCode)) {
            bundle.putSerializable(aVar.b(), this.mBizCode);
        }
        notificationSubscribeDialogFragment.setArguments(bundle);
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        supportFragmentManager.getClass();
        androidx.fragment.app.b bVar = new androidx.fragment.app.b(supportFragmentManager);
        bVar.j(2131362937, notificationSubscribeDialogFragment, aVar.d());
        bVar.o(true);
        aj1.j.i(getPage(), "Notification_Pop_Exposure", aVar.a(this.mBizCode));
    }

    @Override // com.alibaba.aliexpresshd.push.z
    public void onGotoSettingClicked() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "542580208")) {
            iSurgeon.surgeon$dispatch("542580208", new Object[]{this});
            return;
        }
        com.aliexpress.service.utils.l.e(((AEBasicActivity) this).LOG_TAG, "onGotoSettingClicked", new Object[0]);
        try {
            Intent intent = new Intent();
            if (Build.VERSION.SDK_INT >= 26) {
                intent.setAction("android.settings.APP_NOTIFICATION_SETTINGS");
                intent.putExtra("android.provider.extra.APP_PACKAGE", getPackageName());
            } else {
                intent.setAction("android.settings.APP_NOTIFICATION_SETTINGS");
                intent.putExtra("app_package", getPackageName());
                intent.putExtra("app_uid", getApplicationInfo().uid);
            }
            startActivityForResult(intent, this.REQ_CODE);
            com.aliexpress.service.utils.l.a("notificationSetting", "startNotificationSettingIntent", new Object[0]);
        } catch (Exception e10) {
            com.aliexpress.service.utils.l.c(((AEBasicActivity) this).LOG_TAG, kotlin.jvm.internal.i.l(e10, "onGotoSettingClicked exception:"), new Object[0]);
            aj1.j.f(getPage(), "Notification_Pop_Guide_GoToSettingExcep", NotificationSubscribeDialogFragment.f8740c.a(this.mBizCode));
            o();
        }
    }

    public final void setLoadingView(@NotNull View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1954133352")) {
            iSurgeon.surgeon$dispatch("1954133352", new Object[]{this, view});
        } else {
            kotlin.jvm.internal.i.f(view, "<set-?>");
            this.loadingView = view;
        }
    }

    public final void setMBizCode(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1737805654")) {
            iSurgeon.surgeon$dispatch("1737805654", new Object[]{this, str});
        } else {
            this.mBizCode = str;
        }
    }

    public final void setMNotificationDialogConfig(@Nullable NotificationDialogConfig notificationDialogConfig) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1066236883")) {
            iSurgeon.surgeon$dispatch("1066236883", new Object[]{this, notificationDialogConfig});
        } else {
            this.mNotificationDialogConfig = notificationDialogConfig;
        }
    }

    public final void setMSubscribeConfig(@Nullable SubscribeConfig subscribeConfig) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "739265893")) {
            iSurgeon.surgeon$dispatch("739265893", new Object[]{this, subscribeConfig});
        } else {
            this.mSubscribeConfig = subscribeConfig;
        }
    }

    public /* bridge */ /* synthetic */ boolean skipViewPagerTrack() {
        return false;
    }
}
