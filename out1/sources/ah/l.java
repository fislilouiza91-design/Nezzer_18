package ah;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import android.media.AudioAttributes;
import android.net.Uri;
import android.os.Build;
import com.alibaba.aliexpresshd.TaobaoIntentService;
import com.alibaba.aliexpresshd.notification.PushMessageExt;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class l {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final l f114a = new l();

    @JvmStatic
    public static final void a(@NotNull Context context, @Nullable String str, @Nullable String str2, int i10, @Nullable String str3, @Nullable PushMessageExt pushMessageExt, @NotNull androidx.core.app.v vVar) {
        String str4;
        String str5;
        NotificationChannel notificationChannelB;
        String strL = str;
        String str6 = str2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "868621399")) {
            iSurgeon.surgeon$dispatch("868621399", new Object[]{context, strL, str6, Integer.valueOf(i10), str3, pushMessageExt, vVar});
            return;
        }
        kotlin.jvm.internal.i.f(context, "context");
        boolean zA = dh.q.a();
        if (zA) {
            strL = kotlin.jvm.internal.i.l("_sound", strL);
        }
        if (zA) {
            str6 = ((Object) str6) + "_sound";
        }
        int i11 = Build.VERSION.SDK_INT;
        if (i11 >= 26) {
            boolean zM = ug.a.g().m(pushMessageExt);
            l lVar = f114a;
            if (zM || xg.g.n(pushMessageExt)) {
                str4 = strL;
                str5 = CodeInputView.EMPTY_TEXT;
                String str7 = str4 == null ? str5 : str4;
                if (str6 == null) {
                    str6 = str5;
                }
                String str8 = str3 == null ? str5 : str3;
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-703597146")) {
                    notificationChannelB = d.b(iSurgeon2.surgeon$dispatch("-703597146", new Object[]{context, str7, str6, Integer.valueOf(i10), str8, pushMessageExt}));
                } else {
                    sf.a.a("PushChannelManager", "buildCustomUIPushChannel channelId:" + str7 + ", channelName:" + ((Object) str6) + ", importance:" + i10 + ", description:" + str8);
                    if (i11 >= 26) {
                        NotificationChannel notificationChannelA = k.a(str7, str6, i10);
                        if (dh.q.a()) {
                            dh.q.e(context, null, notificationChannelA);
                        } else if (TaobaoIntentService.PUSH_CUSTOM_AUDIO.equals(pushMessageExt.sound)) {
                            notificationChannelA.setSound(lVar.b(context), new AudioAttributes.Builder().setUsage(5).setContentType(1).build());
                        } else if (dh.q.c(pushMessageExt.sound)) {
                            dh.q.e(context, null, notificationChannelA);
                        }
                        notificationChannelA.setDescription(str8);
                        if (vf.a.f().i()) {
                            notificationChannelA.setShowBadge(true);
                        }
                        notificationChannelA.setLightColor(-65536);
                        notificationChannelA.enableLights(true);
                        notificationChannelA.enableVibration(true);
                        notificationChannelB = notificationChannelA;
                    } else {
                        notificationChannelB = null;
                    }
                }
            } else {
                String str9 = strL == null ? CodeInputView.EMPTY_TEXT : strL;
                if (str6 == null) {
                    str6 = CodeInputView.EMPTY_TEXT;
                }
                String str10 = str3 == null ? CodeInputView.EMPTY_TEXT : str3;
                ISurgeon iSurgeon3 = $surgeonFlag;
                str4 = strL;
                if (InstrumentAPI.support(iSurgeon3, "-1364832696")) {
                    notificationChannelB = d.b(iSurgeon3.surgeon$dispatch("-1364832696", new Object[]{context, str9, str6, Integer.valueOf(i10), str10, pushMessageExt}));
                    str5 = CodeInputView.EMPTY_TEXT;
                } else {
                    String str11 = str10;
                    str5 = CodeInputView.EMPTY_TEXT;
                    sf.a.a("PushChannelManager", "buildNormalPushChannel channelId:" + str9 + ", channelName:" + ((Object) str6) + ", importance:" + i10 + ", description:" + str11);
                    if (i11 >= 26) {
                        NotificationChannel notificationChannelA2 = k.a(str9, str6, i10);
                        if (dh.v.a()) {
                            notificationChannelA2.setLockscreenVisibility(1);
                        }
                        if (dh.q.a()) {
                            dh.q.e(context, null, notificationChannelA2);
                        } else if (TaobaoIntentService.PUSH_CUSTOM_AUDIO.equals(pushMessageExt.sound)) {
                            notificationChannelA2.setSound(lVar.b(context), new AudioAttributes.Builder().setUsage(5).setContentType(1).build());
                        } else if (dh.q.c(pushMessageExt.sound)) {
                            dh.q.e(context, null, notificationChannelA2);
                        }
                        notificationChannelA2.setDescription(str11);
                        if (vf.a.f().i()) {
                            notificationChannelA2.setShowBadge(true);
                        }
                        notificationChannelB = notificationChannelA2;
                    } else {
                        notificationChannelB = null;
                    }
                }
            }
            if (dh.v.a() && notificationChannelB != null) {
                notificationChannelB.setLockscreenVisibility(1);
            }
            Object systemService = context.getSystemService("notification");
            if (systemService == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.app.NotificationManager");
            }
            NotificationManager notificationManager = (NotificationManager) systemService;
            if (notificationChannelB != null) {
                notificationManager.createNotificationChannel(notificationChannelB);
            }
        } else {
            str4 = strL;
            str5 = CodeInputView.EMPTY_TEXT;
        }
        vVar.f1756w = str4 == null ? str5 : str4;
    }

    public final Uri b(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "567158287")) {
            return (Uri) iSurgeon.surgeon$dispatch("567158287", new Object[]{this, context});
        }
        return Uri.parse("android.resource://" + ((Object) context.getPackageName()) + "/2131820551");
    }
}
