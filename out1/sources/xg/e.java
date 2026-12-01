package xg;

import aj1.j;
import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.widget.RemoteViews;
import androidx.annotation.RequiresApi;
import androidx.core.app.v;
import com.ahe.android.hybridengine.feature.snapshot.model.AHESnapshotModel;
import com.alibaba.aliexpresshd.notification.PushMessageExt;
import com.alibaba.aliexpresshd.push.pojo.NotificationCustomResult;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class e implements vg.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f16895a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ f f16896b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Context f16897c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ NotificationCustomResult f16898d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ PushMessageExt f16899e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f16900f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ v f16901g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ qg.a f16902h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f16903i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ long f16904j;

    public e(String str, f fVar, Context context, NotificationCustomResult notificationCustomResult, PushMessageExt pushMessageExt, String str2, v vVar, qg.a aVar, int i10, long j10) {
        this.f16895a = str;
        this.f16896b = fVar;
        this.f16897c = context;
        this.f16898d = notificationCustomResult;
        this.f16899e = pushMessageExt;
        this.f16900f = str2;
        this.f16901g = vVar;
        this.f16902h = aVar;
        this.f16903i = i10;
        this.f16904j = j10;
    }

    @Override // vg.b
    @RequiresApi(api = 23)
    public final void a(@Nullable ConcurrentHashMap<String, Object> concurrentHashMap) {
        String str;
        String str2;
        String str3;
        long j10 = this.f16904j;
        v vVar = this.f16901g;
        PushMessageExt pushMessageExt = this.f16899e;
        String str4 = this.f16900f;
        NotificationCustomResult notificationCustomResult = this.f16898d;
        Context context = this.f16897c;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "948043035")) {
            iSurgeon.surgeon$dispatch("948043035", new Object[]{this, concurrentHashMap});
            return;
        }
        f fVar = this.f16896b;
        String str5 = this.f16895a;
        try {
            a.a("FullScreenNotificationManager", i.l(concurrentHashMap, "bitmapMap:"));
            str = "FullScreenNotificationManager";
            try {
                try {
                    RemoteViews remoteViews = new RemoteViews(context.getPackageName(), 2131560570);
                    vg.d.a(remoteViews, 2131365226);
                    try {
                        RemoteViews remoteViews2 = new RemoteViews(context.getPackageName(), 2131560303);
                        vg.d.a(remoteViews2, 2131363524);
                        vg.f fVar2 = vg.f.f16673a;
                        fVar2.v(notificationCustomResult, remoteViews2, pushMessageExt);
                        fVar2.w(notificationCustomResult, remoteViews2, pushMessageExt);
                        fVar2.s(notificationCustomResult, remoteViews2, false, context);
                        if (!TextUtils.isEmpty(str4) && (concurrentHashMap.get(str4) instanceof Bitmap)) {
                            remoteViews2.setImageViewBitmap(2131364064, (Bitmap) concurrentHashMap.get(str4));
                        }
                        remoteViews.addView(2131365226, remoteViews2);
                        vVar.f1755v = remoteViews;
                        vVar.f1752s = 1;
                        vVar.f(-1);
                        vVar.f1744k = 1;
                        this.f16902h.b();
                        h.f16915a.d(System.currentTimeMillis());
                        g.p(Integer.valueOf(this.f16903i), j10);
                        HashMap map = new HashMap();
                        map.put("type", "618staticfullScreen");
                        str3 = str5;
                        try {
                            map.put("jumpUrl", str3);
                            map.put("durationMs", String.valueOf(j10));
                            str2 = "Page_Push";
                            try {
                                j.i(str2, "FullScreenNotify_Show", map);
                                fVar.onSuccess();
                            } catch (Exception e10) {
                                e = e10;
                                a.b(str, i.l(e.getMessage(), "SetPushCustomUI_FullScreenNotify_Type_Error:"));
                                HashMap map2 = new HashMap();
                                map2.put(AHESnapshotModel.KEY_ERROR_MSG, e.getMessage());
                                map2.put("type", "618staticfullScreen");
                                map2.put("jumpUrl", str3);
                                j.f(str2, "SetPushCustomUI_FullScreenNotify_Type_Error", map2);
                                fVar.onFailure();
                            }
                        } catch (Exception e11) {
                            e = e11;
                            str2 = "Page_Push";
                            a.b(str, i.l(e.getMessage(), "SetPushCustomUI_FullScreenNotify_Type_Error:"));
                            HashMap map3 = new HashMap();
                            map3.put(AHESnapshotModel.KEY_ERROR_MSG, e.getMessage());
                            map3.put("type", "618staticfullScreen");
                            map3.put("jumpUrl", str3);
                            j.f(str2, "SetPushCustomUI_FullScreenNotify_Type_Error", map3);
                            fVar.onFailure();
                        }
                    } catch (Exception e12) {
                        e = e12;
                        str2 = "Page_Push";
                        str3 = str5;
                    }
                } catch (Exception e13) {
                    e = e13;
                    str3 = str5;
                }
            } catch (Exception e14) {
                e = e14;
                str2 = "Page_Push";
                str3 = str5;
                a.b(str, i.l(e.getMessage(), "SetPushCustomUI_FullScreenNotify_Type_Error:"));
                HashMap map4 = new HashMap();
                map4.put(AHESnapshotModel.KEY_ERROR_MSG, e.getMessage());
                map4.put("type", "618staticfullScreen");
                map4.put("jumpUrl", str3);
                j.f(str2, "SetPushCustomUI_FullScreenNotify_Type_Error", map4);
                fVar.onFailure();
            }
        } catch (Exception e15) {
            e = e15;
            str = "FullScreenNotificationManager";
        }
    }

    @Override // vg.b
    public final void b(@Nullable List<String> list, @Nullable List<Exception> list2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2095661382")) {
            iSurgeon.surgeon$dispatch("2095661382", new Object[]{this, list, list2});
            return;
        }
        try {
            a.b("FullScreenNotificationManager", i.l(list2, "errors:"));
            HashMap map = new HashMap();
            if (list2 != null && !list2.isEmpty()) {
                StringBuilder sb2 = new StringBuilder();
                Iterator<Exception> it = list2.iterator();
                while (it.hasNext()) {
                    sb2.append(it.next().getMessage());
                    sb2.append(",");
                }
                map.put(AHESnapshotModel.KEY_ERROR_MSG, sb2.toString());
            }
            if (list != null) {
                StringBuilder sb3 = new StringBuilder();
                Iterator<String> it2 = list.iterator();
                while (it2.hasNext()) {
                    sb3.append(it2.next());
                    sb3.append(",");
                }
                map.put("urls", sb3.toString());
            }
            j.f("Page_Push", "ImageDownloader_FullScreenNotify_Type_onFailure", map);
            this.f16896b.onFailure();
        } catch (Throwable th2) {
            HashMap map2 = new HashMap();
            map2.put(AHESnapshotModel.KEY_ERROR_MSG, th2.getMessage());
            j.f("Page_Push", "ImageDownloader_onFailure_Report", map2);
        }
    }
}
