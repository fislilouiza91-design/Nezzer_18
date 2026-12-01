package com.hihonor.push.sdk;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.text.TextUtils;
import com.alibaba.android.umbrella.performance.b;
import com.hihonor.push.sdk.common.data.DownMsgType;
import java.lang.ref.WeakReference;
import java.util.concurrent.ThreadPoolExecutor;
import pl1.a0;
import pl1.b0;
import pl1.c0;
import pl1.d;
import pl1.e;
import pl1.s0;
import pl1.y;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public abstract class HonorMessageService extends Service {
    public static final /* synthetic */ int c = 0;
    public final a a;
    public final Messenger b;

    public static class a extends Handler {
        public final WeakReference<HonorMessageService> a;

        public a(Looper looper, HonorMessageService honorMessageService) {
            super(looper);
            this.a = new WeakReference<>(honorMessageService);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            Bundle data;
            HonorMessageService honorMessageService = this.a.get();
            if (honorMessageService == null || (data = message.getData()) == null) {
                return;
            }
            Intent intent = new Intent();
            intent.putExtras(data);
            int i = HonorMessageService.c;
            honorMessageService.a(intent);
        }
    }

    public HonorMessageService() {
        a aVar = new a(Looper.getMainLooper(), this);
        this.a = aVar;
        this.b = new Messenger(aVar);
    }

    public final void a(Intent intent) {
        try {
            if (TextUtils.equals(intent.getStringExtra("event_type"), DownMsgType.RECEIVE_TOKEN)) {
                String stringExtra = intent.getStringExtra("push_token");
                Context contextA = y.e.a();
                b bVar = b.b;
                if (!TextUtils.equals(stringExtra, bVar.b(contextA))) {
                    bVar.a(contextA, stringExtra);
                }
                onNewToken(stringExtra);
                return;
            }
            c0 c0Var = new c0(intent);
            ThreadPoolExecutor threadPoolExecutor = b0.c.b;
            a0 a0Var = new a0();
            try {
                threadPoolExecutor.execute(new s0(a0Var, c0Var));
            } catch (Exception e) {
                a0Var.a(e);
            }
            d dVar = a0Var.a;
            e eVar = new e();
            eVar.a = this;
            dVar.getClass();
            dVar.b(new pl1.h0(b0.c.a, eVar));
        } catch (Exception e2) {
            e2.getMessage();
        }
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        return this.b.getBinder();
    }

    public void onNewToken(String str) {
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        super.onStartCommand(intent, i, i2);
        a(intent);
        return 2;
    }

    public void onMessageReceived(pl1.b bVar) {
    }
}
