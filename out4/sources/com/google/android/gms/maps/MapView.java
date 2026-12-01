package com.google.android.gms.maps;

import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import android.os.StrictMode;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import com.google.android.gms.common.GooglePlayServicesNotAvailableException;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.maps.internal.IMapViewDelegate;
import com.google.android.gms.maps.model.RuntimeRemoteException;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class MapView extends FrameLayout {
    public final b a;

    @VisibleForTesting
    public static class a implements hi1.b {
        public final MapView a;
        public final IMapViewDelegate b;
        public View c;

        public a(MapView mapView, IMapViewDelegate iMapViewDelegate) {
            this.b = iMapViewDelegate;
            com.google.android.gms.common.internal.g.i(mapView);
            this.a = mapView;
        }

        @Override // hi1.b
        public final void onCreate(Bundle bundle) {
            MapView mapView = this.a;
            IMapViewDelegate iMapViewDelegate = this.b;
            try {
                Bundle bundle2 = new Bundle();
                si1.a.b(bundle, bundle2);
                iMapViewDelegate.onCreate(bundle2);
                si1.a.b(bundle2, bundle);
                this.c = (View) ObjectWrapper.unwrap(iMapViewDelegate.getView());
                mapView.removeAllViews();
                mapView.addView(this.c);
            } catch (RemoteException e) {
                throw new RuntimeRemoteException(e);
            }
        }

        @Override // hi1.b
        public final void onDestroy() {
            try {
                this.b.onDestroy();
            } catch (RemoteException e) {
                throw new RuntimeRemoteException(e);
            }
        }

        @Override // hi1.b
        public final void onLowMemory() {
            try {
                this.b.onLowMemory();
            } catch (RemoteException e) {
                throw new RuntimeRemoteException(e);
            }
        }

        @Override // hi1.b
        public final void onPause() {
            try {
                this.b.onPause();
            } catch (RemoteException e) {
                throw new RuntimeRemoteException(e);
            }
        }

        @Override // hi1.b
        public final void onResume() {
            try {
                this.b.onResume();
            } catch (RemoteException e) {
                throw new RuntimeRemoteException(e);
            }
        }

        @Override // hi1.b
        public final void onSaveInstanceState(Bundle bundle) {
            try {
                Bundle bundle2 = new Bundle();
                si1.a.b(bundle, bundle2);
                this.b.onSaveInstanceState(bundle2);
                si1.a.b(bundle2, bundle);
            } catch (RemoteException e) {
                throw new RuntimeRemoteException(e);
            }
        }

        @Override // hi1.b
        public final void onStart() {
            try {
                this.b.onStart();
            } catch (RemoteException e) {
                throw new RuntimeRemoteException(e);
            }
        }

        @Override // hi1.b
        public final void onStop() {
            try {
                this.b.onStop();
            } catch (RemoteException e) {
                throw new RuntimeRemoteException(e);
            }
        }
    }

    @VisibleForTesting
    public static class b extends hi1.a<a> {
        public final MapView e;
        public final Context f;
        public hi1.c g;
        public final GoogleMapOptions h;
        public final ArrayList i = new ArrayList();

        @VisibleForTesting
        public b(MapView mapView, Context context, GoogleMapOptions googleMapOptions) {
            this.e = mapView;
            this.f = context;
            this.h = googleMapOptions;
        }

        @Override // hi1.a
        public final void a(hi1.c cVar) {
            Context context = this.f;
            this.g = cVar;
            if (this.a == null) {
                try {
                    try {
                        d.a(context);
                        IMapViewDelegate iMapViewDelegateZza = si1.b.a(context).zza(ObjectWrapper.wrap(context), this.h);
                        if (iMapViewDelegateZza == null) {
                            return;
                        }
                        this.g.a(new a(this.e, iMapViewDelegateZza));
                        ArrayList<e> arrayList = this.i;
                        for (e eVar : arrayList) {
                            a aVar = (a) this.a;
                            aVar.getClass();
                            try {
                                aVar.b.getMapAsync(new zzac(aVar, eVar));
                            } catch (RemoteException e) {
                                throw new RuntimeRemoteException(e);
                            }
                        }
                        arrayList.clear();
                    } catch (RemoteException e2) {
                        throw new RuntimeRemoteException(e2);
                    }
                } catch (GooglePlayServicesNotAvailableException unused) {
                }
            }
        }
    }

    public MapView(Context context) {
        super(context);
        this.a = new b(this, context, null);
        setClickable(true);
    }

    public void getMapAsync(e eVar) {
        com.google.android.gms.common.internal.g.d("getMapAsync() must be called on the main thread");
        b bVar = this.a;
        hi1.b bVar2 = bVar.a;
        if (bVar2 == null) {
            bVar.i.add(eVar);
            return;
        }
        a aVar = (a) bVar2;
        try {
            aVar.b.getMapAsync(new zzac(aVar, eVar));
        } catch (RemoteException e) {
            throw new RuntimeRemoteException(e);
        }
    }

    public final void onCreate(Bundle bundle) {
        b bVar = this.a;
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitAll().build());
        try {
            bVar.getClass();
            bVar.d(bundle, new hi1.d(bVar, bundle));
            if (bVar.a == null) {
                hi1.a.b(this);
            }
        } finally {
            StrictMode.setThreadPolicy(threadPolicy);
        }
    }

    public final void onDestroy() {
        b bVar = this.a;
        hi1.b bVar2 = bVar.a;
        if (bVar2 != null) {
            bVar2.onDestroy();
        } else {
            bVar.c(1);
        }
    }

    public final void onEnterAmbient(Bundle bundle) {
        com.google.android.gms.common.internal.g.d("onEnterAmbient() must be called on the main thread");
        hi1.b bVar = this.a.a;
        if (bVar != null) {
            a aVar = (a) bVar;
            aVar.getClass();
            try {
                Bundle bundle2 = new Bundle();
                si1.a.b(bundle, bundle2);
                aVar.b.onEnterAmbient(bundle2);
                si1.a.b(bundle2, bundle);
            } catch (RemoteException e) {
                throw new RuntimeRemoteException(e);
            }
        }
    }

    public final void onExitAmbient() {
        com.google.android.gms.common.internal.g.d("onExitAmbient() must be called on the main thread");
        hi1.b bVar = this.a.a;
        if (bVar != null) {
            a aVar = (a) bVar;
            aVar.getClass();
            try {
                aVar.b.onExitAmbient();
            } catch (RemoteException e) {
                throw new RuntimeRemoteException(e);
            }
        }
    }

    public final void onLowMemory() {
        hi1.b bVar = this.a.a;
        if (bVar != null) {
            bVar.onLowMemory();
        }
    }

    public final void onPause() {
        b bVar = this.a;
        hi1.b bVar2 = bVar.a;
        if (bVar2 != null) {
            bVar2.onPause();
        } else {
            bVar.c(5);
        }
    }

    public final void onResume() {
        b bVar = this.a;
        bVar.getClass();
        bVar.d(null, new hi1.g(bVar));
    }

    public final void onSaveInstanceState(Bundle bundle) {
        b bVar = this.a;
        hi1.b bVar2 = bVar.a;
        if (bVar2 != null) {
            bVar2.onSaveInstanceState(bundle);
            return;
        }
        Bundle bundle2 = bVar.b;
        if (bundle2 != null) {
            bundle.putAll(bundle2);
        }
    }

    public final void onStart() {
        b bVar = this.a;
        bVar.getClass();
        bVar.d(null, new hi1.f(bVar));
    }

    public final void onStop() {
        b bVar = this.a;
        hi1.b bVar2 = bVar.a;
        if (bVar2 != null) {
            bVar2.onStop();
        } else {
            bVar.c(4);
        }
    }

    public MapView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = new b(this, context, GoogleMapOptions.createFromAttributes(context, attributeSet));
        setClickable(true);
    }

    public MapView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.a = new b(this, context, GoogleMapOptions.createFromAttributes(context, attributeSet));
        setClickable(true);
    }

    public MapView(Context context, GoogleMapOptions googleMapOptions) {
        super(context);
        this.a = new b(this, context, googleMapOptions);
        setClickable(true);
    }
}
