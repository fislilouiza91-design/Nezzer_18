package l2;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Deprecated
public final class a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Object f60438f = new Object();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static a f60439g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f60440a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap<BroadcastReceiver, ArrayList<c>> f60441b = new HashMap<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap<String, ArrayList<c>> f60442c = new HashMap<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList<b> f60443d = new ArrayList<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final HandlerC0729a f60444e;

    /* JADX INFO: renamed from: l2.a$a, reason: collision with other inner class name */
    public class HandlerC0729a extends Handler {
        public HandlerC0729a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            if (message.what != 1) {
                super.handleMessage(message);
            } else {
                a.this.a();
            }
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Intent f60446a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final ArrayList<c> f60447b;

        public b(Intent intent, ArrayList<c> arrayList) {
            this.f60446a = intent;
            this.f60447b = arrayList;
        }
    }

    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final IntentFilter f60448a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final BroadcastReceiver f60449b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f60450c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f60451d;

        public c(IntentFilter intentFilter, BroadcastReceiver broadcastReceiver) {
            this.f60448a = intentFilter;
            this.f60449b = broadcastReceiver;
        }

        public final String toString() {
            StringBuilder sbA = androidx.fragment.app.a.a(128, "Receiver{");
            sbA.append(this.f60449b);
            sbA.append(" filter=");
            sbA.append(this.f60448a);
            if (this.f60451d) {
                sbA.append(" DEAD");
            }
            sbA.append("}");
            return sbA.toString();
        }
    }

    public a(Context context) {
        this.f60440a = context;
        this.f60444e = new HandlerC0729a(context.getMainLooper());
    }

    @NonNull
    public static a b(@NonNull Context context) {
        a aVar;
        synchronized (f60438f) {
            try {
                if (f60439g == null) {
                    f60439g = new a(context.getApplicationContext());
                }
                aVar = f60439g;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return aVar;
    }

    public final void a() {
        int size;
        b[] bVarArr;
        while (true) {
            synchronized (this.f60441b) {
                try {
                    size = this.f60443d.size();
                    if (size <= 0) {
                        return;
                    }
                    bVarArr = new b[size];
                    this.f60443d.toArray(bVarArr);
                    this.f60443d.clear();
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            for (int i12 = 0; i12 < size; i12++) {
                b bVar = bVarArr[i12];
                int size2 = bVar.f60447b.size();
                for (int i13 = 0; i13 < size2; i13++) {
                    c cVar = bVar.f60447b.get(i13);
                    if (!cVar.f60451d) {
                        cVar.f60449b.onReceive(this.f60440a, bVar.f60446a);
                    }
                }
            }
        }
    }

    public final void c(@NonNull BroadcastReceiver broadcastReceiver, @NonNull IntentFilter intentFilter) {
        synchronized (this.f60441b) {
            try {
                c cVar = new c(intentFilter, broadcastReceiver);
                ArrayList<c> arrayList = this.f60441b.get(broadcastReceiver);
                if (arrayList == null) {
                    arrayList = new ArrayList<>(1);
                    this.f60441b.put(broadcastReceiver, arrayList);
                }
                arrayList.add(cVar);
                for (int i12 = 0; i12 < intentFilter.countActions(); i12++) {
                    String action = intentFilter.getAction(i12);
                    ArrayList<c> arrayList2 = this.f60442c.get(action);
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList<>(1);
                        this.f60442c.put(action, arrayList2);
                    }
                    arrayList2.add(cVar);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final boolean d(@NonNull Intent intent) {
        int iMatch;
        synchronized (this.f60441b) {
            try {
                String action = intent.getAction();
                String strResolveTypeIfNeeded = intent.resolveTypeIfNeeded(this.f60440a.getContentResolver());
                Uri data = intent.getData();
                String scheme = intent.getScheme();
                Set<String> categories = intent.getCategories();
                boolean z12 = (intent.getFlags() & 8) != 0;
                if (z12) {
                    intent.toString();
                }
                ArrayList<c> arrayList = this.f60442c.get(intent.getAction());
                if (arrayList != null) {
                    if (z12) {
                        arrayList.toString();
                    }
                    ArrayList arrayList2 = null;
                    for (int i12 = 0; i12 < arrayList.size(); i12++) {
                        c cVar = arrayList.get(i12);
                        if (z12) {
                            Objects.toString(cVar.f60448a);
                        }
                        if (!cVar.f60450c && (iMatch = cVar.f60448a.match(action, strResolveTypeIfNeeded, scheme, data, categories, "LocalBroadcastManager")) >= 0) {
                            if (z12) {
                                Integer.toHexString(iMatch);
                            }
                            if (arrayList2 == null) {
                                arrayList2 = new ArrayList();
                            }
                            arrayList2.add(cVar);
                            cVar.f60450c = true;
                        }
                    }
                    if (arrayList2 != null) {
                        for (int i13 = 0; i13 < arrayList2.size(); i13++) {
                            ((c) arrayList2.get(i13)).f60450c = false;
                        }
                        this.f60443d.add(new b(intent, arrayList2));
                        if (!this.f60444e.hasMessages(1)) {
                            this.f60444e.sendEmptyMessage(1);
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

    public final void e(@NonNull BroadcastReceiver broadcastReceiver) {
        synchronized (this.f60441b) {
            try {
                ArrayList<c> arrayListRemove = this.f60441b.remove(broadcastReceiver);
                if (arrayListRemove == null) {
                    return;
                }
                for (int size = arrayListRemove.size() - 1; size >= 0; size--) {
                    c cVar = arrayListRemove.get(size);
                    cVar.f60451d = true;
                    for (int i12 = 0; i12 < cVar.f60448a.countActions(); i12++) {
                        String action = cVar.f60448a.getAction(i12);
                        ArrayList<c> arrayList = this.f60442c.get(action);
                        if (arrayList != null) {
                            for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                                c cVar2 = arrayList.get(size2);
                                if (cVar2.f60449b == broadcastReceiver) {
                                    cVar2.f60451d = true;
                                    arrayList.remove(size2);
                                }
                            }
                            if (arrayList.size() <= 0) {
                                this.f60442c.remove(action);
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
