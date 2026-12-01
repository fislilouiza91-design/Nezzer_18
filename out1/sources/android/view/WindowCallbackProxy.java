package android.view;

import android.text.TextUtils;
import com.alibaba.fastjson.JSON;
import com.aliexpress.turtle.base.pojo.Switch;
import com.aliexpress.turtle.base.pojo.WindowCallbackFixStrategy;
import com.google.android.play.core.splitinstall.internal.i0;
import ie.a;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import q71.f;
import q71.i;
import r71.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class WindowCallbackProxy extends CompatWindowCallbackProxy {
    @Override // android.view.CompatWindowCallbackProxy, java.lang.reflect.InvocationHandler
    public final Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
        Method method2;
        WindowCallbackFixStrategy.FixStrategy fixStrategy;
        WindowCallbackFixStrategy.FixMethod fixMethod;
        long j10;
        int i10;
        boolean z10;
        WindowCallbackFixStrategy.FixStrategy fixStrategy2;
        long j11;
        int i11;
        boolean z11;
        String name = method.getName();
        try {
            method2 = method;
            try {
                return method2.invoke(this.f611a, objArr);
            } catch (Throwable th2) {
                th = th2;
                InvocationTargetException invocationTargetException = th;
                try {
                    f fVarF = f.f();
                    Switch r1 = fVarF.g;
                    if (r1 == null) {
                        try {
                            if (!i0.g) {
                                String strB = i.a().b("windowcallback_fix_strategy");
                                if (!TextUtils.isEmpty(strB)) {
                                    try {
                                        int i12 = a.f14040a;
                                        fVarF.g = (WindowCallbackFixStrategy) JSON.parseObject(strB, WindowCallbackFixStrategy.class);
                                    } catch (Throwable unused) {
                                    }
                                }
                            }
                        } catch (Exception e10) {
                            e10.printStackTrace();
                        }
                        r1 = fVarF.g;
                    }
                    if (r1 != null && r1.isEnabled() && (fixStrategy2 = ((WindowCallbackFixStrategy) r1).fixStrategy) != null && fixStrategy2.isEnabled()) {
                        if (fixStrategy2.isFixAll()) {
                            return null;
                        }
                        WindowCallbackFixStrategy.FixMethod fixMethod2 = fixStrategy2.getFixMethod(name);
                        if (fixMethod2 != null) {
                            String returnType = fixMethod2.getReturnType();
                            String returnValue = fixMethod2.getReturnValue();
                            String name2 = method2.getReturnType().getName();
                            if (!TextUtils.isEmpty(returnType)) {
                                if (returnType.equalsIgnoreCase("void")) {
                                    if (name2.equalsIgnoreCase(Void.class.getName())) {
                                        return null;
                                    }
                                    if (name2.equalsIgnoreCase("void")) {
                                        return null;
                                    }
                                } else if (returnType.equalsIgnoreCase("boolean")) {
                                    if (name2.equalsIgnoreCase(Boolean.class.getName()) || name2.equalsIgnoreCase("boolean")) {
                                        try {
                                            z11 = Boolean.parseBoolean(returnValue);
                                        } catch (Exception unused2) {
                                            z11 = false;
                                        }
                                        return new Boolean(z11);
                                    }
                                } else if (returnType.equalsIgnoreCase("int")) {
                                    if (name2.equalsIgnoreCase(Integer.class.getName()) || name2.equalsIgnoreCase("int")) {
                                        try {
                                            i11 = Integer.parseInt(returnValue);
                                        } catch (Exception unused3) {
                                            i11 = 0;
                                        }
                                        return new Integer(i11);
                                    }
                                } else if (returnType.equalsIgnoreCase("long")) {
                                    if (name2.equalsIgnoreCase(Long.class.getName()) || name2.equalsIgnoreCase("long")) {
                                        try {
                                            j11 = Long.parseLong(returnValue);
                                        } catch (Exception unused4) {
                                            j11 = 0;
                                        }
                                        return new Long(j11);
                                    }
                                } else if (returnType.equalsIgnoreCase("any")) {
                                    return null;
                                }
                            }
                        }
                    }
                    WindowCallbackFixStrategy windowCallbackFixStrategyA = b.a();
                    if (windowCallbackFixStrategyA.isEnabled() && (fixStrategy = windowCallbackFixStrategyA.fixStrategy) != null && fixStrategy.isEnabled() && (fixMethod = fixStrategy.getFixMethod(name)) != null) {
                        String returnType2 = fixMethod.getReturnType();
                        String returnValue2 = fixMethod.getReturnValue();
                        String name3 = method2.getReturnType().getName();
                        if (!TextUtils.isEmpty(returnType2)) {
                            if (returnType2.equalsIgnoreCase("void")) {
                                if (name3.equalsIgnoreCase(Void.class.getName())) {
                                    return null;
                                }
                                if (name3.equalsIgnoreCase("void")) {
                                    return null;
                                }
                            } else if (returnType2.equalsIgnoreCase("boolean")) {
                                if (name3.equalsIgnoreCase(Boolean.class.getName()) || name3.equalsIgnoreCase("boolean")) {
                                    try {
                                        z10 = Boolean.parseBoolean(returnValue2);
                                    } catch (Exception unused5) {
                                        z10 = false;
                                    }
                                    return new Boolean(z10);
                                }
                            } else if (returnType2.equalsIgnoreCase("int")) {
                                if (name3.equalsIgnoreCase(Integer.class.getName()) || name3.equalsIgnoreCase("int")) {
                                    try {
                                        i10 = Integer.parseInt(returnValue2);
                                    } catch (Exception unused6) {
                                        i10 = 0;
                                    }
                                    return new Integer(i10);
                                }
                            } else if (returnType2.equalsIgnoreCase("long")) {
                                if (name3.equalsIgnoreCase(Long.class.getName()) || name3.equalsIgnoreCase("long")) {
                                    try {
                                        j10 = Long.parseLong(returnValue2);
                                    } catch (Exception unused7) {
                                        j10 = 0;
                                    }
                                    return new Long(j10);
                                }
                            } else if (returnType2.equalsIgnoreCase("any")) {
                                return null;
                            }
                        }
                    }
                } catch (Throwable unused8) {
                }
                if (invocationTargetException instanceof InvocationTargetException) {
                    throw invocationTargetException.getTargetException();
                }
                throw invocationTargetException;
            }
        } catch (Throwable th3) {
            th = th3;
            method2 = method;
        }
    }
}
