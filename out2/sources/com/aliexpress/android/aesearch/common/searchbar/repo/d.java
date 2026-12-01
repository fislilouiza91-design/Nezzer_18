package com.aliexpress.android.aesearch.common.searchbar.repo;

import com.alibaba.aliexpress.android.search.core.searchbox.bean.ShadingDTO;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.lang.reflect.Constructor;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d implements q {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a b = new a();

    @NotNull
    public final kv1.a<Object> a;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Nullable
        public final Object a() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "87234521")) {
                return iSurgeon.surgeon$dispatch("87234521", new Object[]{this});
            }
            try {
                oa.c cVar = oa.c.d;
                return oa.c.class.getMethod("getInstance", new Class[0]).invoke(null, new Object[0]);
            } catch (Throwable unused) {
                return null;
            }
        }
    }

    public d(int i) {
        ReflectionShadingWriter$1 reflectionShadingWriter$1 = new kv1.a<Object>() { // from class: com.aliexpress.android.aesearch.common.searchbar.repo.ReflectionShadingWriter$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @Nullable
            public final Object invoke() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "1475149563") ? iSurgeon.surgeon$dispatch("1475149563", new Object[]{this}) : d.b.a();
            }
        };
        kotlin.jvm.internal.i.f(reflectionShadingWriter$1, "singletonProvider");
        this.a = reflectionShadingWriter$1;
    }

    @Override // com.aliexpress.android.aesearch.common.searchbar.repo.q
    public final boolean a(@NotNull JSONObject jSONObject) {
        Constructor<?> constructor;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "280856192")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("280856192", new Object[]{this, jSONObject})).booleanValue();
        }
        try {
            Object objInvoke = this.a.invoke();
            if (objInvoke != null) {
                Constructor<?>[] declaredConstructors = oa.e.class.getDeclaredConstructors();
                kotlin.jvm.internal.i.e(declaredConstructors, "resultClass.declaredConstructors");
                int length = declaredConstructors.length;
                int i = 0;
                while (true) {
                    if (i >= length) {
                        constructor = null;
                        break;
                    }
                    constructor = declaredConstructors[i];
                    if (ah.d.a(constructor) == 3) {
                        break;
                    }
                    i++;
                }
                if (constructor != null) {
                    Object javaObject = JSON.toJavaObject(jSONObject, ShadingDTO.class);
                    String str = "en_US";
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-2084378045")) {
                        str = (String) iSurgeon2.surgeon$dispatch("-2084378045", new Object[]{this});
                    } else {
                        try {
                            String appLanguage = tg0.i.e().getAppLanguage();
                            if (appLanguage != null) {
                                str = appLanguage;
                            }
                        } catch (Throwable unused) {
                        }
                    }
                    objInvoke.getClass().getMethod("setShadingResult", oa.e.class).invoke(objInvoke, constructor.newInstance(str, jSONObject, javaObject));
                    return true;
                }
            }
            return false;
        } catch (Throwable unused2) {
            return false;
        }
    }
}
