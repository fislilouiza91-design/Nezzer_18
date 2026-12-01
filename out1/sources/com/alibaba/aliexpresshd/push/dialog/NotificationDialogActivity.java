package com.alibaba.aliexpresshd.push.dialog;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import com.aidc.immortal.a;
import com.alibaba.aliexpresshd.push.dialog.NotificationDialogActivity;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.AEApp;
import com.aliexpress.framework.base.AEBasicActivity;
import com.aliexpress.service.eventcenter.EventBean;
import com.aliexpress.service.eventcenter.EventCenter;
import com.aliexpress.service.eventcenter.EventType;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import wg.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u000b2\u00020\u0001:\u0001\fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\n\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\u0003¨\u0006\r"}, d2 = {"Lcom/alibaba/aliexpresshd/push/dialog/NotificationDialogActivity;", "Lcom/aliexpress/framework/base/AEBasicActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "Lkotlin/l;", "onCreate", "(Landroid/os/Bundle;)V", "onAttachedToWindow", "finish", "Companion", "a", "module-push_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class NotificationDialogActivity extends AEBasicActivity {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();
    public static final int FINISH_ACTIVITY_ID = 10;

    @NotNull
    public static final String FINISH_ACTIVITY_NAME = "finishNotificationDialogActivity";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static boolean f8757c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public wg.b f8758a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final b f8759b = new b();

    /* JADX INFO: renamed from: com.alibaba.aliexpresshd.push.dialog.NotificationDialogActivity$a, reason: from kotlin metadata */
    public static final class Companion {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public static void a() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1198106339")) {
                iSurgeon.surgeon$dispatch("-1198106339", new Object[0]);
                return;
            }
            AEApp aEApp = a.f6247a;
            Intent intent = new Intent((Context) aEApp, (Class<?>) NotificationDialogActivity.class);
            intent.addFlags(268435456);
            aEApp.startActivity(intent);
        }

        @JvmStatic
        public final void b() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "125357695")) {
                iSurgeon.surgeon$dispatch("125357695", new Object[]{this});
                return;
            }
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-1242656084") ? ((Boolean) iSurgeon2.surgeon$dispatch("-1242656084", new Object[]{this})).booleanValue() : NotificationDialogActivity.f8757c) {
                return;
            }
            new Handler(Looper.getMainLooper()).post(new e());
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "-397621680")) {
                iSurgeon3.surgeon$dispatch("-397621680", new Object[]{this, Boolean.TRUE});
            } else {
                NotificationDialogActivity.f8757c = true;
            }
        }
    }

    public static final class b implements com.aliexpress.service.eventcenter.a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public b() {
        }

        public void onEventHandler(@Nullable EventBean eventBean) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1101590399")) {
                iSurgeon.surgeon$dispatch("1101590399", new Object[]{this, eventBean});
                return;
            }
            if (eventBean != null && 10 == eventBean.getEventId() && NotificationDialogActivity.FINISH_ACTIVITY_NAME.equals(eventBean.getEventName())) {
                NotificationDialogActivity notificationDialogActivity = NotificationDialogActivity.this;
                String str = ((AEBasicActivity) notificationDialogActivity).TAG;
                i.e(str, "TAG");
                sf.a.a(str, "onEventHandler event finishDialogActivity");
                notificationDialogActivity.q();
            }
        }
    }

    public static void n(NotificationDialogActivity notificationDialogActivity, DialogInterface dialogInterface) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "506138191")) {
            iSurgeon.surgeon$dispatch("506138191", new Object[]{notificationDialogActivity, dialogInterface});
        } else {
            notificationDialogActivity.q();
        }
    }

    public static void o(final NotificationDialogActivity notificationDialogActivity) {
        wg.b bVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1112494119")) {
            iSurgeon.surgeon$dispatch("1112494119", new Object[]{notificationDialogActivity});
            return;
        }
        if (notificationDialogActivity.f8758a == null) {
            notificationDialogActivity.f8758a = new wg.b(notificationDialogActivity);
        }
        wg.b bVar2 = notificationDialogActivity.f8758a;
        if (bVar2 != null) {
            bVar2.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: wg.c
                @Override // android.content.DialogInterface.OnCancelListener
                public final void onCancel(DialogInterface dialogInterface) {
                    NotificationDialogActivity.n(this.f16811a, dialogInterface);
                }
            });
        }
        wg.b bVar3 = notificationDialogActivity.f8758a;
        if (bVar3 != null) {
            bVar3.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: wg.d
                @Override // android.content.DialogInterface.OnDismissListener
                public final void onDismiss(DialogInterface dialogInterface) {
                    NotificationDialogActivity.p(this.f16812a, dialogInterface);
                }
            });
        }
        if (notificationDialogActivity.isFinishing() || notificationDialogActivity.isDestroyed() || (bVar = notificationDialogActivity.f8758a) == null) {
            return;
        }
        bVar.show();
    }

    public static void p(NotificationDialogActivity notificationDialogActivity, DialogInterface dialogInterface) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-427216146")) {
            iSurgeon.surgeon$dispatch("-427216146", new Object[]{notificationDialogActivity, dialogInterface});
        } else {
            notificationDialogActivity.q();
        }
    }

    @JvmStatic
    public static final void startNotificationDialogActivity() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-84980361")) {
            iSurgeon.surgeon$dispatch("-84980361", new Object[0]);
        } else {
            INSTANCE.b();
        }
    }

    public void _$_clearFindViewByIdCache() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-806972196")) {
            iSurgeon.surgeon$dispatch("-806972196", new Object[]{this});
        }
    }

    public void finish() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1717861764")) {
            iSurgeon.surgeon$dispatch("-1717861764", new Object[]{this});
            return;
        }
        EventCenter.b().f(this.f8759b);
        f8757c = false;
        wg.b bVar = this.f8758a;
        if (bVar != null) {
            bVar.dismiss();
        }
        super/*com.aliexpress.framework.AlgBaseActivity*/.finish();
    }

    public /* bridge */ /* synthetic */ String getSPM_B() {
        return null;
    }

    public /* bridge */ /* synthetic */ boolean needContainerAutoSpmTrack() {
        return true;
    }

    public void onAttachedToWindow() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-100355551")) {
            iSurgeon.surgeon$dispatch("-100355551", new Object[]{this});
            return;
        }
        super/*com.aliexpress.framework.base.BaseSupervisorActivity*/.onAttachedToWindow();
        if (isFinishing()) {
            finish();
        }
    }

    public void onCreate(@Nullable Bundle savedInstanceState) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1107942528")) {
            iSurgeon.surgeon$dispatch("1107942528", new Object[]{this, savedInstanceState});
            return;
        }
        super.onCreate(savedInstanceState);
        if (!isFinishing() && !isDestroyed()) {
            EventCenter.b().e(this.f8759b, new EventType[]{EventType.build(FINISH_ACTIVITY_NAME, 10)});
            getWindow().getDecorView().post(new com.alibaba.aliexpresshd.home.ui.e(this, 2));
        } else {
            String str = ((AEBasicActivity) this).TAG;
            i.e(str, "TAG");
            sf.a.b(str, "onCreate activity isFinishing or isDestroyed");
        }
    }

    public final void q() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "765949509")) {
            iSurgeon.surgeon$dispatch("765949509", new Object[]{this});
            return;
        }
        String str = ((AEBasicActivity) this).TAG;
        i.e(str, "TAG");
        sf.a.a(str, "finishDialogActivity");
        if (isFinishing()) {
            return;
        }
        f8757c = false;
        finish();
    }

    public /* bridge */ /* synthetic */ boolean skipViewPagerTrack() {
        return false;
    }
}
