package com.alibaba.wireless.security.open.middletier.fc.ui;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.Uri;
import android.os.Handler;
import android.os.Message;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class LocalBroadcastManager {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Object f15281f = new Object();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static LocalBroadcastManager f15282g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f15283a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final HashMap<BroadcastReceiver, ArrayList<IntentFilter>> f15284b = new HashMap<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final HashMap<String, ArrayList<ReceiverRecord>> f15285c = new HashMap<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ArrayList<BroadcastRecord> f15286d = new ArrayList<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Handler f15287e;

    public static class BroadcastRecord {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Intent f15289a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final ArrayList<ReceiverRecord> f15290b;

        public BroadcastRecord(Intent intent, ArrayList<ReceiverRecord> arrayList) {
            this.f15289a = intent;
            this.f15290b = arrayList;
        }
    }

    public static class ReceiverRecord {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final IntentFilter f15291a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final BroadcastReceiver f15292b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f15293c;

        public ReceiverRecord(IntentFilter intentFilter, BroadcastReceiver broadcastReceiver) {
            this.f15291a = intentFilter;
            this.f15292b = broadcastReceiver;
        }

        public String toString() {
            StringBuilder sbA = androidx.fragment.app.a.a(128, "Receiver{");
            sbA.append(this.f15292b);
            sbA.append(" filter=");
            sbA.append(this.f15291a);
            sbA.append("}");
            return sbA.toString();
        }
    }

    private LocalBroadcastManager(Context context) {
        this.f15283a = context;
        this.f15287e = new Handler(context.getMainLooper()) { // from class: com.alibaba.wireless.security.open.middletier.fc.ui.LocalBroadcastManager.1
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                if (message.what != 1) {
                    super.handleMessage(message);
                } else {
                    LocalBroadcastManager.this.a();
                }
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a() {
        int size;
        BroadcastRecord[] broadcastRecordArr;
        while (true) {
            synchronized (this.f15284b) {
                try {
                    size = this.f15286d.size();
                    if (size <= 0) {
                        return;
                    }
                    broadcastRecordArr = new BroadcastRecord[size];
                    this.f15286d.toArray(broadcastRecordArr);
                    this.f15286d.clear();
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            for (int i12 = 0; i12 < size; i12++) {
                BroadcastRecord broadcastRecord = broadcastRecordArr[i12];
                for (int i13 = 0; i13 < broadcastRecord.f15290b.size(); i13++) {
                    broadcastRecord.f15290b.get(i13).f15292b.onReceive(this.f15283a, broadcastRecord.f15289a);
                }
            }
        }
    }

    public static LocalBroadcastManager getInstance(Context context) {
        LocalBroadcastManager localBroadcastManager;
        synchronized (f15281f) {
            try {
                if (f15282g == null) {
                    f15282g = new LocalBroadcastManager(context.getApplicationContext());
                }
                localBroadcastManager = f15282g;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return localBroadcastManager;
    }

    public void registerReceiver(BroadcastReceiver broadcastReceiver, IntentFilter intentFilter) {
        synchronized (this.f15284b) {
            try {
                ReceiverRecord receiverRecord = new ReceiverRecord(intentFilter, broadcastReceiver);
                ArrayList<IntentFilter> arrayList = this.f15284b.get(broadcastReceiver);
                if (arrayList == null) {
                    arrayList = new ArrayList<>(1);
                    this.f15284b.put(broadcastReceiver, arrayList);
                }
                arrayList.add(intentFilter);
                for (int i12 = 0; i12 < intentFilter.countActions(); i12++) {
                    String action = intentFilter.getAction(i12);
                    ArrayList<ReceiverRecord> arrayList2 = this.f15285c.get(action);
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList<>(1);
                        this.f15285c.put(action, arrayList2);
                    }
                    arrayList2.add(receiverRecord);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public boolean sendBroadcast(Intent intent) {
        int iMatch;
        synchronized (this.f15284b) {
            try {
                String action = intent.getAction();
                String strResolveTypeIfNeeded = intent.resolveTypeIfNeeded(this.f15283a.getContentResolver());
                Uri data = intent.getData();
                String scheme = intent.getScheme();
                Set<String> categories = intent.getCategories();
                boolean z12 = (intent.getFlags() & 8) != 0;
                if (z12) {
                    intent.toString();
                }
                ArrayList<ReceiverRecord> arrayList = this.f15285c.get(intent.getAction());
                if (arrayList != null) {
                    if (z12) {
                        arrayList.toString();
                    }
                    ArrayList arrayList2 = null;
                    for (int i12 = 0; i12 < arrayList.size(); i12++) {
                        ReceiverRecord receiverRecord = arrayList.get(i12);
                        if (z12) {
                            Objects.toString(receiverRecord.f15291a);
                        }
                        if (!receiverRecord.f15293c && (iMatch = receiverRecord.f15291a.match(action, strResolveTypeIfNeeded, scheme, data, categories, "LocalBroadcastManager")) >= 0) {
                            if (z12) {
                                Integer.toHexString(iMatch);
                            }
                            if (arrayList2 == null) {
                                arrayList2 = new ArrayList();
                            }
                            arrayList2.add(receiverRecord);
                            receiverRecord.f15293c = true;
                        }
                    }
                    if (arrayList2 != null) {
                        for (int i13 = 0; i13 < arrayList2.size(); i13++) {
                            ((ReceiverRecord) arrayList2.get(i13)).f15293c = false;
                        }
                        this.f15286d.add(new BroadcastRecord(intent, arrayList2));
                        if (!this.f15287e.hasMessages(1)) {
                            this.f15287e.sendEmptyMessage(1);
                        }
                        return true;
                    }
                }
                return false;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void sendBroadcastSync(Intent intent) {
        if (sendBroadcast(intent)) {
            a();
        }
    }

    public void unregisterReceiver(BroadcastReceiver broadcastReceiver) {
        synchronized (this.f15284b) {
            try {
                ArrayList<IntentFilter> arrayListRemove = this.f15284b.remove(broadcastReceiver);
                if (arrayListRemove != null) {
                    for (int i12 = 0; i12 < arrayListRemove.size(); i12++) {
                        IntentFilter intentFilter = arrayListRemove.get(i12);
                        for (int i13 = 0; i13 < intentFilter.countActions(); i13++) {
                            String action = intentFilter.getAction(i13);
                            ArrayList<ReceiverRecord> arrayList = this.f15285c.get(action);
                            if (arrayList != null) {
                                int i14 = 0;
                                while (i14 < arrayList.size()) {
                                    if (arrayList.get(i14).f15292b == broadcastReceiver) {
                                        arrayList.remove(i14);
                                        i14--;
                                    }
                                    i14++;
                                }
                                if (arrayList.size() <= 0) {
                                    this.f15285c.remove(action);
                                }
                            }
                        }
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
