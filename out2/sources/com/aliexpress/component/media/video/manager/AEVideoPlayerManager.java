package com.aliexpress.component.media.video.manager;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.open.nocaptcha.INoCaptchaComponent;
import com.aliexpress.component.media.video.AEVideoPlayerView;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class AEVideoPlayerManager {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static WeakReference<AEVideoPlayerView> a;
    public static boolean b;
    public static final AEVideoPlayerManager e = new AEVideoPlayerManager();
    public static final AEVideoPlayerManager$mNetworkChangeMonitor$1 c = new BroadcastReceiver() { // from class: com.aliexpress.component.media.video.manager.AEVideoPlayerManager$mNetworkChangeMonitor$1
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // android.content.BroadcastReceiver
        public void onReceive(@Nullable Context context, @Nullable Intent intent) {
            AEVideoPlayerView aEVideoPlayerViewA;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-313983682")) {
                iSurgeon.surgeon$dispatch("-313983682", new Object[]{this, context, intent});
                return;
            }
            Object systemService = context != null ? context.getSystemService("connectivity") : null;
            if (!(systemService instanceof ConnectivityManager)) {
                systemService = null;
            }
            ConnectivityManager connectivityManager = (ConnectivityManager) systemService;
            NetworkInfo activeNetworkInfo = connectivityManager != null ? connectivityManager.getActiveNetworkInfo() : null;
            if (activeNetworkInfo == null || (aEVideoPlayerViewA = AEVideoPlayerManager.e.a()) == null) {
                return;
            }
            aEVideoPlayerViewA.onNetworkChange(activeNetworkInfo);
        }
    };
    public static final AEVideoPlayerManager$mBatteryReceiver$1 d = new BroadcastReceiver() { // from class: com.aliexpress.component.media.video.manager.AEVideoPlayerManager$mBatteryReceiver$1
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // android.content.BroadcastReceiver
        public void onReceive(@Nullable Context context, @Nullable Intent intent) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1443453206")) {
                iSurgeon.surgeon$dispatch("1443453206", new Object[]{this, context, intent});
                return;
            }
            Integer numValueOf = intent != null ? Integer.valueOf(intent.getIntExtra(INoCaptchaComponent.status, 1)) : null;
            int intExtra = intent != null ? intent.getIntExtra("level", 0) : 0;
            int intExtra2 = intent != null ? intent.getIntExtra("scale", 0) : 1;
            if (numValueOf != null) {
                int iIntValue = numValueOf.intValue();
                AEVideoPlayerView aEVideoPlayerViewA = AEVideoPlayerManager.e.a();
                if (aEVideoPlayerViewA != null) {
                    aEVideoPlayerViewA.onBatteryStatus(iIntValue, intExtra, intExtra2);
                }
            }
        }
    };

    @Nullable
    public final AEVideoPlayerView a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1753436835")) {
            return (AEVideoPlayerView) iSurgeon.surgeon$dispatch("-1753436835", new Object[]{this});
        }
        WeakReference<AEVideoPlayerView> weakReference = a;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-294802143")) {
            ((Boolean) iSurgeon.surgeon$dispatch("-294802143", new Object[]{this})).getClass();
            return;
        }
        AEVideoPlayerView aEVideoPlayerViewA = a();
        if (aEVideoPlayerViewA != null) {
            if (aEVideoPlayerViewA.isFullScreen()) {
                aEVideoPlayerViewA.exitFullScreen();
            } else if (aEVideoPlayerViewA.isTinyWindow()) {
                aEVideoPlayerViewA.exitTinyWindow();
            }
        }
    }

    public final void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-533506020")) {
            iSurgeon.surgeon$dispatch("-533506020", new Object[]{this});
            return;
        }
        AEVideoPlayerView aEVideoPlayerViewA = a();
        if (aEVideoPlayerViewA != null) {
            aEVideoPlayerViewA.release();
        }
    }

    public final void d(@NotNull AEVideoPlayerView aEVideoPlayerView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-943047543")) {
            iSurgeon.surgeon$dispatch("-943047543", new Object[]{this, aEVideoPlayerView});
            return;
        }
        if (i.a(a(), aEVideoPlayerView)) {
            return;
        }
        AEVideoPlayerView aEVideoPlayerViewA = a();
        if (aEVideoPlayerViewA != null) {
            aEVideoPlayerViewA.release();
        }
        a = new WeakReference<>(aEVideoPlayerView);
        if (b) {
            return;
        }
        Context context = aEVideoPlayerView.getContext();
        i.b(context, "videoPlayer.context");
        context.getApplicationContext().registerReceiver(d, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        IntentFilter intentFilter = new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE");
        Context context2 = aEVideoPlayerView.getContext();
        i.b(context2, "videoPlayer.context");
        context2.getApplicationContext().registerReceiver(c, intentFilter);
        b = true;
    }
}
