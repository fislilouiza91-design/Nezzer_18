package com.uc.webview.internal;

import android.text.TextUtils;
import android.view.MotionEvent;
import androidx.core.app.q;
import com.uc.webview.base.EnvInfo;
import com.uc.webview.base.Log;
import com.uc.webview.base.v;
import com.uc.webview.base.w;
import com.uc.webview.export.WebView;
import com.uc.webview.internal.interfaces.ICore2Sdk;
import com.uc.webview.internal.setup.d1;
import com.uc.webview.internal.stats.z;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class b implements ICore2Sdk {
    public static final String b = "b";
    public static final /* synthetic */ boolean c = true;
    public final AtomicInteger a = new AtomicInteger(0);

    @Override // com.uc.webview.base.IExtender
    public final Object invoke(int i, Object[] objArr) {
        int i2 = 3;
        try {
            switch (i) {
                case ICore2Sdk.ExtenderID.WEBVIEW_CORE_ON_INTERCEPT_TOUCH_EVENT /* -206059113 */:
                    if (objArr != null && objArr.length >= 2) {
                        return Boolean.valueOf(((WebView) objArr[0]).coreOnInterceptTouchEvent((MotionEvent) objArr[1]));
                    }
                    break;
                case 6051140:
                    return EnvInfo.d();
                case 51208322:
                    return EnvInfo.e();
                case ICore2Sdk.ExtenderID.WEBVIEW_CORE_ON_OVER_SCROLLED /* 645920145 */:
                    if (objArr != null && objArr.length >= 5) {
                        ((WebView) objArr[0]).coreOnOverScrolled(((Integer) objArr[1]).intValue(), ((Integer) objArr[2]).intValue(), ((Boolean) objArr[3]).booleanValue(), ((Boolean) objArr[4]).booleanValue());
                        return Boolean.TRUE;
                    }
                    break;
                case ICore2Sdk.ExtenderID.WEBVIEW_CORE_ON_TOUCH_EVENT /* 1066264116 */:
                    if (objArr != null && objArr.length >= 2) {
                        return Boolean.valueOf(((WebView) objArr[0]).coreOnTouchEvent((MotionEvent) objArr[1]));
                    }
                    break;
                default:
                    if (i == 1) {
                        d1.c.a((String) objArr[0]);
                        return null;
                    }
                    if (i == 2) {
                        boolean zBooleanValue = ((Boolean) objArr[0]).booleanValue();
                        if (!zBooleanValue) {
                            i2 = 2;
                        }
                        h.a();
                        if (h.b.get() != i2) {
                            h.a(i2, zBooleanValue ? 7 : 8);
                        }
                        return null;
                    }
                    if (i == 3) {
                        String string = (String) objArr[0];
                        Runnable runnable = (Runnable) objArr[1];
                        long jLongValue = ((Long) objArr[2]).longValue();
                        if (string == null) {
                            string = runnable.toString();
                        }
                        com.uc.webview.base.task.l.a(new com.uc.webview.base.task.k(string, runnable), jLongValue);
                        return null;
                    }
                    if (i == 4) {
                        return w.a((String) objArr[0], "");
                    }
                    if (i == 5) {
                        String[] strArr = (String[]) objArr[0];
                        Object[] objArr2 = (Object[]) objArr[1];
                        if (!c && (strArr == null || objArr2 == null || strArr.length != objArr2.length)) {
                            throw new AssertionError();
                        }
                        v vVarA = w.a();
                        for (int i3 = 0; i3 < strArr.length; i3++) {
                            String str = strArr[i3];
                            Object obj = objArr2[i3];
                            if (obj instanceof Boolean) {
                                Boolean bool = (Boolean) obj;
                                bool.getClass();
                                vVarA.getClass();
                                if (!TextUtils.isEmpty(str)) {
                                    vVarA.a.put(str, bool);
                                }
                            } else if (obj instanceof Long) {
                                Long l = (Long) obj;
                                l.getClass();
                                vVarA.getClass();
                                if (!TextUtils.isEmpty(str)) {
                                    vVarA.a.put(str, l);
                                }
                            } else if (obj instanceof String) {
                                vVarA.a(str, (String) obj);
                            } else {
                                vVarA.a(str, obj.toString());
                            }
                        }
                        vVarA.a();
                        return null;
                    }
                    break;
            }
            String str2 = b;
            StringBuilder sbA = q.a(i, "unsupport id: ", ", params: ");
            sbA.append(Arrays.toString(objArr));
            Log.d(str2, sbA.toString());
            return null;
        } catch (Throwable th) {
            Log.e(b, "invoke failed", th);
            return null;
        }
    }

    @Override // com.uc.webview.internal.interfaces.ICore2Sdk
    public final void onActivityStatus(int i) {
        String str = b;
        Log.i(str, "onActivityStatus: " + i);
        int andSet = this.a.getAndSet(i);
        boolean z = (andSet == i || andSet == 0) ? false : true;
        if (i == 1) {
            if (z) {
                com.uc.webview.internal.stats.v.a.a(false);
                return;
            }
            return;
        }
        if (i != 2) {
            if (i == 3) {
                if (z) {
                    com.uc.webview.internal.stats.v.a.a(true);
                }
            } else if (i != 4) {
                if (i != 5) {
                    Log.w(str, "onActivityStatus invliad: " + i);
                } else if (z) {
                    com.uc.webview.internal.stats.v.a.a(false);
                }
            }
        }
    }

    @Override // com.uc.webview.internal.interfaces.ICore2Sdk
    public final void onInitStatus(int i, boolean z) {
        d1.a.a(i, z);
    }

    @Override // com.uc.webview.internal.interfaces.ICore2Sdk
    public final void onPageView(int i, String str) {
        com.uc.webview.internal.stats.v.a.getClass();
        z.a(i, str, false);
    }

    @Override // com.uc.webview.internal.interfaces.ICore2Sdk
    public final void postTask(String str, Runnable runnable) {
        if (str == null) {
            str = runnable.toString();
        }
        com.uc.webview.base.task.l.a(str, runnable);
    }
}
