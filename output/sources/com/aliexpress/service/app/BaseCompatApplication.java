package com.aliexpress.service.app;

import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.ServiceConnection;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import com.aliexpress.service.utils.l;
import u51.d;
import z51.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class BaseCompatApplication extends Application {
    @Override // android.content.ContextWrapper, android.content.Context
    public boolean bindService(Intent intent, ServiceConnection serviceConnection, int i12) {
        try {
            return super.bindService(intent, serviceConnection, i12);
        } catch (Throwable th2) {
            if (a.a() != 4) {
                throw th2;
            }
            l.d("BaseCompatApplication", th2, new Object[0]);
            return false;
        }
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public int checkPermission(String str, int i12, int i13) {
        try {
            return super.checkPermission(str, i12, i13);
        } catch (Throwable th2) {
            if (a.a() != 4) {
                throw th2;
            }
            l.d("BaseCompatApplication", th2, new Object[0]);
            return 0;
        }
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Context getApplicationContext() {
        return this;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Object getSystemService(String str) {
        try {
            return super.getSystemService(str);
        } catch (Throwable th2) {
            if (a.a() != 4) {
                throw th2;
            }
            l.d("BaseCompatApplication", th2, new Object[0]);
            return null;
        }
    }

    @Override // android.app.Application
    public void onCreate() {
        super.onCreate();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Intent registerReceiver(BroadcastReceiver broadcastReceiver, IntentFilter intentFilter) {
        try {
            Intent intentB = d.a().b(broadcastReceiver, intentFilter);
            if (intentB != null) {
                return intentB;
            }
            if (Build.VERSION.SDK_INT < 33) {
                return super.registerReceiver(broadcastReceiver, intentFilter);
            }
            try {
                return super.registerReceiver(broadcastReceiver, intentFilter);
            } catch (SecurityException unused) {
                return super.registerReceiver(broadcastReceiver, intentFilter, 2);
            }
        } catch (Throwable th2) {
            if (a.a() != 4) {
                throw th2;
            }
            l.d("BaseCompatApplication", th2, new Object[0]);
            return null;
        }
    }

    public Intent registerReceiverParent(BroadcastReceiver broadcastReceiver, IntentFilter intentFilter) {
        return super.registerReceiver(broadcastReceiver, intentFilter);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public void sendBroadcast(Intent intent) {
        try {
            super.sendBroadcast(intent);
        } catch (Throwable th2) {
            if (a.a() != 4) {
                throw th2;
            }
            l.d("BaseCompatApplication", th2, new Object[0]);
        }
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public void sendOrderedBroadcast(Intent intent, String str) {
        try {
            super.sendOrderedBroadcast(intent, str);
        } catch (Throwable th2) {
            if (a.a() != 4) {
                throw th2;
            }
            l.d("BaseCompatApplication", th2, new Object[0]);
        }
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public void startActivity(Intent intent) {
        try {
            super.startActivity(intent);
        } catch (Throwable th2) {
            if (a.a() != 4) {
                throw th2;
            }
            l.d("BaseCompatApplication", th2, new Object[0]);
        }
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public ComponentName startForegroundService(Intent intent) {
        try {
            return super.startForegroundService(intent);
        } catch (Throwable th2) {
            if (a.a() != 4) {
                throw th2;
            }
            l.d("BaseCompatApplication", th2, new Object[0]);
            return null;
        }
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public ComponentName startService(Intent intent) {
        try {
            return super.startService(intent);
        } catch (Throwable th2) {
            if (a.a() != 4) {
                throw th2;
            }
            l.d("BaseCompatApplication", th2, new Object[0]);
            return null;
        }
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public boolean stopService(Intent intent) {
        try {
            return super.stopService(intent);
        } catch (Throwable th2) {
            if (a.a() != 4) {
                throw th2;
            }
            l.d("BaseCompatApplication", th2, new Object[0]);
            return false;
        }
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public void unbindService(ServiceConnection serviceConnection) {
        try {
            super.unbindService(serviceConnection);
        } catch (Throwable th2) {
            if (a.a() != 4) {
                throw th2;
            }
            l.d("BaseCompatApplication", th2, new Object[0]);
        }
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public void unregisterReceiver(BroadcastReceiver broadcastReceiver) {
        try {
            if (d.a().c(broadcastReceiver)) {
                return;
            }
            super.unregisterReceiver(broadcastReceiver);
        } catch (Throwable th2) {
            if (a.a() != 4) {
                throw th2;
            }
            l.d("BaseCompatApplication", th2, new Object[0]);
        }
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public void sendBroadcast(Intent intent, String str) {
        try {
            super.sendBroadcast(intent, str);
        } catch (Throwable th2) {
            if (a.a() == 4) {
                l.d("BaseCompatApplication", th2, new Object[0]);
                return;
            }
            throw th2;
        }
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public void startActivity(Intent intent, Bundle bundle) {
        try {
            super.startActivity(intent, bundle);
        } catch (Throwable th2) {
            if (a.a() == 4) {
                l.d("BaseCompatApplication", th2, new Object[0]);
                return;
            }
            throw th2;
        }
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Intent registerReceiver(BroadcastReceiver broadcastReceiver, IntentFilter intentFilter, int i12) {
        try {
            return super.registerReceiver(broadcastReceiver, intentFilter, i12);
        } catch (Throwable th2) {
            if (a.a() == 4) {
                l.d("BaseCompatApplication", th2, new Object[0]);
                return null;
            }
            throw th2;
        }
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Intent registerReceiver(BroadcastReceiver broadcastReceiver, IntentFilter intentFilter, String str, Handler handler) {
        try {
            if (Build.VERSION.SDK_INT >= 33) {
                try {
                    return super.registerReceiver(broadcastReceiver, intentFilter, str, handler);
                } catch (SecurityException unused) {
                    return super.registerReceiver(broadcastReceiver, intentFilter, str, handler, 2);
                }
            }
            return super.registerReceiver(broadcastReceiver, intentFilter, str, handler);
        } catch (Throwable th2) {
            if (a.a() == 4) {
                l.d("BaseCompatApplication", th2, new Object[0]);
                return null;
            }
            throw th2;
        }
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Intent registerReceiver(BroadcastReceiver broadcastReceiver, IntentFilter intentFilter, String str, Handler handler, int i12) {
        try {
            return super.registerReceiver(broadcastReceiver, intentFilter, str, handler, i12);
        } catch (Throwable th2) {
            if (a.a() == 4) {
                l.d("BaseCompatApplication", th2, new Object[0]);
                return null;
            }
            throw th2;
        }
    }
}
