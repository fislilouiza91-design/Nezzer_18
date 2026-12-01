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
    public static final Object f14495f = new Object();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static a f14496g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f14497a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap<BroadcastReceiver, ArrayList<c>> f14498b = new HashMap<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap<String, ArrayList<c>> f14499c = new HashMap<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList<b> f14500d = new ArrayList<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final HandlerC0153a f14501e;

    /* JADX INFO: renamed from: l2.a$a, reason: collision with other inner class name */
    public class HandlerC0153a extends Handler {
        public HandlerC0153a(Looper looper) {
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
        public final Intent f14503a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final ArrayList<c> f14504b;

        public b(Intent intent, ArrayList<c> arrayList) {
            this.f14503a = intent;
            this.f14504b = arrayList;
        }
    }

    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final IntentFilter f14505a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final BroadcastReceiver f14506b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f14507c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f14508d;

        public c(IntentFilter intentFilter, BroadcastReceiver broadcastReceiver) {
            this.f14505a = intentFilter;
            this.f14506b = broadcastReceiver;
        }

        public final String toString() {
            StringBuilder sbA = androidx.fragment.app.a.a(128, "Receiver{");
            sbA.append(this.f14506b);
            sbA.append(" filter=");
            sbA.append(this.f14505a);
            if (this.f14508d) {
                sbA.append(" DEAD");
            }
            sbA.append("}");
            return sbA.toString();
        }
    }

    public a(Context context) {
        this.f14497a = context;
        this.f14501e = new HandlerC0153a(context.getMainLooper());
    }

    @NonNull
    public static a b(@NonNull Context context) {
        a aVar;
        synchronized (f14495f) {
            try {
                if (f14496g == null) {
                    f14496g = new a(context.getApplicationContext());
                }
                aVar = f14496g;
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
            synchronized (this.f14498b) {
                try {
                    size = this.f14500d.size();
                    if (size <= 0) {
                        return;
                    }
                    bVarArr = new b[size];
                    this.f14500d.toArray(bVarArr);
                    this.f14500d.clear();
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            for (int i10 = 0; i10 < size; i10++) {
                b bVar = bVarArr[i10];
                int size2 = bVar.f14504b.size();
                for (int i11 = 0; i11 < size2; i11++) {
                    c cVar = bVar.f14504b.get(i11);
                    if (!cVar.f14508d) {
                        cVar.f14506b.onReceive(this.f14497a, bVar.f14503a);
                    }
                }
            }
        }
    }

    public final void c(@NonNull BroadcastReceiver broadcastReceiver, @NonNull IntentFilter intentFilter) {
        synchronized (this.f14498b) {
            try {
                c cVar = new c(intentFilter, broadcastReceiver);
                ArrayList<c> arrayList = this.f14498b.get(broadcastReceiver);
                if (arrayList == null) {
                    arrayList = new ArrayList<>(1);
                    this.f14498b.put(broadcastReceiver, arrayList);
                }
                arrayList.add(cVar);
                for (int i10 = 0; i10 < intentFilter.countActions(); i10++) {
                    String action = intentFilter.getAction(i10);
                    ArrayList<c> arrayList2 = this.f14499c.get(action);
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList<>(1);
                        this.f14499c.put(action, arrayList2);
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
        synchronized (this.f14498b) {
            try {
                String action = intent.getAction();
                String strResolveTypeIfNeeded = intent.resolveTypeIfNeeded(this.f14497a.getContentResolver());
                Uri data = intent.getData();
                String scheme = intent.getScheme();
                Set<String> categories = intent.getCategories();
                boolean z10 = (intent.getFlags() & 8) != 0;
                if (z10) {
                    intent.toString();
                }
                ArrayList<c> arrayList = this.f14499c.get(intent.getAction());
                if (arrayList != null) {
                    if (z10) {
                        arrayList.toString();
                    }
                    ArrayList arrayList2 = null;
                    for (int i10 = 0; i10 < arrayList.size(); i10++) {
                        c cVar = arrayList.get(i10);
                        if (z10) {
                            Objects.toString(cVar.f14505a);
                        }
                        if (!cVar.f14507c && (iMatch = cVar.f14505a.match(action, strResolveTypeIfNeeded, scheme, data, categories, "LocalBroadcastManager")) >= 0) {
                            if (z10) {
                                Integer.toHexString(iMatch);
                            }
                            if (arrayList2 == null) {
                                arrayList2 = new ArrayList();
                            }
                            arrayList2.add(cVar);
                            cVar.f14507c = true;
                        }
                    }
                    if (arrayList2 != null) {
                        for (int i11 = 0; i11 < arrayList2.size(); i11++) {
                            ((c) arrayList2.get(i11)).f14507c = false;
                        }
                        this.f14500d.add(new b(intent, arrayList2));
                        if (!this.f14501e.hasMessages(1)) {
                            this.f14501e.sendEmptyMessage(1);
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
        synchronized (this.f14498b) {
            try {
                ArrayList<c> arrayListRemove = this.f14498b.remove(broadcastReceiver);
                if (arrayListRemove == null) {
                    return;
                }
                for (int size = arrayListRemove.size() - 1; size >= 0; size--) {
                    c cVar = arrayListRemove.get(size);
                    cVar.f14508d = true;
                    for (int i10 = 0; i10 < cVar.f14505a.countActions(); i10++) {
                        String action = cVar.f14505a.getAction(i10);
                        ArrayList<c> arrayList = this.f14499c.get(action);
                        if (arrayList != null) {
                            for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                                c cVar2 = arrayList.get(size2);
                                if (cVar2.f14506b == broadcastReceiver) {
                                    cVar2.f14508d = true;
                                    arrayList.remove(size2);
                                }
                            }
                            if (arrayList.size() <= 0) {
                                this.f14499c.remove(action);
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
